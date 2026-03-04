@echo off
echo Weather Forecast Application Deployment Script
echo ============================================

echo Building the backend...
cd backend
call mvn clean package

if %errorlevel% neq 0 (
    echo Error: Backend build failed
    exit /b %errorlevel%
)

echo Backend build successful!

echo Starting the application...
java -jar target/weather-forecast-app-1.0.0.jar

if %errorlevel% neq 0 (
    echo Error: Failed to start the application
    exit /b %errorlevel%
)

echo Application started successfully!
echo You can access the application at http://localhost:8080