# Database Implementation for User Signup Passwords

## Overview

This document explains how the weather application securely stores user signup passwords in the database using industry-standard practices.

## Database Schema

The application uses a simple user table with the following structure:

```sql
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL
);
```

## Password Security

### Hashing Algorithm
Passwords are securely stored using BCrypt hashing algorithm, which provides:

1. **One-way hashing**: Passwords cannot be reversed from their hash
2. **Salt generation**: Each password gets a unique salt to prevent rainbow table attacks
3. **Adaptive cost**: Configurable work factor to keep up with increasing computational power

### Implementation Details

The password hashing is implemented in the [UserService](backend/src/main/java/com/weatherapp/service/UserService.java):

```java
private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

public User registerUser(String name, String email, String password) {
    // Hash the password before storing
    String hashedPassword = passwordEncoder.encode(password);
    
    // Store the hashed password in the database
    User user = new User();
    user.setPasswordHash(hashedPassword);
    // ... other user properties
    return userRepository.save(user);
}
```

### Password Verification

During login, passwords are verified using BCrypt's comparison method:

```java
public boolean authenticateUser(String email, String password) {
    Optional<User> userOptional = userRepository.findByEmail(email);
    if (userOptional.isPresent()) {
        User user = userOptional.get();
        return passwordEncoder.matches(password, user.getPasswordHash());
    }
    return false;
}
```

## Database Configuration

The application is configured to use H2 in-memory database for development and testing:

```properties
# Database configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Security Features

1. **Never store plain text passwords**: All passwords are hashed before storage
2. **Unique salts**: BCrypt automatically generates unique salts for each password
3. **Configurable strength**: BCrypt work factor can be adjusted for security requirements
4. **Database constraints**: Email uniqueness is enforced at the database level

## Testing

Unit tests verify the password handling functionality in [UserServiceTest](backend/src/test/java/com/weatherapp/UserServiceTest.java):

- Password hashing during registration
- Password verification during authentication
- Proper error handling for duplicate registrations

## Best Practices Implemented

1. Using industry-standard BCrypt for password hashing
2. Separating password hashing logic from database access logic
3. Proper error handling and user feedback
4. Secure database schema design
5. Comprehensive unit testing