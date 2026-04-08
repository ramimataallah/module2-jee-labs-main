$ErrorActionPreference = 'Stop'

Write-Host '=== Install Java 17 + Maven ===' -ForegroundColor Cyan

$wingetCmd = Get-Command winget -ErrorAction SilentlyContinue
if (-not $wingetCmd) {
    throw 'winget is not available. Install App Installer from Microsoft Store and retry.'
}

Write-Host '1) Installing/upgrading Temurin JDK 17...' -ForegroundColor Yellow
winget install --id EclipseAdoptium.Temurin.17.JDK --exact --accept-source-agreements --accept-package-agreements --silent

Write-Host '2) Resolving JDK and Maven locations...' -ForegroundColor Yellow
$jdkPath = Get-ChildItem 'C:\Program Files\Eclipse Adoptium' -Directory -ErrorAction SilentlyContinue |
    Where-Object { $_.Name -like 'jdk-17*' } |
    Sort-Object Name -Descending |
    Select-Object -First 1 -ExpandProperty FullName

if (-not $jdkPath) {
    throw 'JDK 17 was installed but path was not found under C:\Program Files\Eclipse Adoptium.'
}

$mavenCmd = Get-Command mvn.cmd -ErrorAction SilentlyContinue
if (-not $mavenCmd) {
    $mavenCmd = Get-Command mvn -ErrorAction SilentlyContinue
}

$mavenHome = $null
if ($mavenCmd) {
    $mavenBin = Split-Path -Parent $mavenCmd.Source
    $mavenHome = Split-Path -Parent $mavenBin
} else {
    Write-Host 'Maven not found in winget packages on this machine. Using ZIP fallback...' -ForegroundColor Yellow
    $toolsDir = Join-Path $env:USERPROFILE 'tools'
    $zipPath = Join-Path $toolsDir 'apache-maven-3.9.9-bin.zip'
    $extractDir = Join-Path $toolsDir 'apache-maven-3.9.9'
    $downloadUrl = 'https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip'

    New-Item -ItemType Directory -Path $toolsDir -Force | Out-Null
    Invoke-WebRequest -Uri $downloadUrl -OutFile $zipPath
    if (Test-Path $extractDir) {
        Remove-Item $extractDir -Recurse -Force
    }
    Expand-Archive -Path $zipPath -DestinationPath $toolsDir -Force

    $mavenHome = $extractDir
    $mavenBin = Join-Path $mavenHome 'bin'
}

Write-Host '3) Configuring user environment variables...' -ForegroundColor Yellow
[Environment]::SetEnvironmentVariable('JAVA_HOME', $jdkPath, 'User')
[Environment]::SetEnvironmentVariable('MAVEN_HOME', $mavenHome, 'User')

$userPath = [Environment]::GetEnvironmentVariable('Path', 'User')
if (-not $userPath) { $userPath = '' }

$pathEntries = $userPath -split ';' | Where-Object { $_ -ne '' }
if ($pathEntries -notcontains "$jdkPath\bin") {
    $pathEntries += "$jdkPath\bin"
}
if ($pathEntries -notcontains "$mavenHome\bin") {
    $pathEntries += "$mavenHome\bin"
}

$newUserPath = ($pathEntries | Select-Object -Unique) -join ';'
[Environment]::SetEnvironmentVariable('Path', $newUserPath, 'User')

$env:JAVA_HOME = $jdkPath
$env:MAVEN_HOME = $mavenHome
$env:Path = "$newUserPath;$([Environment]::GetEnvironmentVariable('Path','Machine'))"

Write-Host '4) Checking versions...' -ForegroundColor Yellow
java -version
mvn -v

Write-Host '=== Done ===' -ForegroundColor Green
Write-Host 'If needed, reopen VS Code terminal to refresh PATH.' -ForegroundColor Green
