package com.weatherapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for API endpoints
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/", "/index.html", "/css/**", "/js/**", "/images/**", "/img/**", "/favicon.ico").permitAll()  // Allow access to static resources
                .requestMatchers("/api/auth/**").permitAll()  // Allow authentication endpoints
                .requestMatchers("/api/weather").permitAll()  // Allow weather endpoint
                .requestMatchers("/api/admin/dashboard").permitAll()  // Allow dashboard endpoint
                .requestMatchers("/api/admin/delete-all").hasRole("ADMIN")  // Only admins can delete all data
                .requestMatchers("/api/auth/users/**").hasRole("ADMIN")  // Only admins can delete users
                .anyRequest().authenticated()  // All other requests need authentication
            )
            .formLogin(form -> form
                .disable()  // Disable form login since we're using API
            )
            .httpBasic(basic -> basic
                .disable()  // Disable basic auth since we're using custom auth
            );

        return http.build();
    }
}