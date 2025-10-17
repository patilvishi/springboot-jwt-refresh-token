package com.example.jwtrefresh;

import com.example.jwtrefresh.model.UserEntity;
import com.example.jwtrefresh.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Main application class. Adds demo users on startup for testing.
 */
@SpringBootApplication
public class JwtRefreshApplication {

    public static void main(String[] args) {
        SpringApplication.run(JwtRefreshApplication.class, args);
    }

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(UserEntity.builder()
                        .username("john")
                        .password(passwordEncoder.encode("password"))
                        .role("USER")
                        .build());

                userRepository.save(UserEntity.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .role("ADMIN")
                        .build());
            }
        };
    }
}
