package com.glowvana.glowvana.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.service.UserService;

@RestController
@RequestMapping("/api/super-admin")
public class SuperAdminController {

    @Autowired
    private UserService userService;

    // Verify Super Admin session
    private boolean isSuperAdmin(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        return role != null &&
                "SUPER_ADMIN".equalsIgnoreCase(role.toString());
    }

    // Dashboard statistics
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard(HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        Map<String, Object> data = new HashMap<>();

        data.put("totalAdmins", userService.getTotalAdmins());
        data.put("activeAdmins", userService.getActiveAdmins());
        data.put("inactiveAdmins", userService.getInactiveAdmins());

        return ResponseEntity.ok(data);
    }

    // View all Admins
    @GetMapping("/admins")
    public ResponseEntity<?> getAdmins(HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        List<User> admins = userService.getAllAdmins();

        return ResponseEntity.ok(admins);
    }

    // Add Admin
    @PostMapping("/admins")
    public ResponseEntity<?> addAdmin(
            @RequestBody User admin,
            HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        try {
            User savedAdmin = userService.addAdmin(admin);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "success", true,
                            "message", "Admin created successfully!",
                            "id", savedAdmin.getId()
                    ));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // Edit Admin
    @PutMapping("/admins/{id}")
    public ResponseEntity<?> updateAdmin(
            @PathVariable Long id,
            @RequestBody User updatedAdmin,
            HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        try {
            User admin = userService.updateAdmin(id, updatedAdmin);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", "Admin updated successfully!",
                            "id", admin.getId()
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // Activate / Deactivate Admin
    @PatchMapping("/admins/{id}/status")
    public ResponseEntity<?> changeStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> request,
            HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        try {
            Boolean active = request.get("active");

            if (active == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Active status is required."));
            }

            userService.changeAdminStatus(id, active);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", active
                                    ? "Admin activated successfully!"
                                    : "Admin deactivated successfully!"
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // Delete Admin
    @DeleteMapping("/admins/{id}")
    public ResponseEntity<?> deleteAdmin(
            @PathVariable Long id,
            HttpSession session) {

        if (!isSuperAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied."));
        }

        try {
            userService.deleteAdmin(id);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", "Admin deleted successfully!"
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }
}