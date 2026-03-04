@echo off
echo Compiling simple server...
javac SimpleServer.java

if %errorlevel% neq 0 (
    echo Error: Compilation failed
    exit /b %errorlevel%
)

echo Compilation successful!

echo Running the simple server...
java SimpleServer

if %errorlevel% neq 0 (
    echo Error: Failed to start the application
    exit /b %errorlevel%
)

echo Application started successfully!
echo.
echo The application should now be accessible at http://localhost:8080