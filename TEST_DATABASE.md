# Testing Database Functionality

## Overview

This guide explains how to test the database functionality for storing signup passwords in the weather application.

## Prerequisites

1. Java 17 or higher
2. Maven (if available)
3. IDE with Java support

## Manual Testing Steps

### 1. Start the Application

If you have Maven installed:
```bash
cd backend
mvn spring-boot:run
```

If Maven is not available, you can run the application from your IDE by running the [WeatherApplication](backend/src/main/java/com/weatherapp/WeatherApplication.java) class.

### 2. Test User Registration

Use a tool like Postman or curl to send a POST request to register a new user:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123"
  }'
```

Expected response:
```json
{
  "success": true,
  "message": "User registered successfully",
  "user": {
    "id": 1,
    "name": "Test User",
    "email": "test@example.com"
  }
}
```

### 3. Test User Login

Use a tool like Postman or curl to send a POST request to login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

Expected response:
```json
{
  "success": true,
  "message": "Login successful"
}
```

### 4. Verify Password Security

To verify that passwords are properly hashed:

1. Register a new user
2. Check the database (H2 console is available at http://localhost:8080/h2-console)
3. Observe that the password_hash field contains a BCrypt hash (starts with $2a$ or $2b$) rather than the plain text password

### 5. Test Duplicate Registration

Try to register the same user again:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123"
  }'
```

Expected response:
```json
{
  "success": false,
  "message": "User with this email already exists"
}
```

### 6. Test Invalid Login

Try to login with incorrect credentials:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "wrongpassword"
  }'
```

Expected response:
```json
{
  "success": false,
  "message": "Invalid email or password"
}
```

## Automated Testing

Run the unit tests to verify database functionality:

If you have Maven installed:
```bash
cd backend
mvn test
```

The tests are located in [UserServiceTest](backend/src/test/java/com/weatherapp/UserServiceTest.java) and verify:
- User registration with password hashing
- User authentication with proper password verification
- Error handling for duplicate registrations

## Database Console Access

When running the application, you can access the H2 database console at:
- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- User Name: sa
- Password: (leave empty)

This allows you to directly inspect the users table and verify that passwords are properly hashed.