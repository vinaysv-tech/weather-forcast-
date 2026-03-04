#!/bin/bash

echo "Weather Forecast Application Deployment Script"
echo "============================================"

echo "Building the backend..."
cd backend
./mvnw clean package

if [ $? -ne 0 ]; then
    echo "Error: Backend build failed"
    exit 1
fi

echo "Backend build successful!"

echo "Starting the application..."
java -jar target/weather-forecast-app-1.0.0.jar

if [ $? -ne 0 ]; then
    echo "Error: Failed to start the application"
    exit 1
fi

echo "Application started successfully!"
echo "You can access the application at http://localhost:8080"