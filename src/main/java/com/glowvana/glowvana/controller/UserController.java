
package com.glowvana.glowvana.controller;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ADMIN SECURITY CHECK
    private void checkAdmin(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"ADMIN".equals(role.toString())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admin can view customer details"
            );
        }
    }

    // GET ALL USERS - ADMIN ONLY
    @GetMapping
    public List<User> getAllUsers(HttpSession session) {

        checkAdmin(session);

        return userRepository.findAll();
    }
}
