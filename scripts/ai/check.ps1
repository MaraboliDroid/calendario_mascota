$ErrorActionPreference = 'Stop'

$repoRoot = Resolve-Path (Join-Path $PSScriptRoot '..\..')
Set-Location $repoRoot

$defaultWindowsSdk = Join-Path $env:LOCALAPPDATA 'Android\Sdk'
if (-not $env:ANDROID_HOME -and (Test-Path $defaultWindowsSdk)) {
    $env:ANDROID_HOME = (Resolve-Path $defaultWindowsSdk).Path
}

if (Test-Path '.\gradlew.bat') {
    & .\gradlew.bat assembleDebug
} elseif (Test-Path '.\gradlew') {
    & .\gradlew assembleDebug
} else {
    throw 'Gradle wrapper not found. Expected gradlew.bat or gradlew at repository root.'
}

if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}
