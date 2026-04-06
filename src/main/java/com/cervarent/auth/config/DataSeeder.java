package com.cervarent.auth.config;

import com.cervarent.auth.entity.AppUser;
import com.cervarent.auth.entity.Role;
import com.cervarent.auth.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUserIfNotExists("Professeur Test", "professeur@cervarent.cm", "Password123!", Role.PROFESSOR);
        createUserIfNotExists("Chercheur Test", "chercheur@cervarent.cm", "Password123!", Role.RESEARCHER);
        createUserIfNotExists("Etudiant Boursier Test", "etudiant@cervarent.cm", "Password123!", Role.SCHOLARSHIP_STUDENT);
        createUserIfNotExists("Admin Test", "admin@cervarent.cm", "Password123!", Role.ADMIN);
    }

    private void createUserIfNotExists(String fullName, String email, String rawPassword, Role role) {
        if (userRepository.existsByEmail(email)) {
            return;
        }

        AppUser user = AppUser.builder()
                .fullName(fullName)
                .email(email)
                .password(passwordEncoder.encode(rawPassword))
                .role(role)
                .enabled(true)
                .build();

        userRepository.save(user);
    }
}