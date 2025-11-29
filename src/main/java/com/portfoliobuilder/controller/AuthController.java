package com.portfoliobuilder.controller;

import com.portfoliobuilder.entity.User;
import com.portfoliobuilder.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user, 
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        
        try {
            userService.registerUser(user);
            model.addAttribute("message", "Registration successful! Please check your email to verify your account.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            return "register";
        }
    }
    
    @GetMapping("/verify")
    public String verifyUser(@RequestParam String token, Model model) {
        boolean verified = userService.verifyUser(token);
        if (verified) {
            model.addAttribute("message", "Email verified successfully! You can now login.");
        } else {
            model.addAttribute("error", "Invalid or expired verification token.");
        }
        return "login";
    }
    
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
}