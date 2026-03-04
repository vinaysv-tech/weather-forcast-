@echo off
echo Setting up Java classpath for IDE...

REM Set M2_REPO environment variable
set M2_REPO=C:\Users\techv\.m2\repository
echo M2_REPO set to: %M2_REPO%

REM Verify Maven can access the repository
mvn dependency:build-classpath > nul 2>&1
if %errorlevel% equ 0 (
    echo Maven dependencies verified successfully
) else (
    echo Warning: Maven dependency verification failed
)

echo.
echo To fix IDE classpath issues:
echo 1. Restart your IDE/VS Code
echo 2. The M2_REPO environment variable is now set
echo 3. The IDE should be able to resolve Maven dependencies
echo.

REM Optional: Regenerate Eclipse files with proper paths
echo Regenerating Eclipse project files...
mvn eclipse:clean eclipse:eclipse -DdownloadSources=true

echo Setup complete!
pause