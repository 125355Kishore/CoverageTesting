@echo off
echo =====================================
echo Running Self-Healing Test Framework
echo =====================================
echo.

cd /d "%~dp0"

for /f "tokens=3" %%V in ('java -version 2^>^&1 ^| findstr /i "version"') do set "JAVA_VERSION=%%~V"
if not "%JAVA_VERSION:~0,3%"=="17." (
    echo Java 17 is required. Detected: %JAVA_VERSION%
    exit /b 1
)

echo Cleaning previous build...
call mvn clean

echo.
echo Compiling project...
call mvn compile test-compile

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Compilation failed! Check the errors above.
    pause
    exit /b 1
)

echo.
echo ✅ Compilation successful!
echo.
echo Running tests...
echo.

call mvn test

echo.
echo =====================================
echo Test execution completed
echo =====================================
echo.
pause
