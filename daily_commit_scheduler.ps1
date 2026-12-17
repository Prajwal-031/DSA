[CmdletBinding()]
param(
    [ValidateRange(1, 1000)]
    [int]$FilesPerDay = 12,

    [switch]$PushToGitHub,

    [switch]$RunNow,

    [switch]$ReplaceTask,

    [ValidatePattern('^\d{2}:\d{2}$')]
    [string]$StartTime = '09:00',

    [string]$TaskName = 'DSA-Daily-Commit'
)

$ErrorActionPreference = 'Stop'
$repositoryRoot = $PSScriptRoot
$git = Get-Command git -ErrorAction Stop

function Invoke-Git {
    param([Parameter(ValueFromRemainingArguments = $true)][string[]]$Arguments)

    & $git.Source -C $repositoryRoot @Arguments
    if ($LASTEXITCODE -ne 0) {
        throw "Git command failed (exit code $LASTEXITCODE): git $($Arguments -join ' ')"
    }
}

if (-not (Test-Path -LiteralPath (Join-Path $repositoryRoot '.git'))) {
    throw "The script directory is not a Git repository: $repositoryRoot"
}

if ($RunNow) {
    & $git.Source -C $repositoryRoot diff --cached --quiet
    if ($LASTEXITCODE -eq 1) {
        throw 'There are already staged changes. Commit or unstage them before running the scheduler.'
    }
    if ($LASTEXITCODE -ne 0) {
        throw "Unable to inspect the Git index (exit code $LASTEXITCODE)."
    }

    $trackedChanges = & $git.Source -C $repositoryRoot diff --name-only --diff-filter=ACDMRTUXB HEAD --
    if ($LASTEXITCODE -ne 0) {
        throw 'Unable to list changed tracked files.'
    }
    $untrackedChanges = & $git.Source -C $repositoryRoot ls-files --others --exclude-standard
    if ($LASTEXITCODE -ne 0) {
        throw 'Unable to list untracked files.'
    }

    $eligibleFiles = @($trackedChanges) + @($untrackedChanges) |
        Where-Object { $_ -match '^\d+_[^\\/]+[\\/].+' } |
        Sort-Object -Unique

    $topicGroups = @($eligibleFiles | Group-Object { ($_ -split '[\\/]')[0] } | Sort-Object Name)
    $candidates = @()
    for ($offset = 0; $candidates.Count -lt $FilesPerDay; $offset++) {
        $foundAnotherFile = $false
        foreach ($group in $topicGroups) {
            if ($offset -lt $group.Group.Count) {
                $candidates += $group.Group[$offset]
                $foundAnotherFile = $true
                if ($candidates.Count -ge $FilesPerDay) {
                    break
                }
            }
        }
        if (-not $foundAnotherFile) {
            break
        }
    }

    if (-not $candidates) {
        Write-Output 'No changed or untracked files were found in numbered topic folders; nothing to commit.'
        return
    }

    Invoke-Git add -- $candidates
    Invoke-Git commit -m ("DSA daily practice: {0}" -f (Get-Date -Format 'yyyy-MM-dd'))
    if ($PushToGitHub) {
        Invoke-Git push
    }

    Write-Output ("Committed {0} topic file(s). Push enabled: {1}" -f $candidates.Count, [bool]$PushToGitHub)
    return
}

if (-not (Get-Command Register-ScheduledTask -ErrorAction SilentlyContinue)) {
    throw 'Windows Task Scheduler cmdlets are unavailable. Run this script on Windows with the ScheduledTasks module.'
}

if ($TaskName -notmatch '^[A-Za-z0-9._-]+$') {
    throw 'TaskName may contain only letters, numbers, periods, underscores, and hyphens.'
}

$taskExists = Get-ScheduledTask |
    Where-Object { $_.TaskName -eq $TaskName } |
    Select-Object -First 1
if ($taskExists -and -not $ReplaceTask) {
    throw "Task '$TaskName' already exists. Use -ReplaceTask to update it."
}

$parsedStartTime = [datetime]::MinValue
if (-not [datetime]::TryParseExact(
        $StartTime,
        'HH:mm',
        [Globalization.CultureInfo]::InvariantCulture,
        [Globalization.DateTimeStyles]::None,
        [ref]$parsedStartTime
    )) {
    throw "StartTime must be a valid 24-hour time, for example '09:00'."
}

$powerShellPath = (Get-Process -Id $PID -ErrorAction Stop).Path
$arguments = '-NoProfile -File "{0}" -RunNow -FilesPerDay {1}' -f $PSCommandPath, $FilesPerDay
if ($PushToGitHub) {
    $arguments += ' -PushToGitHub'
}

$action = New-ScheduledTaskAction -Execute $powerShellPath -Argument $arguments
$trigger = New-ScheduledTaskTrigger -Daily -At $parsedStartTime
$principal = New-ScheduledTaskPrincipal -UserId "$env:USERDOMAIN\$env:USERNAME" -LogonType Interactive -RunLevel Limited
$settings = New-ScheduledTaskSettingsSet -StartWhenAvailable -MultipleInstances IgnoreNew
$task = New-ScheduledTask -Action $action -Trigger $trigger -Principal $principal -Settings $settings

Register-ScheduledTask -TaskName $TaskName -InputObject $task -Description 'Commit up to the configured number of changed DSA topic files each day.' -Force:$ReplaceTask | Out-Null

Write-Output ("Installed daily task '{0}' at {1}. It will commit up to {2} changed topic files per run, spread across topics. Push enabled: {3}" -f $TaskName, $StartTime, $FilesPerDay, [bool]$PushToGitHub)
