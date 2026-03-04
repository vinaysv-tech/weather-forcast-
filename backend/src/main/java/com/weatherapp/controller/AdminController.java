package com.weatherapp.controller;

import com.weatherapp.model.User;
import com.weatherapp.repository.UserActivityRepository;
import com.weatherapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private UserActivityRepository userActivityRepository;
    
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardData() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Get total users count
            long totalUsers = userRepository.count();
            
            // Get recent activities
            List<Object[]> recentActivities = userActivityRepository.findRecentActivitiesWithUserDetails();
            
            // Get all users
            List<User> allUsers = userRepository.findAll();
            
            response.put("success", true);
            response.put("totalUsers", totalUsers);
            response.put("recentActivities", recentActivities);
            response.put("users", allUsers);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace(); // Log the actual error for debugging
            response.put("success", false);
            response.put("message", "Failed to retrieve dashboard data: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // New endpoint to delete all data
    @DeleteMapping("/delete-all")
    public ResponseEntity<Map<String, Object>> deleteAllData() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Delete all user activities first (due to foreign key constraint)
            userActivityRepository.deleteAll();
            
            // Delete all users
            userRepository.deleteAll();
            
            response.put("success", true);
            response.put("message", "All data has been deleted successfully");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Failed to delete all data: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}