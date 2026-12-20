package com.example.employee;

import com.example.employee.entity.User;
import com.example.employee.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class ResetTestUserPassword implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ResetTestUserPassword(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        User user = userRepository.findByUsername("testuser123")
                .orElse(null);

        if (user == null) {
            System.out.println(
                    "testuser123 not found - skipping password reset");
            return;
        }

        user.setPassword(passwordEncoder.encode("Test123"));

        userRepository.save(user);

        System.out.println("Password reset successfully!");
    }
}