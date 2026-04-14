@echo off
setlocal

set "PROJECT_DIR=%~dp0"
set "TEMURIN_21_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"

if exist "%TEMURIN_21_HOME%\bin\java.exe" (
    set "JAVA_HOME=%TEMURIN_21_HOME%"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
)

echo ==========================================
echo AppDemo Demo Desktop
echo ==========================================
echo Proyecto: %PROJECT_DIR%
if defined JAVA_HOME echo JAVA_HOME: %JAVA_HOME%

pushd "%PROJECT_DIR%"
if errorlevel 1 (
    echo No se pudo abrir el directorio del proyecto.
    exit /b 1
)

echo.
if defined JAVA_HOME (
    "%JAVA_HOME%\bin\java.exe" -version
) else (
    java -version
)
if errorlevel 1 (
    echo Java no esta disponible.
    popd
    exit /b 1
)

echo.
mvn -v
if errorlevel 1 (
    echo Maven no esta disponible o no esta en PATH.
    popd
    exit /b 1
)

echo.
echo Ejecutando AppDemo...
call mvn javafx:run
set "EXIT_CODE=%ERRORLEVEL%"

popd
exit /b %EXIT_CODE%
