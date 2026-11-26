@echo off
@REM Simple Maven Wrapper script for Customer Support Chatbot Project
setlocal

set "SCRATCH_MAVEN=%~dp0..\apache-maven-3.9.6\bin\mvn.cmd"

if exist "%SCRATCH_MAVEN%" (
    call "%SCRATCH_MAVEN%" %*
) else (
    where mvn >nul 2>nul
    if %ERRORLEVEL% equ 0 (
        call mvn %*
    ) else (
        echo [ERROR] Maven not found! Please ensure Maven 3.9+ is installed or located at %SCRATCH_MAVEN%.
        exit /b 1
    )
)
