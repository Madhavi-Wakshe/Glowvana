
package com.glowvana.glowvana.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/admin")
    public String adminPage(HttpSession session) {

        Object role = session.getAttribute("loggedInUserRole");

        if (role == null || !"ADMIN".equals(role.toString())) {
            return "redirect:/login";
        }

        return "admin";
    }
}
