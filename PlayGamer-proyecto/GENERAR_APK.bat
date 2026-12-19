@echo off
setlocal
cd /d "%~dp0"
title Play Gamer - Generador de APK

echo ========================================
echo          PLAY GAMER - APK BUILDER
echo ========================================
echo.

where gradle >nul 2>nul
if %errorlevel%==0 (
  set "GRADLE=gradle"
  goto build
)

if exist "%ProgramFiles%\Android\Android Studio\jbr\bin\java.exe" (
  echo Android Studio esta instalado, pero falta Gradle en PATH.
)

echo No se encontro Gradle.
echo.
echo INSTALACION NECESARIA:
echo 1. Instala Android Studio desde https://developer.android.com/studio
 echo 2. Abre Android Studio y deja que instale Android SDK 35.
echo 3. Abre la terminal de Android Studio en la carpeta de este proyecto.
echo 4. Ejecuta: gradle assembleDebug
 echo.
echo Cuando Gradle este instalado y agregado al PATH, vuelve a ejecutar este BAT.
echo.
pause
exit /b 1

:build
echo Compilando Play Gamer... Esto requiere Internet la primera vez.
%GRADLE% --no-daemon assembleDebug
if errorlevel 1 goto failed

echo.
echo APK GENERADO:
echo %~dp0app\build\outputs\apk\debug\app-debug.apk
if exist "%~dp0app\build\outputs\apk\debug\app-debug.apk" (
  explorer "%~dp0app\build\outputs\apk\debug"
)
echo.
pause
exit /b 0

:failed
echo.
echo ERROR: No se pudo compilar. Revisa Android SDK, Gradle e Internet.
echo.
pause
exit /b 1
