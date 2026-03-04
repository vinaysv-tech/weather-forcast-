#!/bin/bash

echo "Starting Weather Forecast App..."
echo

cd backend

if [ $? -ne 0 ]; then
    echo "Error: Could not change to backend directory"
    exit 1
fi

echo "Starting server on port 8080..."
echo
echo "The application will be available at http://localhost:8080"
echo "Press Ctrl+C to stop the server"
echo

node server.js

if [ $? -ne 0 ]; then
    echo "Error: Failed to start the server"
    exit 1
fi