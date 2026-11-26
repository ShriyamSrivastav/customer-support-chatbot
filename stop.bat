@echo off
title Stop AI Customer Support Chatbot
color 0E

echo ==============================================================================
echo        STOPPING AI CUSTOMER SUPPORT CHATBOT (PORT 8081)
echo ==============================================================================
echo.

set "STOPPED=0"
for /f "tokens=5" %%a in ('netstat -aon ^| findstr ":8081 "') do (
    if not "%%a"=="0" (
        echo Terminating process ID: %%a listening on port 8081...
        taskkill /F /PID %%a >nul 2>&1
        set "STOPPED=1"
    )
)

if "%STOPPED%"=="1" (
    echo.
    echo Server successfully stopped!
) else (
    echo No process was found running on port 8081.
)

echo.
pause
