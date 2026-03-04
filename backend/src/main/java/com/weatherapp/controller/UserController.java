package com.weatherapp.controller;

import com.weatherapp.model.User;
import com.weatherapp.model.UserActivity;
import com.weatherapp.service.UserService;
import com.weatherapp.repository.UserActivityRepository;
import com.weatherapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserActivityRepository userActivityRepository;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String name = payload.get("name");
            String email = payload.get("email");
            String password = payload.get("password");
            
            if (name == null || email == null || password == null) {
                response.put("success", false);
                response.put("message", "Name, email, and password are required");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (name.trim().isEmpty() || email.trim().isEmpty() || password.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Name, email, and password cannot be empty");
                return ResponseEntity.badRequest().body(response);
            }
            
            User user = userService.registerUser(name.trim(), email.trim(), password);
            response.put("success", true);
            response.put("message", "User registered successfully");
            response.put("user", Map.of(
                "id", user.getId(), 
                "name", user.getName(), 
                "email", user.getEmail(),
                "role", user.getRole()
            ));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "An error occurred during signup: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/register-admin")
    public ResponseEntity<Map<String, Object>> registerAdmin(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String name = payload.get("name");
            String email = payload.get("email");
            String password = payload.get("password");
            
            if (name == null || email == null || password == null) {
                response.put("success", false);
                response.put("message", "Name, email, and password are required");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (name.trim().isEmpty() || email.trim().isEmpty() || password.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Name, email, and password cannot be empty");
                return ResponseEntity.badRequest().body(response);
            }
            
            User user = userService.registerAdmin(name.trim(), email.trim(), password);
            response.put("success", true);
            response.put("message", "Admin registered successfully");
            response.put("user", Map.of(
                "id", user.getId(), 
                "name", user.getName(), 
                "email", user.getEmail(),
                "role", user.getRole()
            ));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "An error occurred during admin signup: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String email = payload.get("email");
            String password = payload.get("password");
            
            if (email == null || password == null) {
                response.put("success", false);
                response.put("message", "Email and password are required");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (email.trim().isEmpty() || password.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Email and password cannot be empty");
                return ResponseEntity.badRequest().body(response);
            }
            
            boolean authenticated = userService.authenticateUser(email.trim(), password);
            if (authenticated) {
                // Get user details including role
                User user = userService.findByEmail(email.trim()).orElse(null);
                
                response.put("success", true);
                response.put("message", "Login successful");
                response.put("user", Map.of(
                    "id", user.getId(), 
                    "name", user.getName(), 
                    "email", user.getEmail(),
                    "role", user.getRole()
                ));
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Invalid email or password");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "An error occurred during login: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logoutUser(@RequestBody Map<String, Long> payload) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Long userId = payload.get("userId");
            
            if (userId == null) {
                response.put("success", false);
                response.put("message", "User ID is required");
                return ResponseEntity.badRequest().body(response);
            }
            
            userService.logUserLogout(userId);
            
            response.put("success", true);
            response.put("message", "Logout recorded successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "An error occurred during logout: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/activities")
    public ResponseEntity<Map<String, Object>> getUserActivities() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Object[]> activities = userActivityRepository.findRecentActivitiesWithUserDetails();
            response.put("success", true);
            response.put("activities", activities);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Failed to retrieve user activities: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<User> users = userRepository.findAll();
            response.put("success", true);
            response.put("users", users);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Failed to retrieve users: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Check if user exists
            java.util.Optional<User> userOptional = userRepository.findById(id);
            if (userOptional.isEmpty()) {
                response.put("success", false);
                response.put("message", "User not found");
                return ResponseEntity.badRequest().body(response);
            }
            
            User user = userOptional.get();
            
            // Prevent deletion of admin users
            if ("ADMIN".equals(user.getRole())) {
                response.put("success", false);
                response.put("message", "Admin users cannot be deleted");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Delete user activities first (to avoid foreign key constraint issues)
            userActivityRepository.deleteByUserId(id);
            
            // Delete the user
            userRepository.deleteById(id);
            
            response.put("success", true);
            response.put("message", "User deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Failed to delete user: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}