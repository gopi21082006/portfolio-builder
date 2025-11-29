package com.portfoliobuilder.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    public void sendVerificationEmail(String to, String token) {
        // For now, just print to console
        // In production, integrate with real email service
        System.out.println("Verification email sent to: " + to);
        System.out.println("Verification token: " + token);
        System.out.println("Verify at: http://localhost:8080/verify?token=" + token);
    }
}