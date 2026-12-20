
package com.glowvana.glowvana.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.repository.UserRepository;

@Controller
public class HomeController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        Object userId = session.getAttribute("loggedInUserId");

        if (userId == null) {
            return "redirect:/login";
        }

        User user = userRepository
                .findById(Long.valueOf(userId.toString()))
                .orElse(null);

        if (user == null) {
            session.invalidate();
            return "redirect:/login";
        }

        model.addAttribute("currentUser", user);

        String firstName = user.getFirstName();

        if (firstName == null || firstName.isBlank()) {
            firstName = "there";
        }

        model.addAttribute("firstName", firstName);

        String firstInitial = user.getFirstName() == null
                || user.getFirstName().isBlank()
                ? "G"
                : user.getFirstName().substring(0, 1);

        String lastInitial = user.getLastName() == null
                || user.getLastName().isBlank()
                ? ""
                : user.getLastName().substring(0, 1);

        model.addAttribute(
                "initials",
                (firstInitial + lastInitial).toUpperCase()
        );

        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login?logout";
    }
}