@echo off
setlocal EnableExtensions
chcp 65001 >nul

cd /d "%~dp0"

echo ================================================================
echo  APPDEMO - BUILD AUTOMATICO DE APP-IMAGE Y MSI
echo ================================================================
echo.

if not exist "pom.xml" (
    echo ERROR: Este archivo .bat debe estar en la raiz del proyecto.
    echo Debe estar en la misma carpeta donde esta pom.xml
    echo.
    pause
    exit /b 1
)

set "JAVA21_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"

set "APP_NAME=AppDemo"
set "APP_VERSION=1.0.0"
set "APP_VENDOR=Marcos Moreira"
set "MAIN_CLASS=com.marcosmoreira.appdemo.app.AppLauncher"

set "TARGET_DIR=target"
set "INPUT_DIR=%TARGET_DIR%\installer-fat-input"
set "APP_IMAGE_DIR=%TARGET_DIR%\installer-fat-app"
set "INSTALLER_DIR=%TARGET_DIR%\installer-dist"

set "LOG_DIR=.build-logs"
set "LOG_FILE=%LOG_DIR%\build-installer.log"

if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"

echo ================================================================ > "%LOG_FILE%"
echo INICIO DEL PROCESO >> "%LOG_FILE%"
echo PROYECTO: %CD% >> "%LOG_FILE%"
echo JAVA21_HOME: %JAVA21_HOME% >> "%LOG_FILE%"
echo ================================================================ >> "%LOG_FILE%"

echo [1/8] Cerrando procesos anteriores de AppDemo...
taskkill /im AppDemo.exe /f >nul 2>nul
taskkill /im java.exe /f >nul 2>nul
taskkill /im javaw.exe /f >nul 2>nul

echo [2/8] Validando Java 21 y jpackage...
if not exist "%JAVA21_HOME%\bin\java.exe" (
    echo ERROR: No existe java.exe en:
    echo %JAVA21_HOME%\bin\java.exe
    pause
    exit /b 1
)

if not exist "%JAVA21_HOME%\bin\jpackage.exe" (
    echo ERROR: No existe jpackage.exe en:
    echo %JAVA21_HOME%\bin\jpackage.exe
    pause
    exit /b 1
)

set "JAVA_HOME=%JAVA21_HOME%"
set "PATH=%JAVA21_HOME%\bin;%PATH%"

"%JAVA21_HOME%\bin\java.exe" -version >> "%LOG_FILE%" 2>&1
if errorlevel 1 (
    echo ERROR: Fallo java -version
    pause
    exit /b 1
)

"%JAVA21_HOME%\bin\jpackage.exe" --version >> "%LOG_FILE%" 2>&1
if errorlevel 1 (
    echo ERROR: Fallo jpackage --version
    pause
    exit /b 1
)

echo [3/8] Validando Maven...
where mvn >nul 2>nul
if errorlevel 1 (
    echo ERROR: Maven no esta en PATH.
    pause
    exit /b 1
)

call mvn -version >> "%LOG_FILE%" 2>&1
if errorlevel 1 (
    echo ERROR: Maven no respondio correctamente.
    pause
    exit /b 1
)

echo [4/8] Compilando fat jar con Maven Shade...
call mvn clean package -DskipTests >> "%LOG_FILE%" 2>&1
if errorlevel 1 (
    echo ERROR: Fallo Maven.
    echo Revisa:
    echo %LOG_FILE%
    powershell -NoProfile -Command "Get-Content -Path '%LOG_FILE%' -Tail 80"
    pause
    exit /b 1
)

echo [5/8] Preparando carpetas de empaquetado...
if exist "%INPUT_DIR%" rmdir /s /q "%INPUT_DIR%" >> "%LOG_FILE%" 2>&1
if exist "%APP_IMAGE_DIR%" rmdir /s /q "%APP_IMAGE_DIR%" >> "%LOG_FILE%" 2>&1
if exist "%INSTALLER_DIR%" rmdir /s /q "%INSTALLER_DIR%" >> "%LOG_FILE%" 2>&1

mkdir "%INPUT_DIR%" >> "%LOG_FILE%" 2>&1
mkdir "%APP_IMAGE_DIR%" >> "%LOG_FILE%" 2>&1
mkdir "%INSTALLER_DIR%" >> "%LOG_FILE%" 2>&1

echo [6/8] Buscando el jar final *-all.jar...
set "FAT_JAR="
set "FAT_JAR_NAME="

for /f "delims=" %%F in ('dir /b /a:-d "%TARGET_DIR%\*-all.jar" 2^>nul') do (
    set "FAT_JAR=%TARGET_DIR%\%%F"
    set "FAT_JAR_NAME=%%F"
    goto :jar_found
)

:jar_found
if not defined FAT_JAR (
    echo ERROR: No se encontro el fat jar *-all.jar en target\
    echo Revisa:
    echo %LOG_FILE%
    pause
    exit /b 1
)

echo FAT_JAR=%FAT_JAR% >> "%LOG_FILE%"
echo FAT_JAR_NAME=%FAT_JAR_NAME% >> "%LOG_FILE%"

copy /y "%FAT_JAR%" "%INPUT_DIR%\" >> "%LOG_FILE%" 2>&1
if errorlevel 1 (
    echo ERROR: No se pudo copiar el fat jar al directorio de instalacion.
    echo FAT_JAR=%FAT_JAR%
    echo INPUT_DIR=%INPUT_DIR%
    pause
    exit /b 1
)

set "ICON_FILE="
if exist "logo.ico" set "ICON_FILE=%CD%\logo.ico"
if not defined ICON_FILE if exist "src\main\resources\icon.ico" set "ICON_FILE=%CD%\src\main\resources\icon.ico"
if not defined ICON_FILE if exist "src\main\resources\icons\icon.ico" set "ICON_FILE=%CD%\src\main\resources\icons\icon.ico"
if not defined ICON_FILE if exist "src\main\resources\images\icon.ico" set "ICON_FILE=%CD%\src\main\resources\images\icon.ico"

echo [7/8] Generando app-image...
if defined ICON_FILE (
    "%JAVA21_HOME%\bin\jpackage.exe" ^
      --type app-image ^
      --dest "%APP_IMAGE_DIR%" ^
      --input "%INPUT_DIR%" ^
      --name "%APP_NAME%" ^
      --main-jar "%FAT_JAR_NAME%" ^
      --main-class "%MAIN_CLASS%" ^
      --app-version "%APP_VERSION%" ^
      --vendor "%APP_VENDOR%" ^
      --icon "%ICON_FILE%" >> "%LOG_FILE%" 2>&1
) else (
    "%JAVA21_HOME%\bin\jpackage.exe" ^
      --type app-image ^
      --dest "%APP_IMAGE_DIR%" ^
      --input "%INPUT_DIR%" ^
      --name "%APP_NAME%" ^
      --main-jar "%FAT_JAR_NAME%" ^
      --main-class "%MAIN_CLASS%" ^
      --app-version "%APP_VERSION%" ^
      --vendor "%APP_VENDOR%" >> "%LOG_FILE%" 2>&1
)

if errorlevel 1 (
    echo ERROR: Fallo la generacion del app-image.
    echo Revisa:
    echo %LOG_FILE%
    powershell -NoProfile -Command "Get-Content -Path '%LOG_FILE%' -Tail 80"
    pause
    exit /b 1
)

echo [8/8] Generando MSI...
if defined ICON_FILE (
    "%JAVA21_HOME%\bin\jpackage.exe" ^
      --type msi ^
      --dest "%INSTALLER_DIR%" ^
      --input "%INPUT_DIR%" ^
      --name "%APP_NAME%" ^
      --main-jar "%FAT_JAR_NAME%" ^
      --main-class "%MAIN_CLASS%" ^
      --app-version "%APP_VERSION%" ^
      --vendor "%APP_VENDOR%" ^
      --win-dir-chooser ^
      --win-menu ^
      --win-shortcut ^
      --icon "%ICON_FILE%" >> "%LOG_FILE%" 2>&1
) else (
    "%JAVA21_HOME%\bin\jpackage.exe" ^
      --type msi ^
      --dest "%INSTALLER_DIR%" ^
      --input "%INPUT_DIR%" ^
      --name "%APP_NAME%" ^
      --main-jar "%FAT_JAR_NAME%" ^
      --main-class "%MAIN_CLASS%" ^
      --app-version "%APP_VERSION%" ^
      --vendor "%APP_VENDOR%" ^
      --win-dir-chooser ^
      --win-menu ^
      --win-shortcut >> "%LOG_FILE%" 2>&1
)

if errorlevel 1 (
    echo ERROR: Fallo la generacion del MSI.
    echo Revisa:
    echo %LOG_FILE%
    powershell -NoProfile -Command "Get-Content -Path '%LOG_FILE%' -Tail 80"
    pause
    exit /b 1
)

echo.
echo ================================================================
echo  BUILD COMPLETADO
echo ================================================================
echo.
echo Fat jar:
echo   %FAT_JAR%
echo.
echo App-image:
echo   %APP_IMAGE_DIR%\%APP_NAME%\%APP_NAME%.exe
echo.
echo Log:
echo   %LOG_FILE%
echo.

for /f "delims=" %%F in ('dir /b /a:-d "%INSTALLER_DIR%\*.msi" 2^>nul') do (
    echo Abriendo instalador: %INSTALLER_DIR%\%%F
    start "" "%INSTALLER_DIR%\%%F"
    goto :done
)

echo No se encontro el MSI final, pero no se reporto error.
echo Revisa la carpeta:
echo   %INSTALLER_DIR%

:done
pause
exit /b 0