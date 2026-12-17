[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)]
    [ValidateNotNullOrEmpty()]
    [string]$TopicName
)

$ErrorActionPreference = 'Stop'
$repositoryRoot = $PSScriptRoot
$topicName = $TopicName.Trim()
$topicKey = ($topicName -replace '[_-]+', ' ').Trim()

if ($topicName -match '[<>:"/\\|?*\x00-\x1f]' -or $topicName -match '[. ]$') {
    throw "TopicName contains characters that cannot be used in a folder name: '$topicName'."
}

$profileKey = $topicKey
if ($profileKey -ieq 'Two Pointers') {
    $profileKey = 'Two Pointer Method'
}
$templateRoot = Join-Path $repositoryRoot 'topic_templates'
$templateFolderName = $profileKey -replace ' ', '_'
$topicTemplatePath = Join-Path $templateRoot $templateFolderName
$topicTemplate = $null
if (Test-Path -LiteralPath $topicTemplatePath -PathType Container) {
    $topicTemplate = Get-Item -LiteralPath $topicTemplatePath
}

function Copy-TopicTemplate {
    param(
        [string]$Destination,
        [string]$TemplateName
    )

    $templatePath = Join-Path $repositoryRoot (Join-Path 'topic_templates' $TemplateName)
    if (-not (Test-Path -LiteralPath $templatePath)) {
        throw "Topic template was not found: $templatePath"
    }

    $pythonPath = Join-Path $Destination 'python'
    $javaPath = Join-Path $Destination 'java'
    New-Item -ItemType Directory -Path (Join-Path $javaPath 'test') -Force | Out-Null
    New-Item -ItemType Directory -Path $pythonPath -Force | Out-Null

    Copy-Item -LiteralPath (Join-Path $templatePath 'README.md') -Destination $Destination -Force
    Copy-Item -LiteralPath (Join-Path $templatePath 'PRACTICE_PROBLEMS.md') -Destination $Destination -Force
    Copy-Item -LiteralPath (Join-Path $templatePath 'pom.xml') -Destination $Destination -Force
    Copy-Item -Path (Join-Path $templatePath 'python\*') -Destination $pythonPath -Recurse -Force
    Copy-Item -Path (Join-Path $templatePath 'java\*') -Destination $javaPath -Recurse -Force
}

function Update-RootReadmeTopicDirectory {
    $readmePath = Join-Path $repositoryRoot 'README.md'
    if (-not (Test-Path -LiteralPath $readmePath)) {
        throw "Root README was not found: $readmePath"
    }

    $topics = Get-ChildItem -LiteralPath $repositoryRoot -Directory |
        ForEach-Object {
            if ($_.Name -match '^(\d+)_') {
                $topicReadme = Join-Path $_.FullName 'README.md'
                if (Test-Path -LiteralPath $topicReadme) {
                    [pscustomobject]@{
                        Number = [int]$Matches[1]
                        Name = $_.Name
                    }
                }
            }
        } |
        Sort-Object Number, Name

    $directoryLines = @(
        '<!-- BEGIN AUTO-GENERATED TOPIC DIRECTORY -->',
        '## Topic Directory',
        ''
    )
    foreach ($topic in $topics) {
        $directoryLines += "- [$($topic.Name)](<$($topic.Name)/README.md>)"
    }
    $directoryLines += @('', '<!-- END AUTO-GENERATED TOPIC DIRECTORY -->')
    $directoryBlock = $directoryLines -join "`r`n"

    $content = [System.IO.File]::ReadAllText($readmePath)
    $originalContent = $content
    $generatedBlockPattern = '(?s)<!-- BEGIN AUTO-GENERATED TOPIC DIRECTORY -->.*?<!-- END AUTO-GENERATED TOPIC DIRECTORY -->'
    $generatedBlock = [regex]::Match($content, $generatedBlockPattern)
    if ($generatedBlock.Success) {
        $content = $content.Replace($generatedBlock.Value, $directoryBlock)
    } else {
        $legacyLinks = [regex]::Match($content, '(?m)^Topic guides:.*(?:\r?\n)?')
        if ($legacyLinks.Success) {
            $content = $content.Replace($legacyLinks.Value, $directoryBlock + "`r`n")
        } else {
            $content = $content.TrimEnd() + "`r`n`r`n" + $directoryBlock + "`r`n"
        }
    }

    if ($content -ne $originalContent) {
        [System.IO.File]::WriteAllText(
            $readmePath,
            $content,
            (New-Object System.Text.UTF8Encoding($false))
        )
        Write-Output "Updated root README topic directory: $readmePath"
    } else {
        Write-Output "Root README topic directory is already up to date: $readmePath"
    }
}

$existingTopic = Get-ChildItem -LiteralPath $repositoryRoot -Directory |
    Where-Object {
        if ($_.Name -match '^\d+_(.+)$') {
            (($Matches[1] -replace '[_-]+', ' ').Trim()) -ieq $topicKey
        }
    } |
    Select-Object -First 1

if ($existingTopic) {
    Update-RootReadmeTopicDirectory

    if ($topicTemplate) {
        $existingReadme = Join-Path $existingTopic.FullName 'README.md'
        $isUntouchedScaffold = Test-Path -LiteralPath $existingReadme
        if ($isUntouchedScaffold) {
            $isUntouchedScaffold = [System.IO.File]::ReadAllText($existingReadme).Contains(
                'Describe the core data structures'
            )
        }

        $existingSourceFiles = @()
        foreach ($languagePath in @('python', 'java')) {
            $path = Join-Path $existingTopic.FullName $languagePath
            if (Test-Path -LiteralPath $path) {
                $existingSourceFiles += @(Get-ChildItem -LiteralPath $path -Recurse -File)
            }
        }

        if ($isUntouchedScaffold -and $existingSourceFiles.Count -eq 0) {
            Copy-TopicTemplate -Destination $existingTopic.FullName -TemplateName $topicTemplate.Name
            Write-Output "Completed existing topic scaffold: $($existingTopic.FullName)"
            return
        }
    }

    Write-Output "Topic already exists and contains content; no files were changed: $($existingTopic.FullName)"
    return
}

$numberedFolders = Get-ChildItem -LiteralPath $repositoryRoot -Directory |
    ForEach-Object {
        if ($_.Name -match '^(\d+)_') {
            [int]$Matches[1]
        }
    }

$nextNumber = 1
if ($numberedFolders) {
    $nextNumber = [int](($numberedFolders | Measure-Object -Maximum).Maximum + 1)
}

$folderName = '{0:D2}_{1}' -f $nextNumber, $topicName
$topicPath = Join-Path $repositoryRoot $folderName
$pythonPath = Join-Path $topicPath 'python'
$javaPath = Join-Path $topicPath 'java'

New-Item -ItemType Directory -Path $topicPath | Out-Null
New-Item -ItemType Directory -Path $pythonPath | Out-Null
New-Item -ItemType Directory -Path $javaPath | Out-Null

if ($topicTemplate) {
    Copy-TopicTemplate -Destination $topicPath -TemplateName $topicTemplate.Name
    Update-RootReadmeTopicDirectory
    Write-Output "Created completed topic from template: $topicPath"
    return
}

$readme = @"
# $topicName

## Overview

Describe the core data structures, algorithms, invariants, and complexity trade-offs for $topicName.

## LeetCode practice

Add specific problems as Markdown links, grouped by difficulty:

- Easy: [Problem title](https://leetcode.com/problems/problem-slug/)
- Medium: [Problem title](https://leetcode.com/problems/problem-slug/)
- Hard: [Problem title](https://leetcode.com/problems/problem-slug/)

## Implementations and tests

- Python: ``python/``
- Java: ``java/``
- Add focused PyTest tests (``test_*.py``) and JUnit 5 tests (``*Test.java``) alongside the implementations.

## Practice plan

1. Implement the core operations and explain their complexity.
2. Solve the linked problems, recording patterns and edge cases.
3. Run the tests for both languages before marking the topic complete.
"@

$practice = @"
# $topicName Practice Problems

Add verified LeetCode problem links and notes as you work through this topic.

## Easy

- [Problem title](https://leetcode.com/problems/problem-slug/) — Pattern and complexity

## Medium

- [Problem title](https://leetcode.com/problems/problem-slug/) — Pattern and complexity

## Hard

- [Problem title](https://leetcode.com/problems/problem-slug/) — Pattern and complexity

## Patterns and edge cases

- Record reusable patterns, boundary cases, and test ideas here.
"@

$encoding = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText((Join-Path $topicPath 'README.md'), $readme, $encoding)
[System.IO.File]::WriteAllText((Join-Path $topicPath 'PRACTICE_PROBLEMS.md'), $practice, $encoding)
Update-RootReadmeTopicDirectory

Write-Output "Created topic scaffold: $topicPath"
