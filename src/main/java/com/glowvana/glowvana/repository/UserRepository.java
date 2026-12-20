package com.glowvana.glowvana.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glowvana.glowvana.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    // Fetch all Admin accounts
    List<User> findByRoleIgnoreCase(String role);

    // Count Admin accounts
    long countByRoleIgnoreCase(String role);

    // Count Active Admin accounts
    long countByRoleIgnoreCaseAndActiveTrue(String role);

    // Count Inactive Admin accounts
    long countByRoleIgnoreCaseAndActiveFalse(String role);
}