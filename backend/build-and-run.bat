@echo off
echo Building the application with Maven...

call mvn clean package

if %errorlevel% neq 0 (
    echo Error: Maven build failed
    exit /b %errorlevel%
)

echo Build successful!

echo Running the application...
java -jar target/weather-forecast-app-1.0.0.jar

if %errorlevel% neq 0 (
    echo Error: Failed to start the application
    exit /b %errorlevel%
)

echo Application started successfully!