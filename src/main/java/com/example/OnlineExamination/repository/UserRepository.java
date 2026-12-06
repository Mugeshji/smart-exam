
package com.example.OnlineExamination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    // Find a user using email
    Optional<User> findByEmail(String email);

    // Check whether an email already exists
    boolean existsByEmail(String email);

    // Find users based on their role
    List<User> findByRole(String role);

    // Find users using their name
    List<User> findByNameContaining(String name);

    // Find users based on role and email
    Optional<User> findByEmailAndRole(String email, String role);
}
