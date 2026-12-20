package com.glowvana.glowvana.controller;

import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.service.UserService;

@RestController
public class LoginController {

    @Autowired
    private UserService userService;

    // CUSTOMER LOGIN
    @PostMapping("/api/login")
    public ResponseEntity<Map<String, Object>> loginUser(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        String email = (String) request.get("email");
        String password = (String) request.get("password");

        Map<String, Object> response = new HashMap<>();

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {

            response.put("message", "Email and password are required.");
            return ResponseEntity.badRequest().body(response);
        }

        User user = userService.loginUser(email.trim(), password);

        if (user == null) {
            response.put("message", "Incorrect email or password.");
            return ResponseEntity.status(401).body(response);
        }

        session.setAttribute("loggedInUserId", user.getId());
        session.setAttribute("loggedInUserRole", user.getRole());

        response.put("message", "Login successful!");
        response.put("success", true);
        response.put("role", user.getRole());

        return ResponseEntity.ok(response);
    }

    // ADMIN LOGIN
    @PostMapping("/api/admin/login")
    public ResponseEntity<Map<String, Object>> loginAdmin(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        String email = (String) request.get("email");
        String password = (String) request.get("password");

        Map<String, Object> response = new HashMap<>();

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {

            response.put("message", "Email and password are required.");
            return ResponseEntity.badRequest().body(response);
        }

        User admin = userService.loginAdmin(email.trim(), password);

        if (admin == null) {
            response.put("message", "Invalid admin credentials.");
            return ResponseEntity.status(401).body(response);
        }

        session.setAttribute("loggedInUserId", admin.getId());
        session.setAttribute("loggedInUserRole", admin.getRole());

        response.put("success", true);
        response.put("message", "Admin login successful!");

        return ResponseEntity.ok(response);
    }
 // SUPER ADMIN LOGIN
    @PostMapping("/api/super-admin/login")
    public ResponseEntity<Map<String, Object>> loginSuperAdmin(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        String email = (String) request.get("email");
        String password = (String) request.get("password");

        Map<String, Object> response = new HashMap<>();

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {

            response.put("message", "Email and password are required.");
            return ResponseEntity.badRequest().body(response);
        }

        User superAdmin = userService.loginSuperAdmin(email.trim(), password);

        if (superAdmin == null) {
            response.put("success", false);
            response.put("message", "Invalid Super Admin credentials.");
            return ResponseEntity.status(401).body(response);
        }

        session.setAttribute("loggedInUserId", superAdmin.getId());
        session.setAttribute("loggedInUserRole", superAdmin.getRole());

        response.put("success", true);
        response.put("message", "Super Admin login successful!");

        return ResponseEntity.ok(response);
    }
}