package com.example.OnlineExamination.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.dto.LoginRequest;
import com.example.OnlineExamination.dto.RegisterRequest;
import com.example.OnlineExamination.entity.User;
import com.example.OnlineExamination.security.CustomUserDetailsService;
import com.example.OnlineExamination.security.JwtService;
import com.example.OnlineExamination.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    // Constructor Injection
    public AuthController(
            UserService userService,
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    // 1. Student Registration
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(
            @RequestBody RegisterRequest request) {

        User user = userService.registerUser(request);
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtService.generateToken(userDetails);

        Map<String, Object> response = Map.of(
                "message", "Registration successful",
                "token", token,
                "userId", user.getUserId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Student / Admin Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(
            @RequestBody LoginRequest request) {

        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtService.generateToken(userDetails);

        Map<String, Object> response = Map.of(
                "message", "Login successful",
                "token", token,
                "userId", user.getUserId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}