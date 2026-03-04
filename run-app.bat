@echo off
echo Starting Weather Forecast App...
echo.

cd backend
if %errorlevel% neq 0 (
    echo Error: Could not change to backend directory
    exit /b %errorlevel%
)

echo Starting server on port 8080...
echo.
echo The application will be available at http://localhost:8080
echo Press Ctrl+C to stop the server
echo.

node server.js

if %errorlevel% neq 0 (
    echo Error: Failed to start the server
    exit /b %errorlevel%
)