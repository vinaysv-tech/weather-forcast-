package com.weatherapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;

@RestController
public class WeatherController {

    @Value("${openweathermap.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/api/weather")
    public ResponseEntity<String> getWeather(@RequestParam String city) {
        // Check if API key is configured
        if (apiKey == null || apiKey.equals("YOUR_API_KEY_HERE")) {
            // Return mock weather data when API key is not configured
            return ResponseEntity.ok(generateMockWeatherData(city));
        }
        
        try {
            String url = "http://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";
            String response = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\": \"Failed to fetch weather data: " + e.getMessage() + "\"}");
        }
    }
    
    private String generateMockWeatherData(String city) {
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
    
    private String getDescriptionForCondition(String condition) {
        switch (condition) {
            case "Clear": return "clear sky";
            case "Clouds": return "few clouds";
            case "Rain": return "light rain";
            case "Thunderstorm": return "thunderstorm";
            case "Snow": return "light snow";
            default: return "broken clouds";
        }
    }
    
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}