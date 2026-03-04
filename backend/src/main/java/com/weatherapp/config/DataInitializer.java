package com.weatherapp.config;

import com.weatherapp.model.User;
import com.weatherapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if admin user exists, if not create one
        if (userRepository.findByEmail("admin@weatherapp.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@weatherapp.com");
            admin.setRole("ADMIN");
            
            BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            
            userRepository.save(admin);
            System.out.println("Admin user created with email: admin@weatherapp.com and password: admin123");
        }
    }
}