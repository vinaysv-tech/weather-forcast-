package com.weatherapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_activities")
public class UserActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Column(name = "activity_type", nullable = false)
    private String activityType;
    
    @Column(name = "activity_details")
    private String activityDetails;
    
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    
    public UserActivity() {
        this.timestamp = LocalDateTime.now();
    }
    
    public UserActivity(Long userId, String activityType, String activityDetails) {
        this.userId = userId;
        this.activityType = activityType;
        this.activityDetails = activityDetails;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters and setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getActivityType() {
        return activityType;
    }
    
    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }
    
    public String getActivityDetails() {
        return activityDetails;
    }
    
    public void setActivityDetails(String activityDetails) {
        this.activityDetails = activityDetails;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}