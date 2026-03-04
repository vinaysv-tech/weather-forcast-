# Weather Forecast Application Deployment Instructions

## Prerequisites

Before deploying the application, ensure you have the following installed:

1. Java 17 or higher
2. Maven 3.6 or higher
3. Node.js and npm (for frontend dependencies)
4. An OpenWeatherMap API key (free account available at https://openweathermap.org/api)

## Setup Instructions

### 1. Configure API Key

1. Sign up for a free account at [OpenWeatherMap](https://openweathermap.org/api)
2. Get your API key from the dashboard
3. Update the `application.properties` file in the backend:
   ```
   openweathermap.api.key=YOUR_API_KEY_HERE
   ```

### 2. Build and Run the Application

#### Option 1: Using Deployment Scripts

##### On Windows:
```cmd
deploy.bat
```

##### On Linux/Mac:
```bash
./deploy.sh
```

#### Option 2: Manual Deployment

1. Build the backend:
   ```bash
   cd backend
   mvn clean package
   ```

2. Run the application:
   ```bash
   java -jar target/weather-forecast-app-1.0.0.jar
   ```

### 3. Access the Application

Once the application is running, you can access it at:
- http://localhost:8080

The application serves the frontend files directly from the `frontend` directory.

## Project Structure

```
weather-app/
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/weatherapp/
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
├── frontend/
│   ├── index.html
│   ├── login.html
│   ├── signup.html
│   ├── landing.html
│   ├── css/
│   │   └── styles.css
│   └── js/
│       ├── app.js
│       └── weather.js
├── deploy.bat
├── deploy.sh
├── DEPLOYMENT_INSTRUCTIONS.md
└── NETWORK_ACCESS_GUIDE.md
```

## Troubleshooting

### Common Issues

1. **Port already in use**: If port 8080 is already in use, change the port in `application.properties`:
   ```
   server.port=8081
   ```

2. **API Key Issues**: If weather data is not loading, verify your OpenWeatherMap API key is correct and active.

3. **Frontend Files Not Loading**: Ensure the backend can access the frontend directory. The application expects the frontend directory to be in the parent directory of the backend.

### Logs

Application logs can be found in the console where you started the application. For production deployments, consider configuring logging to files.