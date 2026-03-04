package com.weatherapp;

import com.weatherapp.model.User;
import com.weatherapp.service.UserService;
import com.weatherapp.repository.UserRepository;
import com.weatherapp.repository.UserActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserActivityRepository userActivityRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Set the password encoder in the service
        userService = new UserService();
        // Use reflection to set the mocked repositories and encoder
        try {
            java.lang.reflect.Field userRepositoryField = UserService.class.getDeclaredField("userRepository");
            userRepositoryField.setAccessible(true);
            userRepositoryField.set(userService, userRepository);
            
            java.lang.reflect.Field userActivityRepositoryField = UserService.class.getDeclaredField("userActivityRepository");
            userActivityRepositoryField.setAccessible(true);
            userActivityRepositoryField.set(userService, userActivityRepository);
            
            java.lang.reflect.Field passwordEncoderField = UserService.class.getDeclaredField("passwordEncoder");
            passwordEncoderField.setAccessible(true);
            passwordEncoderField.set(userService, passwordEncoder);
        } catch (Exception e) {
            fail("Failed to set up test: " + e.getMessage());
        }
    }

    @Test
    void testRegisterUser() {
        // Given
        String name = "Test User";
        String email = "test@example.com";
        String password = "password123";
        String encodedPassword = "encodedPassword123";
        
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(password)).thenReturn(encodedPassword);
        
        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName(name);
        savedUser.setEmail(email);
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // When
        User result = userService.registerUser(name, email, password);

        // Then
        assertNotNull(result);
        assertEquals(name, result.getName());
        assertEquals(email, result.getEmail());
        assertEquals("USER", result.getRole());
        
        verify(userRepository).findByEmail(email);
        verify(passwordEncoder).encode(password);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testRegisterUserAlreadyExists() {
        // Given
        String name = "Test User";
        String email = "test@example.com";
        String password = "password123";
        
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(new User()));

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.registerUser(name, email, password);
        });
        
        assertEquals("User with this email already exists", exception.getMessage());
        verify(userRepository).findByEmail(email);
        verify(userRepository, never()).save(any(User.class));
    }
}