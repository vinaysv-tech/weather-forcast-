# Network Access Guide

## Application Architecture

The Weather Forecast Application follows a client-server architecture:

- **Frontend**: Static HTML, CSS, and JavaScript files served by the backend
- **Backend**: Spring Boot application that serves frontend files and provides REST API
- **External API**: OpenWeatherMap API for weather data

## Network Flow

```
[Browser] --> [Spring Boot Backend (Port 8080)] --> [OpenWeatherMap API]
     ^                                                    |
     |                                                    |
     +----------------------------------------------------+
     (Static files: HTML, CSS, JS)
```

## Ports and Endpoints

### Backend Server
- **Port**: 8080 (default, configurable in application.properties)
- **Static File Serving**: All files in the `frontend` directory
- **API Endpoint**: `/api/weather` (GET request with city parameter)

### Example Requests

1. **Get Weather Data**:
   ```
   GET http://localhost:8080/api/weather?city=London
   ```

2. **Access Frontend Pages**:
   ```
   GET http://localhost:8080/
   GET http://localhost:8080/login.html
   GET http://localhost:8080/signup.html
   GET http://localhost:8080/landing.html
   ```

## Firewall and Network Configuration

### Local Development

No special firewall configuration is needed for local development.

### Server Deployment

When deploying to a server, ensure the following:

1. **Inbound Rules**:
   - Allow TCP traffic on port 8080 (or your configured port)
   - Example for Ubuntu with UFW:
     ```bash
     sudo ufw allow 8080
     ```

2. **Outbound Rules**:
   - Allow outbound HTTPS traffic (port 443) to reach OpenWeatherMap API
   - OpenWeatherMap API endpoint: `api.openweathermap.org`

## CORS Configuration

The application is configured to serve frontend files from the same origin, so CORS issues should not occur in normal operation.

## Reverse Proxy Configuration (Optional)

For production deployments, you may want to use a reverse proxy like Nginx or Apache.

### Nginx Example Configuration

```nginx
server {
    listen 80;
    server_name your-domain.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

## SSL/TLS Configuration

For secure connections, configure SSL/TLS either in the Spring Boot application or in a reverse proxy.

### Spring Boot SSL Configuration

Add the following to `application.properties`:
```properties
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=your-password
server.ssl.keyStoreType=PKCS12
server.ssl.keyAlias=tomcat
```

## Environment Variables

The application uses the following environment variables:

- `OPENWEATHERMAP_API_KEY`: Your OpenWeatherMap API key
- `SERVER_PORT`: Port to run the application on (default: 8080)

## Troubleshooting Network Issues

### Common Network Problems

1. **Cannot Access Application**:
   - Check if the application is running
   - Verify the port configuration
   - Check firewall settings

2. **Weather Data Not Loading**:
   - Verify internet connectivity
   - Check API key configuration
   - Ensure outbound access to `api.openweathermap.org` is allowed

3. **Frontend Files Not Loading**:
   - Verify the frontend directory structure
   - Check file permissions
   - Ensure the backend can access the frontend directory

### Testing Network Connectivity

1. **Test Backend Server**:
   ```bash
   curl http://localhost:8080/
   ```

2. **Test Weather API**:
   ```bash
   curl "http://localhost:8080/api/weather?city=London"
   ```

3. **Test External API Access**:
   ```bash
   curl "http://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_API_KEY"
   ```