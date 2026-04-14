$ErrorActionPreference = "Stop"

$PROJECT_DIR = Split-Path -Parent $MyInvocation.MyCommand.Path
$TEMURIN_21_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"

if (Test-Path "$TEMURIN_21_HOME\bin\java.exe") {
    $env:JAVA_HOME = $TEMURIN_21_HOME
    $env:PATH = "$TEMURIN_21_HOME\bin;$env:PATH"
}

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "AppDemo Demo Desktop" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Proyecto: $PROJECT_DIR"
if ($env:JAVA_HOME) { Write-Host "JAVA_HOME: $env:JAVA_HOME" }

Set-Location $PROJECT_DIR

Write-Host ""
if ($env:JAVA_HOME) {
    & "$env:JAVA_HOME\bin\java.exe" -version
} else {
    java -version
}
if ($LASTEXITCODE -ne 0) {
    Write-Host "Java no esta disponible." -ForegroundColor Red
    exit 1
}

Write-Host ""
mvn -v
if ($LASTEXITCODE -ne 0) {
    Write-Host "Maven no esta disponible o no esta en PATH." -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Ejecutando AppDemo..." -ForegroundColor Green
mvn javafx:run
exit $LASTEXITCODE
