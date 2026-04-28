package com.agrova.farming.config;

import com.agrova.farming.model.User;
import com.agrova.farming.model.UserRole;
import com.agrova.farming.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@agrova.local");
            admin.setFullName("System Admin");
            admin.setRole(UserRole.ADMIN);
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            userRepository.save(admin);
        }
    }
}
