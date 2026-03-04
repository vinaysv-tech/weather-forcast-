package com.weatherapp.repository;

import com.weatherapp.model.UserActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserActivityRepository extends JpaRepository<UserActivity, Long> {
    List<UserActivity> findByUserIdOrderByTimestampDesc(Long userId);
    
    @Query(value = "SELECT u.name, u.email, ua.activity_type, ua.activity_details, ua.timestamp " +
           "FROM user_activities ua " +
           "JOIN users u ON ua.user_id = u.id " +
           "ORDER BY ua.timestamp DESC " +
           "LIMIT 50", nativeQuery = true)
    List<Object[]> findRecentActivitiesWithUserDetails();
    
    void deleteByUserId(Long userId);
}