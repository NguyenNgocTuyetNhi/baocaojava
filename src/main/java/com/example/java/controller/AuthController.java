package com.example.java.controller;

import com.example.java.dto.LoginRequest;
import com.example.java.dto.RegisterRequest;
import com.example.java.entity.User;
import com.example.java.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                if (user.getPassword() != null && user.getPassword().equals(loginRequest.getPassword())) {
                    response.put("status", "success");
                    response.put("message", "Login successful");
                    response.put("user", Map.of(
                        "userId", user.getUserId(),
                        "email", user.getEmail(),
                        "firstName", user.getFirstName() != null ? user.getFirstName() : "",
                        "lastName", user.getLastName() != null ? user.getLastName() : "",
                        "mobileNumber", user.getMobileNumber() != null ? user.getMobileNumber() : ""
                    ));
                    return ResponseEntity.ok(response);
                } else {
                    response.put("status", "error");
                    response.put("message", "Invalid password");
                    return ResponseEntity.status(401).body(response);
                }
            } else {
                response.put("status", "error");
                response.put("message", "User not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Login failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest registerRequest) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Check if user already exists
            if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
                response.put("status", "error");
                response.put("message", "User already exists with this email");
                return ResponseEntity.status(400).body(response);
            }
            
            // Create new user
            User newUser = new User();
            newUser.setEmail(registerRequest.getEmail());
            newUser.setPassword(registerRequest.getPassword());
            newUser.setFirstName(registerRequest.getFirstName());
            newUser.setLastName(registerRequest.getLastName());
            newUser.setMobileNumber(registerRequest.getMobileNumber());
            
            // Generate user ID (simple increment for demo)
            Long maxId = userRepository.findAll().stream()
                .mapToLong(User::getUserId)
                .max()
                .orElse(0L);
            newUser.setUserId(maxId + 1);
            
            User savedUser = userRepository.save(newUser);
            
            response.put("status", "success");
            response.put("message", "Registration successful");
            response.put("user", Map.of(
                "userId", savedUser.getUserId(),
                "email", savedUser.getEmail(),
                "firstName", savedUser.getFirstName() != null ? savedUser.getFirstName() : "",
                "lastName", savedUser.getLastName() != null ? savedUser.getLastName() : "",
                "mobileNumber", savedUser.getMobileNumber() != null ? savedUser.getMobileNumber() : ""
            ));
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Registration failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Map<String, Object>> checkEmail(@PathVariable String email) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean exists = userRepository.findByEmail(email).isPresent();
            response.put("status", "success");
            response.put("exists", exists);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Check failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @PostMapping("/test-create-user")
    public ResponseEntity<Map<String, Object>> testCreateUser() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Create a simple user for testing
            User testUser = new User();
            testUser.setEmail("test@test.com");
            testUser.setPassword("123456");
            testUser.setFirstName("Test");
            testUser.setLastName("User");
            testUser.setUserId(1L);
            
            User savedUser = userRepository.save(testUser);
            
            response.put("status", "success");
            response.put("message", "User created successfully");
            response.put("userId", savedUser.getUserId());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Test failed: " + e.getMessage());
            response.put("error", e.getClass().getSimpleName());
            return ResponseEntity.status(500).body(response);
        }
    }
}
