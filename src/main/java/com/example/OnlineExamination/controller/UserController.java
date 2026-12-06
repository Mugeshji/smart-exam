
package com.example.OnlineExamination.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.entity.User;
import com.example.OnlineExamination.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    // Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. Get All Users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        List<User> users = userService.getAllUsers();

        return ResponseEntity.ok(users);
    }

    // 2. Get User By ID
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(
            @PathVariable Integer userId) {

        User user = userService.getUserById(userId);

        return ResponseEntity.ok(user);
    }

    // 3. Get User By Email
    @GetMapping("/email")
    public ResponseEntity<User> getUserByEmail(
            @RequestParam String email) {

        User user = userService.getUserByEmail(email);

        return ResponseEntity.ok(user);
    }

    // 4. Get Users By Role
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(
            @PathVariable String role) {

        List<User> users = userService.getUsersByRole(role);

        return ResponseEntity.ok(users);
    }

    // 5. Search Users By Name
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsersByName(
            @RequestParam String name) {

        List<User> users = userService.searchUsersByName(name);

        return ResponseEntity.ok(users);
    }

    // 6. Check Whether Email Exists
    @GetMapping("/email/exists")
    public ResponseEntity<Boolean> emailExists(
            @RequestParam String email) {

        boolean exists = userService.emailExists(email);

        return ResponseEntity.ok(exists);
    }

    // 7. Check Whether User Exists
    @GetMapping("/{userId}/exists")
    public ResponseEntity<Boolean> userExists(
            @PathVariable Integer userId) {

        boolean exists = userService.userExists(userId);

        return ResponseEntity.ok(exists);
    }

    // 8. Delete User
    @DeleteMapping("/{userId}")
    public ResponseEntity<Map<String, String>> deleteUser(
            @PathVariable Integer userId) {

        userService.deleteUser(userId);

        return ResponseEntity.ok(
                Map.of("message", "User deleted successfully")
        );
    }
}
