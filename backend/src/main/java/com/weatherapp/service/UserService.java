package com.weatherapp.service;

import com.weatherapp.model.User;
import com.weatherapp.model.UserActivity;
import com.weatherapp.repository.UserRepository;
import com.weatherapp.repository.UserActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserActivityRepository userActivityRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User registerUser(String name, String email, String password) {
        try {
            // Check if user already exists
            if (userRepository.findByEmail(email).isPresent()) {
                throw new RuntimeException("User with this email already exists");
            }

            // Create new user
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPasswordHash(passwordEncoder.encode(password));
            // Default role is USER (set in User constructor)

            // Save user to database
            User savedUser = userRepository.save(user);
            
            try {
                // Log user registration activity
                UserActivity activity = new UserActivity(savedUser.getId(), "USER_REGISTERED", "User account created");
                userActivityRepository.save(activity);
            } catch (Exception e) {
                // Log the error but don't fail the registration
                System.err.println("Failed to log user registration activity: " + e.getMessage());
                // Continue without failing the registration
            }
            
            return savedUser;
        } catch (Exception e) {
            System.err.println("Error during user registration: " + e.getMessage());
            throw new RuntimeException("Failed to register user: " + e.getMessage());
        }
    }
    
    public User registerAdmin(String name, String email, String password) {
        try {
            // Check if user already exists
            if (userRepository.findByEmail(email).isPresent()) {
                throw new RuntimeException("User with this email already exists");
            }

            // Create new admin user
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPasswordHash(passwordEncoder.encode(password));
            user.setRole("ADMIN");

            // Save user to database
            User savedUser = userRepository.save(user);
            
            try {
                // Log activity
                UserActivity activity = new UserActivity(savedUser.getId(), "ADMIN_REGISTERED", "Admin user created");
                userActivityRepository.save(activity);
            } catch (Exception e) {
                // Log the error but don't fail the registration
                System.err.println("Failed to log admin registration activity: " + e.getMessage());
                // Continue without failing the registration
            }
            
            return savedUser;
        } catch (Exception e) {
            System.err.println("Error during admin registration: " + e.getMessage());
            throw new RuntimeException("Failed to register admin: " + e.getMessage());
        }
    }

    public boolean authenticateUser(String email, String password) {
        try {
            Optional<User> userOptional = userRepository.findByEmail(email);
            if (userOptional.isPresent()) {
                User user = userOptional.get();
                boolean isAuthenticated = passwordEncoder.matches(password, user.getPasswordHash());
                
                try {
                    if (isAuthenticated) {
                        // Log successful login activity
                        UserActivity activity = new UserActivity(user.getId(), "LOGIN_SUCCESS", "User logged in successfully");
                        userActivityRepository.save(activity);
                    } else {
                        // Log failed login attempt
                        UserActivity activity = new UserActivity(user.getId(), "LOGIN_FAILED", "Invalid password attempt");
                        userActivityRepository.save(activity);
                    }
                } catch (Exception e) {
                    // Log the error but don't fail the authentication
                    System.err.println("Failed to log user login activity: " + e.getMessage());
                }
                
                return isAuthenticated;
            } else {
                // Log failed login attempt for non-existent user
                try {
                    UserActivity activity = new UserActivity(-1L, "LOGIN_FAILED", "Attempt to login with non-existent email: " + email);
                    activity.setTimestamp(LocalDateTime.now());
                    userActivityRepository.save(activity);
                } catch (Exception e) {
                    System.err.println("Failed to log failed login attempt: " + e.getMessage());
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error during user authentication: " + e.getMessage());
            return false;
        }
    }
    
    public Optional<User> findByEmail(String email) {
        try {
            return userRepository.findByEmail(email);
        } catch (Exception e) {
            System.err.println("Error finding user by email: " + e.getMessage());
            return Optional.empty();
        }
    }
    
    public String getUserRole(String email) {
        try {
            Optional<User> userOptional = userRepository.findByEmail(email);
            return userOptional.map(User::getRole).orElse(null);
        } catch (Exception e) {
            System.err.println("Error getting user role: " + e.getMessage());
            return null;
        }
    }
    
    // Method to log user logout
    public void logUserLogout(Long userId) {
        try {
            UserActivity activity = new UserActivity(userId, "LOGOUT", "User logged out");
            userActivityRepository.save(activity);
        } catch (Exception e) {
            System.err.println("Failed to log user logout activity: " + e.getMessage());
        }
    }
}