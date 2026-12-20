package com.glowvana.glowvana.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.glowvana.glowvana.entity.User;
import com.glowvana.glowvana.repository.UserRepository;

@Component
public class SuperAdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Environment environment;

    public SuperAdminInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            Environment environment) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {

        String email = environment.getProperty(
                "GLOWVANA_SUPER_ADMIN_EMAIL");

        String password = environment.getProperty(
                "GLOWVANA_SUPER_ADMIN_PASSWORD");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            System.out.println(
                "Super Admin setup skipped: credentials not configured.");
            return;
        }

        User existingUser = userRepository.findByEmail(email.trim());

        if (existingUser != null) {

            if (!"SUPER_ADMIN".equalsIgnoreCase(existingUser.getRole())) {
                throw new IllegalStateException(
                    "Super Admin email already belongs to another account.");
            }

            System.out.println("Super Admin account already exists.");
            return;
        }

        User superAdmin = new User();

        superAdmin.setFirstName("Madhavi");
        superAdmin.setLastName("Wakshe");
        superAdmin.setEmail(email.trim());
        superAdmin.setRole("SUPER_ADMIN");
        superAdmin.setPassword(passwordEncoder.encode(password));

        userRepository.save(superAdmin);

        System.out.println("Super Admin account created successfully!");
    }
}