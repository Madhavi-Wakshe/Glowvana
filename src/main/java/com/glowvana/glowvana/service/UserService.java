package com.glowvana.glowvana.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // CUSTOMER REGISTRATION
    public User registerUser(User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            throw new RuntimeException("Email already registered!");
        }

        user.setRole("CUSTOMER");
        user.setActive(true);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    // COMMON LOGIN
    public User loginUser(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user == null || user.getPassword() == null) {
            return null;
        }

        // Block deactivated Admin accounts
        if ("ADMIN".equalsIgnoreCase(user.getRole())
                && Boolean.FALSE.equals(user.getActive())) {
            return null;
        }

        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }

    // ADMIN LOGIN
    public User loginAdmin(String email, String password) {

        User user = loginUser(email, password);

        if (user == null ||
                !"ADMIN".equalsIgnoreCase(user.getRole())) {
            return null;
        }

        return user;
    }

    // SUPER ADMIN LOGIN
    public User loginSuperAdmin(String email, String password) {

        User user = loginUser(email, password);

        if (user == null ||
                !"SUPER_ADMIN".equalsIgnoreCase(user.getRole())) {
            return null;
        }

        return user;
    }

    // ADD ADMIN
    public User addAdmin(User admin) {

        if (admin.getEmail() == null ||
                admin.getEmail().isBlank()) {
            throw new RuntimeException("Email is required.");
        }

        if (admin.getPassword() == null ||
                admin.getPassword().isBlank()) {
            throw new RuntimeException("Password is required.");
        }

        if (userRepository.findByEmail(admin.getEmail().trim()) != null) {
            throw new RuntimeException("Email already registered!");
        }

        admin.setEmail(admin.getEmail().trim());
        admin.setRole("ADMIN");
        admin.setActive(true);
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));

        return userRepository.save(admin);
    }

    // GET ALL ADMINS
    public List<User> getAllAdmins() {

        return userRepository.findByRoleIgnoreCase("ADMIN");
    }

    // GET ADMIN BY ID
    public User getAdminById(Long id) {

        User admin = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Admin not found."));

        if (!"ADMIN".equalsIgnoreCase(admin.getRole())) {
            throw new RuntimeException("Invalid Admin account.");
        }

        return admin;
    }

    // UPDATE ADMIN
    public User updateAdmin(Long id, User updatedAdmin) {

        User admin = getAdminById(id);

        if (updatedAdmin.getFirstName() != null) {
            admin.setFirstName(updatedAdmin.getFirstName());
        }

        if (updatedAdmin.getLastName() != null) {
            admin.setLastName(updatedAdmin.getLastName());
        }

        if (updatedAdmin.getPhone() != null) {
            admin.setPhone(updatedAdmin.getPhone());
        }

        if (updatedAdmin.getEmail() != null &&
                !updatedAdmin.getEmail().isBlank()) {

            String newEmail = updatedAdmin.getEmail().trim();

            User existing = userRepository.findByEmail(newEmail);

            if (existing != null && !existing.getId().equals(id)) {
                throw new RuntimeException("Email already registered!");
            }

            admin.setEmail(newEmail);
        }

        if (updatedAdmin.getPassword() != null &&
                !updatedAdmin.getPassword().isBlank()) {

            admin.setPassword(
                    passwordEncoder.encode(updatedAdmin.getPassword()));
        }

        return userRepository.save(admin);
    }

    // ACTIVATE / DEACTIVATE ADMIN
    public User changeAdminStatus(Long id, boolean active) {

        User admin = getAdminById(id);

        admin.setActive(active);

        return userRepository.save(admin);
    }

    // DELETE ADMIN
    public void deleteAdmin(Long id) {

        User admin = getAdminById(id);

        userRepository.delete(admin);
    }

    // DASHBOARD STATISTICS
    public long getTotalAdmins() {

        return getAllAdmins().size();
    }

    public long getActiveAdmins() {

        return getAllAdmins().stream()
                .filter(admin -> !Boolean.FALSE.equals(admin.getActive()))
                .count();
    }

    public long getInactiveAdmins() {

        return getAllAdmins().stream()
                .filter(admin -> Boolean.FALSE.equals(admin.getActive()))
                .count();
    }
}