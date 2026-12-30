@echo off
setlocal
cd /d "%~dp0"

if not defined MAVEN_HOME set "MAVEN_HOME=%USERPROFILE%\Downloads\apache-maven-3.10.3-bin\apache-maven-3.10.3"
set "MAVEN_CMD="

if exist "%MAVEN_HOME%\bin\mvn.cmd" set "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"

if not defined MAVEN_CMD (
    for /f "delims=" %%M in ('where mvn.cmd 2^>nul') do (
        if not defined MAVEN_CMD set "MAVEN_CMD=%%M"
    )
)

if not defined MAVEN_CMD (
    echo Maven was not found.
    echo Set MAVEN_HOME to your extracted Maven folder or add Maven's bin folder to PATH.
    pause
    exit /b 1
)

call "%MAVEN_CMD%" clean javafx:run
set "RESULT=%ERRORLEVEL%"

if not "%RESULT%"=="0" echo SmartBus failed to start. Review the error above.
pause
exit /b %RESULT%
