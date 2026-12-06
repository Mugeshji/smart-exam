
package com.example.OnlineExamination.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OnlineExamination.dto.RegisterRequest;
import com.example.OnlineExamination.entity.User;
import com.example.OnlineExamination.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    // BCrypt Password Encoder
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // Constructor Injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. Register Student
    public User registerUser(RegisterRequest request) {

        validateRegisterRequest(request);

        if (userRepository.existsByEmail(request.getEmail().trim())) {
            throw new RuntimeException("Email is already registered");
        }

        User user = new User();

        user.setName(request.getName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());

        // Hash password before storing it
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        // Public registration always creates a STUDENT
        user.setRole("STUDENT");

        user.setPhone(request.getPhone());

        return userRepository.save(user);
    }

    // 2. Login - Verify Email And Password
    public User loginUser(String email, String password) {

        if (email == null || email.isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (password == null || password.isBlank()) {
            throw new RuntimeException("Password is required");
        }

        User user = userRepository
                .findByEmail(email.trim().toLowerCase())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        // Compare entered password with stored BCrypt hash
        boolean passwordMatches =
                passwordEncoder.matches(password, user.getPassword());

        if (!passwordMatches) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    // 3. Get All Users
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    // 4. Get User By ID
    public User getUserById(Integer userId) {

        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 5. Get User By Email
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 6. Get Users By Role
    public List<User> getUsersByRole(String role) {

        return userRepository.findByRole(role.toUpperCase());
    }

    // 7. Search Users By Name
    public List<User> searchUsersByName(String name) {

        return userRepository.findByNameContaining(name);
    }

    // 8. Check Whether Email Exists
    public boolean emailExists(String email) {

        return userRepository.existsByEmail(email);
    }

    // 9. Check Whether User Exists
    public boolean userExists(Integer userId) {

        return userRepository.existsById(userId);
    }

    // 10. Delete User
    @Transactional
    public void deleteUser(Integer userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }

    // 11. Validate Registration Details
    private void validateRegisterRequest(RegisterRequest request) {

        if (request == null) {
            throw new RuntimeException("Registration details cannot be empty");
        }

        if (request.getName() == null || request.getName().isBlank()) {
            throw new RuntimeException("Name is required");
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (!request.getEmail().trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new RuntimeException("Enter a valid email address");
        }

        if (request.getPassword() == null
                || request.getPassword().length() < 8) {
            throw new RuntimeException(
                    "Password must contain at least 8 characters");
        }

        if (request.getPhone() != null
                && !request.getPhone().isBlank()
                && !request.getPhone().matches("\\d{10,15}")) {
            throw new RuntimeException("Enter a valid phone number");
        }
    }
}
     