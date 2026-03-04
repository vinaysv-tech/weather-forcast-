import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class SimpleServer {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        // Serve static files from frontend directory
        server.createContext("/", new StaticFileHandler());
        
        // Weather API endpoint
        server.createContext("/api/weather", new WeatherHandler());
        
        // Authentication API endpoints
        server.createContext("/api/auth/login", new AuthHandler("login"));
        server.createContext("/api/auth/register", new AuthHandler("register"));
        server.createContext("/api/auth/logout", new AuthHandler("logout"));
        
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();
        
        System.out.println("Server started on port " + port);
        System.out.println("Access the app at http://localhost:" + port);
    }
    
    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            
            // Default to index.html for root path
            if (path.equals("/") || path.isEmpty()) {
                path = "/index.html";
            }
            
            // Remove leading slash
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            
            // Security check to prevent directory traversal
            if (path.contains("..")) {
                sendResponse(exchange, 403, "Forbidden");
                return;
            }
            
            // Map common file extensions to content types
            String contentType = getContentType(path);
            
            try {
                // Try to read file from frontend directory
                java.nio.file.Path filePath = java.nio.file.Paths.get("../frontend", path);
                byte[] fileContent = java.nio.file.Files.readAllBytes(filePath);
                
                exchange.getResponseHeaders().set("Content-Type", contentType);
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.sendResponseHeaders(200, fileContent.length);
                OutputStream os = exchange.getResponseBody();
                os.write(fileContent);
                os.close();
            } catch (Exception e) {
                // File not found, serve a simple 404 page
                sendResponse(exchange, 404, "<html><body><h1>404 Not Found</h1><p>The requested file could not be found.</p></body></html>", "text/html");
            }
        }
    }
    
    static class WeatherHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                // Handle CORS preflight request
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, OPTIONS");
                exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "*");
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                return;
            }
            
            // Parse query parameters
            Map<String, String> params = parseQueryParams(exchange.getRequestURI().getQuery());
            String city = params.get("city");
            
            if (city == null || city.isEmpty()) {
                sendResponse(exchange, 400, "{\"error\": \"City parameter is required\"}");
                return;
            }
            
            // Return mock weather data
            String jsonResponse = generateMockWeatherData(city);
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            sendResponse(exchange, 200, jsonResponse);
        }
    }
    
    private static Map<String, String> parseQueryParams(String query) {
        Map<String, String> params = new HashMap<>();
        if (query != null) {
            String[] pairs = query.split("&");
            for (String pair : pairs) {
                String[] keyValue = pair.split("=");
                if (keyValue.length > 1) {
                    params.put(
                        URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8),
                        URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8)
                    );
                } else {
                    params.put(URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8), "");
                }
            }
        }
        return params;
    }
    
    static class AuthHandler implements HttpHandler {
        private String authType;
        
        public AuthHandler(String authType) {
            this.authType = authType;
        }
        
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                // Handle CORS preflight request
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");
                exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "*");
                exchange.sendResponseHeaders(200, -1);
                return;
            }
            
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}", "application/json");
                return;
            }
            
            // Read request body
            java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.InputStreamReader(exchange.getRequestBody()));
            StringBuilder requestBody = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                requestBody.append(line);
            }
            String body = requestBody.toString();
            
            // Process authentication based on type
            String jsonResponse;
            if ("login".equals(authType)) {
                jsonResponse = processLogin(body);
            } else if ("register".equals(authType)) {
                jsonResponse = processRegister(body);
            } else if ("logout".equals(authType)) {
                jsonResponse = processLogout(body);
            } else {
                jsonResponse = "{\"success\": false, \"message\": \"Unknown auth type\"}";
            }
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            sendResponse(exchange, 200, jsonResponse);
        }
        
        private String processLogin(String body) {
            // For simplicity, accept any credentials and return success
            // In a real app, you'd validate against a user database
            return "{\"success\": true, \"message\": \"Login successful\", \"token\": \"mock_token\"}";
        }
        
        private String processRegister(String body) {
            // For simplicity, accept any registration and return success
            // In a real app, you'd check for duplicate emails and store user data
            return "{\"success\": true, \"message\": \"Registration successful\"}";
        }
        
        private String processLogout(String body) {
            // For simplicity, always return success
            return "{\"success\": true, \"message\": \"Logout successful\"}";
        }
    }
    
    private static String generateMockWeatherData(String city) {
        // Generate realistic mock weather data
        double temp = Math.round((Math.random() * 30 + 5) * 10) / 10.0; // 5-35°C
        double feelsLike = Math.round((temp + (Math.random() * 4 - 2)) * 10) / 10.0;
        int humidity = (int)(Math.random() * 50) + 30; // 30-80%
        int pressure = (int)(Math.random() * 50) + 1000; // 1000-1050 hPa
        double windSpeed = Math.round((Math.random() * 10) * 10) / 10.0; // 0-10 m/s
        int visibility = (int)(Math.random() * 15) + 5; // 5-20 km
        
        String[] weatherConditions = {"Clear", "Clouds", "Rain", "Thunderstorm", "Snow"};
        String condition = weatherConditions[(int)(Math.random() * weatherConditions.length)];
        String description = getDescriptionForCondition(condition);
        
        return String.format(
            "{" +
            "\"name\":\"%s\"," +
            "\"sys\":{\"country\":\"US\"}," +
            "\"main\":{" +
            "\"temp\":%.1f," +
            "\"feels_like\":%.1f," +
            "\"humidity\":%d," +
            "\"pressure\":%d" +
            "}," +
            "\"weather\":[{\"main\":\"%s\",\"description\":\"%s\"}]," +
            "\"wind\":{\"speed\":%.1f}," +
            "\"visibility\":%d" +
            "}",
            capitalize(city), temp, feelsLike, humidity, pressure, condition, description, windSpeed, visibility * 1000
        );
    }
    
    private static String getDescriptionForCondition(String condition) {
        switch (condition) {
            case "Clear": return "clear sky";
            case "Clouds": return "few clouds";
            case "Rain": return "light rain";
            case "Thunderstorm": return "thunderstorm";
            case "Snow": return "light snow";
            default: return "broken clouds";
        }
    }
    
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    private static String getContentType(String path) {
        if (path.endsWith(".html")) return "text/html";
        if (path.endsWith(".css")) return "text/css";
        if (path.endsWith(".js")) return "application/javascript";
        if (path.endsWith(".json")) return "application/json";
        if (path.endsWith(".png")) return "image/png";
        if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
        if (path.endsWith(".gif")) return "image/gif";
        if (path.endsWith(".svg")) return "image/svg+xml";
        return "text/plain";
    }
    
    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        // Set default content type to application/json
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
    
    private static void sendResponse(HttpExchange exchange, int statusCode, String response, String contentType) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}