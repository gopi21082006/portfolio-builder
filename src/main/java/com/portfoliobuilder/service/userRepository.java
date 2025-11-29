package com.portfoliobuilder.service;

import com.portfoliobuilder.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface userRepository extends JpaRepository<User, Long> {
    
    // Find user by email
    Optional<User> findByEmail(String email);
    
    // Find user by verification token
    Optional<User> findByVerificationToken(String verificationToken);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Find enabled users
    List<User> findByEnabledTrue();
    
    // Find disabled users
    List<User> findByEnabledFalse();
    
    // Find users by name containing (case insensitive)
    List<User> findByNameContainingIgnoreCase(String name);
    
    // Find users created after date
    List<User> findByCreatedAtAfter(LocalDateTime date);
    
    // Count users by enabled status
    long countByEnabled(boolean enabled);
    
    // Custom query: Find users with expired verification tokens
    @Query("SELECT u FROM User u WHERE u.enabled = false AND u.tokenExpiry < :currentTime")
    List<User> findUsersWithExpiredTokens(@Param("currentTime") LocalDateTime currentTime);
    
    // Custom query: Delete users with expired tokens
    @Transactional
    @Modifying
    @Query("DELETE FROM User u WHERE u.enabled = false AND u.tokenExpiry < :currentTime")
    void deleteUsersWithExpiredTokens(@Param("currentTime") LocalDateTime currentTime);
    
    // Custom query: Update user enabled status
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.enabled = :enabled WHERE u.id = :userId")
    void updateUserEnabledStatus(@Param("userId") Long userId, @Param("enabled") boolean enabled);
    
    // Custom query: Update user password
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.password = :password WHERE u.id = :userId")
    void updatePassword(@Param("userId") Long userId, @Param("password") String password);
    
    // Custom query: Update last login date
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.lastLoginDate = :loginDate WHERE u.id = :userId")
    void updateLastLoginDate(@Param("userId") Long userId, @Param("loginDate") LocalDateTime loginDate);
    
    // Custom query: Find users by name or email search
    @Query("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(u.email) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<User> findByNameOrEmailContainingIgnoreCase(@Param("query") String query);
    
    // Custom query: Find inactive users
    @Query("SELECT u FROM User u WHERE u.lastLoginDate < :date OR u.lastLoginDate IS NULL")
    List<User> findInactiveUsersSince(@Param("date") LocalDateTime date);
}