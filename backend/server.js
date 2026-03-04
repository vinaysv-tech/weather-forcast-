const http = require('http');
const fs = require('fs');
const path = require('path');
const url = require('url');

const PORT = 8080;

// MIME types for different file extensions
const MIME_TYPES = {
  '.html': 'text/html',
  '.css': 'text/css',
  '.js': 'application/javascript',
  '.json': 'application/json',
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.gif': 'image/gif',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon'
};

// Function to generate mock weather data
function generateMockWeatherData(city) {
  // Generate realistic mock weather data
  const temp = Math.round((Math.random() * 30 + 5) * 10) / 10.0; // 5-35°C
  const feelsLike = Math.round((temp + (Math.random() * 4 - 2)) * 10) / 10.0;
  const humidity = Math.floor(Math.random() * 50) + 30; // 30-80%
  const pressure = Math.floor(Math.random() * 50) + 1000; // 1000-1050 hPa
  const windSpeed = Math.round((Math.random() * 10) * 10) / 10.0; // 0-10 m/s
  const visibility = Math.floor(Math.random() * 15) + 5; // 5-20 km
  
  const weatherConditions = ["Clear", "Clouds", "Rain", "Thunderstorm", "Snow"];
  const condition = weatherConditions[Math.floor(Math.random() * weatherConditions.length)];
  const description = getDescriptionForCondition(condition);
  
  return {
    name: capitalize(city),
    sys: { country: "US" },
    main: {
      temp: temp,
      feels_like: feelsLike,
      humidity: humidity,
      pressure: pressure
    },
    weather: [{ main: condition, description: description }],
    wind: { speed: windSpeed },
    visibility: visibility * 1000
  };
}

function getDescriptionForCondition(condition) {
  switch (condition) {
    case "Clear": return "clear sky";
    case "Clouds": return "few clouds";
    case "Rain": return "light rain";
    case "Thunderstorm": return "thunderstorm";
    case "Snow": return "light snow";
    default: return "broken clouds";
  }
}

function capitalize(str) {
  if (str == null || str === "") return str;
  return str.charAt(0).toUpperCase() + str.slice(1).toLowerCase();
}

// Create the HTTP server
const server = http.createServer((req, res) => {
  const parsedUrl = url.parse(req.url, true);
  const pathname = parsedUrl.pathname;
  const method = req.method;
  
  // Handle CORS preflight requests
  if (method === 'OPTIONS') {
    res.writeHead(200, {
      'Access-Control-Allow-Origin': '*',
      'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS',
      'Access-Control-Allow-Headers': '*',
      'Content-Length': 0
    });
    res.end();
    return;
  }
  
  // Handle API requests
  if (pathname.startsWith('/api/')) {
    // Set CORS headers for API responses
    res.setHeader('Access-Control-Allow-Origin', '*');
    res.setHeader('Content-Type', 'application/json');
    
    if (pathname === '/api/weather' && method === 'GET') {
      const city = parsedUrl.query.city;
      if (!city) {
        res.writeHead(400, { 'Content-Type': 'application/json' });
        res.end(JSON.stringify({ error: 'City parameter is required' }));
        return;
      }
      
      // Generate and return mock weather data
      const weatherData = generateMockWeatherData(city);
      res.writeHead(200, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify(weatherData));
      return;
    } else if (pathname === '/api/auth/login' && method === 'POST') {
      // Mock login endpoint
      let body = '';
      req.on('data', chunk => {
        body += chunk.toString();
      });
      req.on('end', () => {
        try {
          const credentials = JSON.parse(body);
          // Simple mock authentication with admin support
          if (credentials.email && credentials.password) {
            // Check if it's an admin login
            const isAdmin = (credentials.email === 'admin@weatherapp.com' && credentials.password === 'admin123') || 
                           (credentials.email === 'admin@example.com' && (credentials.password === 'admin123' || credentials.password === 'admin@123'));
            
            res.writeHead(200, { 'Content-Type': 'application/json' });
            res.end(JSON.stringify({
              success: true,
              user: {
                id: isAdmin ? 1 : 2,
                name: isAdmin ? "Admin User" : "User",
                email: credentials.email,
                role: isAdmin ? "ADMIN" : "USER"
              }
            }));
          } else {
            res.writeHead(401, { 'Content-Type': 'application/json' });
            res.end(JSON.stringify({
              success: false,
              message: "Invalid credentials"
            }));
          }
        } catch (e) {
          res.writeHead(400, { 'Content-Type': 'application/json' });
          res.end(JSON.stringify({
            success: false,
            message: "Invalid request body"
          }));
        }
      });
      return;
    } else if (pathname === '/api/auth/logout' && method === 'POST') {
      // Mock logout endpoint
      res.writeHead(200, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ success: true }));
      return;
    } else if (pathname.startsWith('/api/auth/users/') && method === 'DELETE') {
      // Delete specific user endpoint
      const userId = pathname.split('/').pop();
      console.log(`Deleting user with ID: ${userId}`);
      res.writeHead(200, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ 
        success: true, 
        message: `User ${userId} deleted successfully`,
        deletedUserId: userId
      }));
      return;
    } else if (pathname === '/api/admin/delete-all' && method === 'DELETE') {
      // Delete all data endpoint
      console.log('Deleting all data...');
      res.writeHead(200, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ 
        success: true, 
        message: 'All data deleted successfully'
      }));
      return;
    } else if (pathname === '/api/admin/dashboard' && method === 'GET') {
      // Admin dashboard data endpoint
      const mockData = {
        success: true,
        recentActivities: [
          ['Admin User', 'admin@example.com', 'LOGIN_SUCCESS', 'User logged in successfully', new Date().toISOString()],
          ['John Doe', 'john@example.com', 'LOGIN_SUCCESS', 'User logged in successfully', new Date(Date.now() - 3600000).toISOString()],
          ['Jane Smith', 'jane@example.com', 'LOGIN_FAILED', 'Invalid password attempt', new Date(Date.now() - 7200000).toISOString()],
          ['New User', 'newuser@example.com', 'USER_REGISTERED', 'User account created', new Date(Date.now() - 86400000).toISOString()],
          ['Admin User', 'admin@example.com', 'LOGOUT', 'User logged out', new Date(Date.now() - 172800000).toISOString()]
        ],
        users: [
          {id: 1, name: 'Admin User', email: 'admin@example.com', role: 'ADMIN'},
          {id: 2, name: 'John Doe', email: 'john@example.com', role: 'USER'},
          {id: 3, name: 'Jane Smith', email: 'jane@example.com', role: 'USER'},
          {id: 4, name: 'New User', email: 'newuser@example.com', role: 'USER'}
        ]
      };
      res.writeHead(200, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify(mockData));
      return;
    } else {
      res.writeHead(404, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ error: 'API endpoint not found' }));
      return;
    }
  }
  
  // Serve static files from frontend directory
  let filePath = path.join(__dirname, '../frontend', pathname);
  
  // Default to index.html for root path
  if (filePath === path.join(__dirname, '../frontend/')) {
    filePath = path.join(__dirname, '../frontend/index.html');
  }
  
  // Security check to prevent directory traversal
  if (filePath.includes('..')) {
    res.writeHead(403, { 'Content-Type': 'text/html' });
    res.end('<html><body><h1>403 Forbidden</h1></body></html>');
    return;
  }
  
  // Get file extension and MIME type
  const extname = path.extname(filePath).toLowerCase();
  const contentType = MIME_TYPES[extname] || 'application/octet-stream';
  
  // Read and serve the file
  fs.readFile(filePath, (err, content) => {
    if (err) {
      if (err.code === 'ENOENT') {
        // File not found, serve 404 page
        res.writeHead(404, { 'Content-Type': 'text/html' });
        res.end('<html><body><h1>404 Not Found</h1><p>The requested file could not be found.</p></body></html>');
      } else {
        // Server error
        res.writeHead(500, { 'Content-Type': 'text/html' });
        res.end('<html><body><h1>500 Internal Server Error</h1></body></html>');
      }
    } else {
      // Success
      res.writeHead(200, { 'Content-Type': contentType });
      res.end(content, 'utf-8');
    }
  });
});

server.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}/`);
  console.log(`Frontend available at http://localhost:${PORT}/`);
  console.log(`API endpoints available at http://localhost:${PORT}/api/`);
});