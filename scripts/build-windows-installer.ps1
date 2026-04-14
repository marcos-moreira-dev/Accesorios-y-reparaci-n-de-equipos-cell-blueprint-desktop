$ErrorActionPreference = "Stop"

param(
    [switch]$SkipMsi,
    [string]$Temurin21Home = "C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"
)

function Write-Step {
    param([string]$Message)
    Write-Host ""
    Write-Host ("=== " + $Message + " ===") -ForegroundColor Cyan
    Add-LogLine ("=== " + $Message + " ===")
}

function Add-LogLine {
    param([string]$Message)
    if (-not [string]::IsNullOrWhiteSpace($script:LogFile)) {
        $Message | Out-File -FilePath $script:LogFile -Encoding utf8 -Append
    }
}

function Write-Info {
    param([string]$Message)
    Write-Host $Message -ForegroundColor Gray
    Add-LogLine $Message
}

function Write-Ok {
    param([string]$Message)
    Write-Host $Message -ForegroundColor Green
    Add-LogLine $Message
}

function Write-WarnLine {
    param([string]$Message)
    Write-Host $Message -ForegroundColor Yellow
    Add-LogLine $Message
}

function Invoke-External {
    param(
        [Parameter(Mandatory=$true)][string]$FilePath,
        [string[]]$Arguments = @(),
        [string]$WorkingDirectory = $ProjectDir,
        [string]$FriendlyName = $FilePath,
        [string]$ErrorMessage = "El comando externo fallo."
    )

    Write-Info ("Comando: " + $FilePath + " " + (($Arguments | ForEach-Object {
        if ($_ -match '\s') { '"' + $_ + '"' } else { $_ }
    }) -join ' '))
    Write-Info ("Directorio de trabajo: " + $WorkingDirectory)

    $stdoutFile = Join-Path $logDir (([guid]::NewGuid().ToString()) + '.stdout.log')
    $stderrFile = Join-Path $logDir (([guid]::NewGuid().ToString()) + '.stderr.log')

    $proc = Start-Process -FilePath $FilePath `
        -ArgumentList $Arguments `
        -WorkingDirectory $WorkingDirectory `
        -Wait -PassThru -NoNewWindow `
        -RedirectStandardOutput $stdoutFile `
        -RedirectStandardError $stderrFile

    $stdout = if (Test-Path $stdoutFile) { Get-Content $stdoutFile -Raw } else { '' }
    $stderr = if (Test-Path $stderrFile) { Get-Content $stderrFile -Raw } else { '' }

    if (-not [string]::IsNullOrWhiteSpace($stdout)) {
        Write-Host $stdout
        Add-LogLine $stdout
    }
    if (-not [string]::IsNullOrWhiteSpace($stderr)) {
        Write-Host $stderr
        Add-LogLine $stderr
    }

    Remove-Item $stdoutFile, $stderrFile -Force -ErrorAction SilentlyContinue

    if ($proc.ExitCode -ne 0) {
        throw ($ErrorMessage + " ExitCode=" + $proc.ExitCode)
    }

    Write-Ok ($FriendlyName + " finalizo correctamente.")
    return [pscustomobject]@{
        ExitCode = $proc.ExitCode
        StdOut   = $stdout
        StdErr   = $stderr
        AllText  = ($stdout + "`n" + $stderr)
    }
}

function Get-PomValue {
    param(
        [xml]$Pom,
        [string]$XPath
    )

    $ns = New-Object System.Xml.XmlNamespaceManager($Pom.NameTable)
    $ns.AddNamespace("m", "http://maven.apache.org/POM/4.0.0")
    $node = $Pom.SelectSingleNode($XPath, $ns)
    if (-not $node) {
        throw "No se pudo leer '$XPath' desde pom.xml"
    }
    return $node.InnerText.Trim()
}

$ProjectDir = Split-Path -Parent $PSScriptRoot
$PomPath = Join-Path $ProjectDir "pom.xml"
$timestamp = Get-Date -Format "yyyyMMdd_HHmmss"
$logDir = Join-Path $ProjectDir "target\installer-logs"
New-Item -ItemType Directory -Path $logDir -Force | Out-Null
$script:LogFile = Join-Path $logDir ("build-installer-" + $timestamp + ".log")
"Build iniciado: $(Get-Date -Format s)" | Out-File -FilePath $script:LogFile -Encoding utf8

if (-not (Test-Path $PomPath)) {
    throw "No se encontro pom.xml en: $ProjectDir"
}

Write-Step "Contexto inicial"
Write-Info ("Proyecto: " + $ProjectDir)
Write-Info ("Log principal: " + $script:LogFile)
Write-Info ("Temurin21Home configurado: " + $Temurin21Home)
Write-Info ("SkipMsi: " + $SkipMsi)

if (Test-Path (Join-Path $Temurin21Home "bin\java.exe")) {
    $env:JAVA_HOME = $Temurin21Home
    $env:PATH = "$Temurin21Home\bin;$env:PATH"
    Write-Ok ("JAVA_HOME fijado a: " + $env:JAVA_HOME)
} else {
    Write-WarnLine "No se encontro java.exe en Temurin21Home. Se intentara usar el JAVA_HOME/PATH actual."
}

Write-Step "Validando Java 21, Maven y jpackage"
$javaResult = Invoke-External -FilePath "java" -Arguments @("-version") -FriendlyName "java -version" -ErrorMessage "Java no esta disponible en PATH ni en la ruta configurada de Temurin 21."
$javaVersionText = $javaResult.AllText
if ($javaVersionText -notmatch 'version "21\.') {
    throw "Este script exige Java 21. Ajusta JAVA_HOME a Eclipse Temurin 21."
}
Write-Ok "Version de Java valida para este build."

Invoke-External -FilePath "mvn" -Arguments @("-v") -FriendlyName "mvn -v" -ErrorMessage "Maven no esta disponible en PATH." | Out-Null
Invoke-External -FilePath "jpackage" -Arguments @("--version") -FriendlyName "jpackage --version" -ErrorMessage "jpackage no esta disponible. Usa un JDK 21 completo, no solo un JRE." | Out-Null

[xml]$pom = Get-Content $PomPath
$artifactId = Get-PomValue -Pom $pom -XPath "/m:project/m:artifactId"
$version = Get-PomValue -Pom $pom -XPath "/m:project/m:version"
$mainClass = Get-PomValue -Pom $pom -XPath "/m:project/m:properties/m:main.class"

$appVersion = ($version -replace '-SNAPSHOT$', '')
if ([string]::IsNullOrWhiteSpace($appVersion)) {
    throw "No se pudo derivar una version valida de app-version desde pom.xml"
}

$jarName = "$artifactId-$version.jar"
$targetDir = Join-Path $ProjectDir "target"
$dependencyDir = Join-Path $targetDir "dependency"
$inputDir = Join-Path $targetDir "installer-input"
$outputDir = Join-Path $targetDir "installer"
$appImageDir = Join-Path $outputDir "TechnicellDemo"
$jarPath = Join-Path $targetDir $jarName
$iconPath = Join-Path $ProjectDir "src\main\resources\icons\app.ico"

Write-Step "Resumen de valores detectados"
Write-Info ("artifactId: " + $artifactId)
Write-Info ("version: " + $version)
Write-Info ("mainClass: " + $mainClass)
Write-Info ("jar esperado: " + $jarPath)
Write-Info ("directorio de dependencias: " + $dependencyDir)
Write-Info ("directorio input jpackage: " + $inputDir)
Write-Info ("directorio salida jpackage: " + $outputDir)

Push-Location $ProjectDir
try {
    Write-Step "Compilando proyecto y copiando dependencias runtime"
    Invoke-External -FilePath "mvn" -Arguments @("-DskipTests", "clean", "package", "dependency:copy-dependencies", "-DincludeScope=runtime") -FriendlyName "Build Maven" -ErrorMessage "Fallo Maven al compilar o copiar dependencias." | Out-Null

    if (-not (Test-Path $jarPath)) {
        throw "No se encontro el jar principal esperado: $jarPath"
    }
    Write-Ok ("Jar principal detectado: " + $jarPath)

    Write-Step "Preparando directorio plano para jpackage"
    if (Test-Path $inputDir) {
        Write-Info "Eliminando installer-input anterior..."
        Remove-Item $inputDir -Recurse -Force
    }
    New-Item -ItemType Directory -Path $inputDir | Out-Null
    Write-Info ("Copiando jar principal a: " + $inputDir)
    Copy-Item $jarPath $inputDir

    if (Test-Path $dependencyDir) {
        $deps = Get-ChildItem $dependencyDir -Filter *.jar
        Write-Info ("Dependencias runtime detectadas: " + $deps.Count)
        foreach ($dep in $deps) {
            Copy-Item $dep.FullName $inputDir
        }
    } else {
        Write-WarnLine "No existe target\\dependency."
    }

    $flatJars = Get-ChildItem $inputDir -Filter *.jar
    Write-Info ("Jars copiados al input de jpackage: " + $flatJars.Count)
    foreach ($jar in $flatJars) {
        Write-Info ("  - " + $jar.Name)
    }

    if (-not ($flatJars | Where-Object { $_.Name -ne $jarName })) {
        throw "No se copiaron dependencias runtime al directorio de instalacion."
    }

    if (Test-Path $outputDir) {
        Write-Info "Eliminando salida anterior de jpackage..."
        Remove-Item $outputDir -Recurse -Force
    }
    New-Item -ItemType Directory -Path $outputDir | Out-Null

    $commonArgs = @(
        '--name', 'TechnicellDemo',
        '--dest', $outputDir,
        '--input', $inputDir,
        '--main-jar', $jarName,
        '--main-class', $mainClass,
        '--app-version', $appVersion,
        '--vendor', 'Marcos Moreira',
        '--java-options', '-Dfile.encoding=UTF-8',
        '--java-options', '--add-opens=javafx.graphics/com.sun.javafx.tk=ALL-UNNAMED'
    )

    if (Test-Path $iconPath) {
        $commonArgs += @('--icon', $iconPath)
        Write-Info ("Icono detectado: " + $iconPath)
    } else {
        Write-WarnLine "No se encontro icono .ico. Se continuara sin icono personalizado."
    }

    Write-Step "Generando app-image para validar arranque real"
    Invoke-External -FilePath "jpackage" -Arguments ($commonArgs + @('--type', 'app-image')) -FriendlyName "jpackage app-image" -ErrorMessage "Fallo jpackage al generar el app-image." | Out-Null

    $appExe = Join-Path $appImageDir 'TechnicellDemo.exe'
    if (-not (Test-Path $appExe)) {
        throw "No se genero el ejecutable del app-image: $appExe"
    }

    Write-Ok ("App-image listo en: " + $appImageDir)
    Write-Info ("Ejecutable detectado: " + $appExe)
    Write-WarnLine "Prueba primero este .exe antes de instalar el MSI si quieres aislar mejor el problema."

    if (-not $SkipMsi) {
        Write-Step "Generando instalador MSI"
        Invoke-External -FilePath "jpackage" -Arguments ($commonArgs + @('--type', 'msi', '--win-shortcut', '--win-menu', '--win-dir-chooser', '--win-per-user-install')) -FriendlyName "jpackage msi" -ErrorMessage "Fallo jpackage al generar el MSI. Si falta WiX, instala WiX Toolset y vuelve a ejecutar." | Out-Null
        $msis = Get-ChildItem -Path $outputDir -Filter *.msi -File -ErrorAction SilentlyContinue
        if ($msis.Count -eq 0) {
            throw "jpackage reporto exito, pero no encontre ningun .msi en: $outputDir"
        }
        foreach ($msi in $msis) {
            Write-Ok ("MSI generado: " + $msi.FullName)
        }
    } else {
        Write-WarnLine "Se omitio la generacion del MSI por parametro -SkipMsi."
    }

    Write-Step "Build finalizado"
    Write-Ok "Proceso completado correctamente."
    Write-Info ("Revisa el log si quieres auditoria completa: " + $script:LogFile)
}
catch {
    Add-LogLine ("ERROR: " + $_.Exception.Message)
    Write-Host "" 
    Write-Host ("ERROR: " + $_.Exception.Message) -ForegroundColor Red
    Write-Host ("Log principal: " + $script:LogFile) -ForegroundColor Yellow
    exit 1
}
finally {
    Pop-Location
}
