package com.hospital.config;

import com.hospital.entity.Role;
import com.hospital.entity.User;
import com.hospital.repository.RoleRepository;
import com.hospital.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData(RoleRepository roleRepository,
                               UserRepository userRepository) {

        return args -> {


            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));

            Role doctorRole = roleRepository.findByName("ROLE_DOCTOR")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_DOCTOR")));

            Role patientRole = roleRepository.findByName("ROLE_PATIENT")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_PATIENT")));


            if (userRepository.findByUsername("admin").isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");

                // 🔥 MUST encode password
                admin.setPassword(passwordEncoder.encode("admin123"));

                // 🔥 MUST assign role
                admin.setRoles(Set.of(adminRole));

                userRepository.save(admin);

                System.out.println("Admin created: admin / admin123");
            }

            System.out.println("Roles + Admin Initialized");
        };
    }
}