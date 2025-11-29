package com.portfoliobuilder.service;

import com.portfoliobuilder.entity.User;
import com.portfoliobuilder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(false);
        
        String token = UUID.randomUUID().toString();
        user.setVerificationToken(token);
        user.setTokenExpiry(LocalDateTime.now().plusHours(24));
        
        return userRepository.save(user);
    }
    
    public boolean verifyUser(String token) {
        User user = userRepository.findByVerificationToken(token).orElse(null);
        
        if (user != null && user.getTokenExpiry().isAfter(LocalDateTime.now())) {
            user.setEnabled(true);
            user.setVerificationToken(null);
            user.setTokenExpiry(null);
            userRepository.save(user);
            return true;
        }
        return false;
    }
}