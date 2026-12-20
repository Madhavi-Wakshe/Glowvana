package com.glowvana.glowvana.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminPageController {

    // ADMIN LOGIN PAGE
    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login";
    }

    // ADMIN DASHBOARD
    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"ADMIN".equalsIgnoreCase(role.toString())) {
            return "redirect:/admin-login";
        }

        return "admin-dashboard";
    }

    // SUPER ADMIN LOGIN PAGE
    @GetMapping("/super-admin-login")
    public String superAdminLogin() {
        return "super-admin-login";
    }

    // SUPER ADMIN DASHBOARD
    @GetMapping("/super-admin-dashboard")
    public String superAdminDashboard(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"SUPER_ADMIN".equalsIgnoreCase(role.toString())) {
            return "redirect:/super-admin-login";
        }

        return "super-admin-dashboard";
    }
}