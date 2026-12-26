@echo off
cd /d "%~dp0"
where java >nul 2>nul || (echo Install Java 8 or newer and set PATH. & pause & exit /b 1)
java -cp "SANDALUXE.jar;lib/*" sandaluxe.Main
if errorlevel 1 pause
