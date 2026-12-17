[CmdletBinding()]
param(
    [switch]$Install,
    [switch]$Monitor,
    [switch]$Uninstall,
    [switch]$PushToGitHub,
    [switch]$ReplaceTask,
    [ValidateRange(0, 3600)]
    [int]$QuietPeriodSeconds = 120,
    [ValidateRange(1, 300)]
    [int]$PollIntervalSeconds = 15,
    [ValidateRange(0, 100000)]
    [int]$MaxCycles = 0
)

$ErrorActionPreference = 'Stop'
$repositoryRoot = $PSScriptRoot
$taskName = 'DSA-Topic-Commit-Watcher'
$logPath = Join-Path $env:LOCALAPPDATA 'DSA-Automation\topic-commit-watcher.log'
$git = Get-Command git -ErrorAction Stop

if (($Install -and $Monitor) -or ($Install -and $Uninstall) -or ($Monitor -and $Uninstall)) {
    throw 'Choose only one mode: -Install, -Monitor, or -Uninstall.'
}
if (-not ($Install -or $Monitor -or $Uninstall)) {
    throw 'Choose -Install, -Monitor, or -Uninstall.'
}

function Write-Log {
    param([string]$Message)

    $logDirectory = Split-Path -Parent $logPath
    New-Item -ItemType Directory -Path $logDirectory -Force | Out-Null
    Add-Content -LiteralPath $logPath -Value ("{0:u} {1}" -f (Get-Date), $Message)
}

function Write-CommandOutput {
    param([object[]]$Output)

    foreach ($line in $Output) {
        Write-Log ([string]$line)
    }
}

function Get-GitOutput {
    param([string[]]$Arguments)

    $output = & $git.Source -C $repositoryRoot @Arguments 2>&1
    $exitCode = $LASTEXITCODE
    if ($exitCode -ne 0) {
        throw "git $($Arguments -join ' ') failed with exit code $exitCode. $($output -join ' ')"
    }
    return @($output | ForEach-Object { [string]$_ })
}

function Invoke-GitCommand {
    param([string[]]$Arguments)

    $previousErrorActionPreference = $ErrorActionPreference
    try {
        $ErrorActionPreference = 'Continue'
        $output = & $git.Source -C $repositoryRoot @Arguments 2>&1
        $exitCode = $LASTEXITCODE
    } finally {
        $ErrorActionPreference = $previousErrorActionPreference
    }
    Write-CommandOutput -Output @($output)
    if ($exitCode -ne 0) {
        throw "git $($Arguments -join ' ') failed with exit code $exitCode."
    }
}

function Test-GitIndexClean {
    & $git.Source -C $repositoryRoot diff --cached --quiet
    if ($LASTEXITCODE -eq 0) {
        return $true
    }
    if ($LASTEXITCODE -eq 1) {
        return $false
    }
    throw "Unable to inspect the Git index (exit code $LASTEXITCODE)."
}

function Get-ChangedTopicGroups {
    $tracked = @(Get-GitOutput -Arguments @('diff', '--name-only', '--diff-filter=ACDMRTUXB', 'HEAD', '--'))
    $untracked = @(Get-GitOutput -Arguments @('ls-files', '--others', '--exclude-standard'))
    $paths = @($tracked) + @($untracked) | Where-Object { $_ } | Sort-Object -Unique
    $groupsByName = @{}

    foreach ($path in $paths) {
        if ($path -match '^(\d+_[^\\/]+)[\\/]') {
            $topicName = $Matches[1]
            if (-not $groupsByName.ContainsKey($topicName)) {
                $groupsByName[$topicName] = @()
            }
            $groupsByName[$topicName] += $path
        }
    }

    $topicNames = @($groupsByName.Keys | Sort-Object { [int](($_ -split '_')[0]) })
    if ($topicNames.Count -gt 0 -and ($paths -contains 'README.md')) {
        $groupsByName[$topicNames[0]] += 'README.md'
    }

    $groups = @()
    foreach ($topicName in $topicNames) {
        $groups += [pscustomobject]@{
            Name = $topicName
            Files = @($groupsByName[$topicName] | Sort-Object -Unique)
        }
    }
    return $groups
}

function Get-Fingerprint {
    param([string[]]$Files)

    $parts = @()
    foreach ($relativePath in ($Files | Sort-Object -Unique)) {
        $absolutePath = Join-Path $repositoryRoot $relativePath
        if (Test-Path -LiteralPath $absolutePath -PathType Leaf) {
            $hash = (Get-FileHash -LiteralPath $absolutePath -Algorithm SHA256).Hash
            $parts += "$relativePath=$hash"
        } else {
            $parts += "$relativePath=<deleted>"
        }
    }
    return $parts -join "`n"
}

function Write-TestResult {
    param(
        [string]$Description,
        [object[]]$Output,
        [int]$ExitCode
    )

    Write-Log "Test command: $Description"
    Write-CommandOutput -Output $Output
    Write-Log "Test exit code: $ExitCode"
}

function Get-JUnitConsoleJar {
    $cacheDirectory = Join-Path $env:LOCALAPPDATA 'DSA-Automation'
    $jarPath = Join-Path $cacheDirectory 'junit-platform-console-standalone-1.11.4.jar'
    if (Test-Path -LiteralPath $jarPath -PathType Leaf) {
        return $jarPath
    }

    New-Item -ItemType Directory -Path $cacheDirectory -Force | Out-Null
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
    $uri = 'https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar'
    Invoke-WebRequest -Uri $uri -OutFile $jarPath -UseBasicParsing
    if (-not (Test-Path -LiteralPath $jarPath) -or (Get-Item -LiteralPath $jarPath).Length -lt 100000) {
        throw 'JUnit console download was missing or unexpectedly small.'
    }
    return $jarPath
}

function Invoke-StandaloneJUnit {
    param(
        [string]$JavaDirectory,
        [System.IO.FileInfo[]]$TestFiles
    )

    $javac = Get-Command javac -ErrorAction Stop
    $java = Get-Command java -ErrorAction Stop
    $jarPath = Get-JUnitConsoleJar
    $allJavaFiles = @(Get-ChildItem -LiteralPath $JavaDirectory -Filter '*.java' -Recurse -File)
    $testPaths = @($TestFiles | ForEach-Object { $_.FullName })
    $sourcePaths = @(
        $allJavaFiles |
            Where-Object { $testPaths -notcontains $_.FullName } |
            ForEach-Object { $_.FullName }
    )
    $buildDirectory = Join-Path $env:TEMP ('dsa-topic-tests-' + [guid]::NewGuid().ToString('N'))
    $classesDirectory = Join-Path $buildDirectory 'classes'
    New-Item -ItemType Directory -Path $classesDirectory -Force | Out-Null

    try {
        $compilerArguments = @('--release', '11', '-cp', $jarPath, '-d', $classesDirectory) +
            $sourcePaths + $testPaths
        $compileOutput = & $javac.Source @compilerArguments 2>&1
        $compileExitCode = $LASTEXITCODE
        Write-TestResult -Description 'javac with JUnit 5' -Output @($compileOutput) -ExitCode $compileExitCode
        if ($compileExitCode -ne 0) {
            return $false
        }

        $testArguments = @(
            '-jar', $jarPath, 'execute',
            '--class-path', $classesDirectory,
            '--scan-class-path',
            '--include-classname=.*Test',
            '--details', 'summary'
        )
        $testOutput = & $java.Source @testArguments 2>&1
        $testExitCode = $LASTEXITCODE
        Write-TestResult -Description 'JUnit 5 console' -Output @($testOutput) -ExitCode $testExitCode
        return ($testExitCode -eq 0)
    } finally {
        Remove-Item -LiteralPath $buildDirectory -Recurse -Force
    }
}

function Invoke-TopicTests {
    param([string]$TopicName)

    $topicPath = Join-Path $repositoryRoot $TopicName
    $pythonPath = Join-Path $topicPath 'python'
    $javaPath = Join-Path $topicPath 'java'
    $pythonTests = @()
    $javaTests = @()

    if (Test-Path -LiteralPath $pythonPath) {
        $pythonTests = @(Get-ChildItem -LiteralPath $pythonPath -Filter 'test_*.py' -Recurse -File)
    }
    if (Test-Path -LiteralPath $javaPath) {
        $javaTests = @(Get-ChildItem -LiteralPath $javaPath -Filter '*Test.java' -Recurse -File)
    }
    if ($pythonTests.Count -eq 0 -and $javaTests.Count -eq 0) {
        Write-Log "No PyTest or JUnit tests found for $TopicName; commit skipped."
        return $false
    }

    if ($pythonTests.Count -gt 0) {
        $python = Get-Command python -ErrorAction Stop
        $pythonArguments = @('-m', 'pytest') +
            @($pythonTests | ForEach-Object { $_.FullName }) + @('-q')
        $pythonOutput = & $python.Source @pythonArguments 2>&1
        $pythonExitCode = $LASTEXITCODE
        Write-TestResult -Description 'python -m pytest' -Output @($pythonOutput) -ExitCode $pythonExitCode
        if ($pythonExitCode -ne 0) {
            return $false
        }
    }

    if ($javaTests.Count -gt 0) {
        $maven = Get-Command mvn -ErrorAction SilentlyContinue
        $pomPath = Join-Path $topicPath 'pom.xml'
        if ($maven -and (Test-Path -LiteralPath $pomPath)) {
            $mavenOutput = & $maven.Source -B -f $pomPath test 2>&1
            $mavenExitCode = $LASTEXITCODE
            Write-TestResult -Description 'mvn test' -Output @($mavenOutput) -ExitCode $mavenExitCode
            if ($mavenExitCode -ne 0) {
                return $false
            }
        } else {
            $javaTestsPassed = Invoke-StandaloneJUnit -JavaDirectory $javaPath -TestFiles $javaTests
            if (-not $javaTestsPassed) {
                return $false
            }
        }
    }

    return $true
}

function Start-TaskInstallation {
    if (-not (Get-Command Register-ScheduledTask -ErrorAction SilentlyContinue)) {
        throw 'Windows Task Scheduler cmdlets are unavailable.'
    }
    if (-not (Test-Path -LiteralPath (Join-Path $repositoryRoot '.git'))) {
        throw "Script directory is not a Git repository: $repositoryRoot"
    }
    if ($PushToGitHub) {
        $null = Get-GitOutput -Arguments @('remote', 'get-url', 'origin')
    }

    $existingTask = Get-ScheduledTask |
        Where-Object { $_.TaskName -eq $taskName } |
        Select-Object -First 1
    if ($existingTask -and -not $ReplaceTask) {
        throw "Task '$taskName' already exists. Use -ReplaceTask to update it."
    }
    if ($existingTask) {
        Stop-ScheduledTask -TaskName $taskName -ErrorAction SilentlyContinue
        Unregister-ScheduledTask -TaskName $taskName -Confirm:$false
    }

    $powerShellPath = (Get-Process -Id $PID -ErrorAction Stop).Path
    $arguments = '-NoProfile -NonInteractive -WindowStyle Hidden -ExecutionPolicy Bypass -File "{0}" -Monitor -QuietPeriodSeconds {1} -PollIntervalSeconds {2}' -f $PSCommandPath, $QuietPeriodSeconds, $PollIntervalSeconds
    if ($PushToGitHub) {
        $arguments += ' -PushToGitHub'
    }

    $currentUser = [Security.Principal.WindowsIdentity]::GetCurrent().Name
    $action = New-ScheduledTaskAction -Execute $powerShellPath -Argument $arguments -WorkingDirectory $repositoryRoot
    $trigger = New-ScheduledTaskTrigger -AtLogOn -User $currentUser
    $principal = New-ScheduledTaskPrincipal -UserId $currentUser -LogonType Interactive -RunLevel Limited
    $settings = New-ScheduledTaskSettingsSet -StartWhenAvailable -MultipleInstances IgnoreNew -ExecutionTimeLimit ([TimeSpan]::Zero)
    Register-ScheduledTask -TaskName $taskName -Action $action -Trigger $trigger -Principal $principal -Settings $settings -Description 'Commit and push numbered DSA topics after their tests pass and edits settle.' -Force:$ReplaceTask | Out-Null
    Start-ScheduledTask -TaskName $taskName

    $deadline = (Get-Date).AddSeconds(15)
    do {
        Start-Sleep -Seconds 1
        $installedTask = Get-ScheduledTask -TaskName $taskName
    } while ($installedTask.State -ne 'Running' -and (Get-Date) -lt $deadline)
    if ($installedTask.State -ne 'Running') {
        throw "The watcher task did not stay running. Check its log at $logPath"
    }

    Write-Output "Installed and started '$taskName'. It watches topic changes, waits $QuietPeriodSeconds seconds, runs tests, then commits and pushes passing topics."
    Write-Output "Watcher log: $logPath"
}

function Remove-TaskInstallation {
    $existingTask = Get-ScheduledTask |
        Where-Object { $_.TaskName -eq $taskName } |
        Select-Object -First 1
    if (-not $existingTask) {
        Write-Output "Task '$taskName' is not installed."
        return
    }

    Stop-ScheduledTask -TaskName $taskName -ErrorAction SilentlyContinue
    Unregister-ScheduledTask -TaskName $taskName -Confirm:$false
    Write-Output "Removed task '$taskName'."
}

function Start-Monitor {
    $branch = (Get-GitOutput -Arguments @('rev-parse', '--abbrev-ref', 'HEAD') | Select-Object -First 1).Trim()
    if (-not $branch -or $branch -eq 'HEAD') {
        throw 'The repository must be on a named branch before automatic commits are enabled.'
    }
    if ($PushToGitHub) {
        $null = Get-GitOutput -Arguments @('remote', 'get-url', 'origin')
        $env:GIT_TERMINAL_PROMPT = '0'
    }

    Write-Log "Watcher started for branch $branch. Quiet period: $QuietPeriodSeconds seconds. Push enabled: $([bool]$PushToGitHub)."
    $states = @{}
    $cycle = 0
    $stagedWarningLogged = $false
    $pendingPush = $false

    while ($MaxCycles -eq 0 -or $cycle -lt $MaxCycles) {
        $cycle++
        try {
            if ($pendingPush) {
                try {
                    Invoke-GitCommand -Arguments @('-c', 'credential.interactive=never', 'push', 'origin', $branch)
                    Write-Log 'Pending push succeeded.'
                    $pendingPush = $false
                } catch {
                    Write-Log "Pending push failed and will be retried: $($_.Exception.Message)"
                }
            }

            if (-not (Test-GitIndexClean)) {
                if (-not $stagedWarningLogged) {
                    Write-Log 'Staged changes detected; automatic topic commits are paused until the index is clean.'
                    $stagedWarningLogged = $true
                }
                Start-Sleep -Seconds $PollIntervalSeconds
                continue
            }
            $stagedWarningLogged = $false

            $groups = @(Get-ChangedTopicGroups)
            $activeNames = @($groups | ForEach-Object { $_.Name })
            foreach ($stateName in @($states.Keys)) {
                if ($activeNames -notcontains $stateName) {
                    $states.Remove($stateName)
                }
            }

            foreach ($group in $groups) {
                $fingerprint = Get-Fingerprint -Files $group.Files
                if (-not $states.ContainsKey($group.Name)) {
                    $states[$group.Name] = @{
                        Fingerprint = $fingerprint
                        ChangedAt = Get-Date
                        TestedFingerprint = $null
                    }
                    Write-Log "Detected pending changes in $($group.Name)."
                } elseif ($states[$group.Name].Fingerprint -ne $fingerprint) {
                    $states[$group.Name].Fingerprint = $fingerprint
                    $states[$group.Name].ChangedAt = Get-Date
                    $states[$group.Name].TestedFingerprint = $null
                    Write-Log "Changes resumed in $($group.Name); its quiet timer restarted."
                }

                $state = $states[$group.Name]
                $idleSeconds = ((Get-Date) - $state.ChangedAt).TotalSeconds
                if ($idleSeconds -lt $QuietPeriodSeconds -or $state.TestedFingerprint -eq $fingerprint) {
                    continue
                }

                $state.TestedFingerprint = $fingerprint
                Write-Log "Quiet period reached for $($group.Name); running its tests."
                $testsPassed = Invoke-TopicTests -TopicName $group.Name
                if (-not $testsPassed) {
                    Write-Log "Tests failed or were unavailable for $($group.Name); no commit or push made. Edit the topic to trigger a fresh test run."
                    continue
                }

                $latestGroup = @(Get-ChangedTopicGroups | Where-Object { $_.Name -eq $group.Name }) |
                    Select-Object -First 1
                if (-not $latestGroup -or (Get-Fingerprint -Files $latestGroup.Files) -ne $fingerprint) {
                    $state.ChangedAt = Get-Date
                    $state.TestedFingerprint = $null
                    Write-Log "Files changed during testing in $($group.Name); waiting for them to settle again."
                    continue
                }
                if (-not (Test-GitIndexClean)) {
                    Write-Log 'The Git index became staged during testing; automatic commit skipped.'
                    continue
                }

                $currentBranch = (Get-GitOutput -Arguments @('rev-parse', '--abbrev-ref', 'HEAD') | Select-Object -First 1).Trim()
                if ($currentBranch -ne $branch) {
                    Write-Log "Branch changed from $branch to $currentBranch; automatic commit skipped."
                    continue
                }

                $filesToCommit = @($latestGroup.Files)
                Invoke-GitCommand -Arguments (@('add', '--') + $filesToCommit)
                $topicSlug = ($group.Name -replace '^\d+_', '' -replace '[^A-Za-z0-9]+', '-').Trim('-').ToLowerInvariant()
                $commitMessage = "chore($topicSlug): sync tested topic changes"
                Invoke-GitCommand -Arguments @(
                    'commit',
                    '-m', $commitMessage,
                    '-m', 'Co-authored-by: Copilot <223556219+Copilot@users.noreply.github.com>'
                )
                Write-Log "Committed tested topic $($group.Name): $commitMessage"

                if ($PushToGitHub) {
                    $pendingPush = $true
                }
                $states.Remove($group.Name)
                break
            }
        } catch {
            Write-Log "Watcher cycle failed: $($_.Exception.Message)"
        }

        if ($MaxCycles -eq 0 -or $cycle -lt $MaxCycles) {
            Start-Sleep -Seconds $PollIntervalSeconds
        }
    }
}

if ($Install) {
    Start-TaskInstallation
} elseif ($Uninstall) {
    Remove-TaskInstallation
} else {
    if (-not (Test-Path -LiteralPath (Join-Path $repositoryRoot '.git'))) {
        throw "Script directory is not a Git repository: $repositoryRoot"
    }
    Start-Monitor
}
