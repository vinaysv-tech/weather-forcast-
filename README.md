# Weather Forecast App

A modern weather forecasting application with a sleek UI and real-time data.

## Features

- Real-time weather data for any city
- 5-day forecast with detailed charts
- Responsive design that works on all devices
- User authentication (mock implementation)
- Beautiful data visualizations

## How to Run

1. **Start the Server**:
   ```bash
   cd backend
   node server.js
   ```

2. **Access the Application**:
   Open your browser and navigate to `http://localhost:8080`

## Project Structure

```
weather-app/
├── backend/
│   ├── server.js        # Node.js server implementation
│   └── ...
├── frontend/
│   ├── css/
│   │   └── styles.css   # Main stylesheet with modern design
│   ├── js/
│   │   ├── app.js       # Main application logic
│   │   ├── weather.js   # Weather functionality
│   │   └── ...
│   ├── index.html       # Home page
│   ├── login.html       # User login page
│   ├── signup.html      # User registration page
│   └── user-dashboard.html  # Weather dashboard
└── ...
```

## API Endpoints

- `GET /api/weather?city={city}` - Get current weather for a city
- `POST /api/auth/login` - User login (mock)
- `POST /api/auth/logout` - User logout (mock)

## Design Highlights

- Modern glassmorphism UI with blur effects
- Gradient color schemes
- Responsive layout for all screen sizes
- Smooth animations and transitions
- Data visualization with Chart.js

## Technologies Used

- **Frontend**: HTML5, CSS3, JavaScript, Chart.js
- **Backend**: Node.js, Express-like custom server
- **APIs**: Mock weather data (can be extended to use real weather APIs)

## Troubleshooting

If you encounter any issues:

1. Make sure the server is running on port 8080
2. Check that no other applications are using the port
3. Verify that Node.js is installed on your system

For any "Failed to fetch" errors:
- Ensure the backend server is running
- Check the browser's developer console for specific error messages
- Verify that the API endpoints are accessible

# Weather Forecast Application

A full-stack weather forecast application built with Spring Boot backend and HTML/CSS/JavaScript frontend, with optional React integration.

## Features

- User authentication (sign up / sign in)
- Real-time weather updates
- Responsive, mobile-friendly UI
- Clean and intuitive design
- RESTful API for weather data
- Optional React frontend

## Project Structure

```
weather-app/
├── backend/              # Spring Boot backend
│   ├── src/
│   │   └── main/
│   │       ├── java/     # Java source files
│   │       └── resources/ # Configuration files
│   └── pom.xml           # Maven configuration
├── frontend/             # Static frontend files
│   ├── index.html        # Home page
│   ├── login.html        # Login page
│   ├── signup.html       # Signup page
│   ├── landing.html      # Weather dashboard
│   ├── css/              # Stylesheets
│   └── js/               # JavaScript files
├── react-frontend/       # React frontend files
│   └── weather-app.html  # React application
├── deploy.bat            # Windows deployment script
├── deploy.sh             # Unix deployment script
├── proxy-server.js       # Node.js proxy server for React
├── REACT_INTEGRATION.md  # React integration guide
├── DEPLOYMENT_INSTRUCTIONS.md
├── NETWORK_ACCESS_GUIDE.md
└── README.md
```

## Technologies Used

### Backend
- Java 17
- Spring Boot 3.1
- Maven
- OpenWeatherMap API

### Frontend (Original)
- HTML5
- CSS3
- JavaScript (ES6+)
- Node.js (for dependency management)

### Frontend (React - Optional)
- React 18
- Node.js proxy server
- Express.js

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Node.js and npm
- OpenWeatherMap API key

### Installation

1. Clone the repository
2. Get an API key from [OpenWeatherMap](https://openweathermap.org/api)
3. Update the API key in `backend/src/main/resources/application.properties`
4. Run the deployment script:
   - Windows: `deploy.bat`
   - Linux/Mac: `./deploy.sh`

### Running with Original Frontend

1. Start the Spring Boot backend:
   ```bash
   cd backend
   mvn spring-boot:run
   ```

2. Access the application at http://localhost:8080

### Running with React Frontend

1. Start the Spring Boot backend:
   ```bash
   cd backend
   mvn spring-boot:run
   ```

2. In a new terminal, start the Node.js proxy server:
   ```bash
   npm run proxy
   ```

3. Access the React application at http://localhost:3001

## API Endpoints

- `GET /api/weather?city={city}` - Get weather data for a specific city

## Deployment

See [DEPLOYMENT_INSTRUCTIONS.md](DEPLOYMENT_INSTRUCTIONS.md) for detailed deployment instructions.

## React Integration

See [REACT_INTEGRATION.md](REACT_INTEGRATION.md) for detailed instructions on running the application with the React frontend.

## Network Configuration

See [NETWORK_ACCESS_GUIDE.md](NETWORK_ACCESS_GUIDE.md) for network access and firewall configuration.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a pull request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- [OpenWeatherMap](https://openweathermap.org/api) for weather data
- [Spring Boot](https://spring.io/projects/spring-boot) for the backend framework
- [React](https://reactjs.org/) for the frontend framework

# Weather App - Setup and Running Instructions

## Prerequisites
1. Java 17 or higher
2. Maven 3.6 or higher
3. An OpenWeatherMap API key (free)

## Quick Start (Simple Server - Recommended for Testing)
For a quick test without dependencies:

1. Open a terminal/command prompt
2. Navigate to the backend directory:
   ```
   cd weather-app/backend
   ```
3. Run the simple server:
   ```
   run-simple.bat
   ```
4. Open your browser and go to: http://localhost:8080

This will start a standalone server that serves the frontend files and provides mock weather data.

## Full Setup Instructions

### 1. Get OpenWeatherMap API Key
1. Go to https://openweathermap.org/api
2. Sign up for a free account
3. Copy your API key

### 2. Configure the Application
1. Open `src/main/resources/application.properties`
2. Replace `YOUR_API_KEY_HERE` with your actual OpenWeatherMap API key:
   ```
   openweathermap.api.key=your_actual_api_key_here
   ```

### 3. Build and Run the Application
Option 1: Using Maven (recommended)
```
cd backend
mvn clean package
java -jar target/weather-forecast-app-1.0.0.jar
```

Option 2: Using the build script
```
cd backend
build-and-run.bat
```

Option 3: Manual compilation (for development)
```
cd backend
run.bat
```

### 4. Access the Application
1. Backend API will be available at: http://localhost:8080
2. Frontend files are served from the frontend directory
3. Open frontend/index.html in your browser

## Troubleshooting

### "Failed to fetch" Error
This error typically occurs when:
1. The backend server is not running
2. The API key is not configured
3. There's a network connectivity issue

To resolve:
1. Make sure the backend is running on port 8080
2. Check that your API key is properly configured
3. Verify network connectivity to openweathermap.org

### Port Conflicts
If port 8080 is already in use, change it in `application.properties`:
```
server.port=8081
```

### CORS Issues
CORS is already configured in the application. If you still experience issues:
1. Make sure you're accessing the frontend from the same host as the backend
2. Check browser console for specific CORS error messages
