@echo off
title AI Chatbot for Customer Support - Spring Boot and JPA
color 0B

echo ==============================================================================
echo        AI CHATBOT FOR CUSTOMER SUPPORT (SPRING BOOT ^& JPA)
echo ==============================================================================
echo.

:: Ensure we are running from the project folder
cd /d "%~dp0"

:: 1. Check if Java is installed
echo [1/3] Checking Java installation...
java -version >nul 2>&1
if %ERRORLEVEL% neq 0 (
    color 0C
    echo [ERROR] Java is not recognized on your system.
    echo Please ensure Java 21 (or newer) is installed and added to your PATH.
    echo.
    pause
    exit /b 1
)
echo      Java is detected successfully!
echo.

:: 2. Locate Maven executable
echo [2/3] Locating Maven build tool...
set "MAVEN_CMD="

if exist "%~dp0mvnw.cmd" (
    set "MAVEN_CMD=%~dp0mvnw.cmd"
) else if exist "%~dp0..\apache-maven-3.9.6\bin\mvn.cmd" (
    set "MAVEN_CMD=%~dp0..\apache-maven-3.9.6\bin\mvn.cmd"
) else (
    where mvn >nul 2>&1
    if %ERRORLEVEL% equ 0 (
        set "MAVEN_CMD=mvn"
    )
)

if "%MAVEN_CMD%"=="" (
    color 0C
    echo [ERROR] Could not find Maven or mvnw.cmd in the project folder.
    echo.
    pause
    exit /b 1
)
echo      Maven executable found!
echo.

:: 3. Automatically launch the browser after a few seconds
echo [3/3] Preparing to open browser automatically...
start "" cmd /c "timeout /t 7 /nobreak >nul && start http://localhost:8081/"

echo.
echo ==============================================================================
echo   Starting Spring Boot Application on http://localhost:8081/ ...
echo   (Your default web browser will open automatically in a few seconds!)
echo   To stop the server, press Ctrl + C in this window.
echo ==============================================================================
echo.

:: Run Spring Boot
call "%MAVEN_CMD%" spring-boot:run

if %ERRORLEVEL% neq 0 (
    color 0C
    echo.
    echo [ERROR] Application failed to start or was stopped with an error.
    echo.
)

pause
