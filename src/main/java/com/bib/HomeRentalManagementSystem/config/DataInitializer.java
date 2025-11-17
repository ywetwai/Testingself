package com.bib.HomeRentalManagementSystem.config;

import com.bib.HomeRentalManagementSystem.common.enums.Role;
import com.bib.HomeRentalManagementSystem.persistence.dao.user.UserRepository;
import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // Create admin
            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {

                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");

                String rawPassword = "admin123";
                admin.setPassword(passwordEncoder.encode(rawPassword));

                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
                System.out.println("Admin created: admin@gmail.com / admin123");

            } else {
                System.out.println("Admin already exists");
            }
        };
    }
}
