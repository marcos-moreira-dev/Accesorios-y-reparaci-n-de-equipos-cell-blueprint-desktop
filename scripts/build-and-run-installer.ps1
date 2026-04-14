$ErrorActionPreference = "Stop"

function Write-Step {
    param([string]$Message)
    Write-Host ""
    Write-Host ("=== " + $Message + " ===") -ForegroundColor Cyan
}

$ProjectDir = Split-Path -Parent $PSScriptRoot
$BuildScript = Join-Path $PSScriptRoot "build-windows-installer.ps1"

if (-not (Test-Path $BuildScript)) {
    throw "No se encontro el script base de build: $BuildScript"
}

Write-Step "Construyendo app-image y MSI"
& $BuildScript
if ($LASTEXITCODE -ne 0) {
    throw "El build del instalador fallo."
}

$InstallerDir = Join-Path $ProjectDir "target\installer"
$Msi = Get-ChildItem -Path $InstallerDir -Filter *.msi -File -ErrorAction SilentlyContinue |
    Sort-Object LastWriteTime -Descending |
    Select-Object -First 1

if ($null -ne $Msi) {
    Write-Step "Abriendo instalador MSI"
    Write-Host "Instalador encontrado: $($Msi.FullName)" -ForegroundColor Green
    Start-Process -FilePath $Msi.FullName
    Write-Host "Se abrio el MSI. Sigue el asistente de instalacion de Windows." -ForegroundColor Yellow
    return
}

$AppExe = Join-Path $InstallerDir "TechnicellDemo\TechnicellDemo.exe"
if (Test-Path $AppExe) {
    Write-Step "No hubo MSI, pero si app-image"
    Write-Host "No encontre un MSI generado. Puede faltar WiX o haber cambiado la salida." -ForegroundColor Yellow
    Write-Host "Abriendo la carpeta del app-image para que pruebes el ejecutable directamente." -ForegroundColor Yellow
    Start-Process explorer.exe "/select,`"$AppExe`""
    return
}

throw "El build termino, pero no encontre ni MSI ni app-image utilizable en $InstallerDir"
