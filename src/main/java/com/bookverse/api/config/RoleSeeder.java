package com.bookverse.api.config;

import com.bookverse.api.model.Role;
import com.bookverse.api.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoleSeeder {

    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {
            // Check if roles exist, if not, create them
            if (roleRepository.findByName("ROLE_READER").isEmpty()) {
                roleRepository.save(new Role("ROLE_READER"));
            }
            if (roleRepository.findByName("ROLE_AUTHOR").isEmpty()) {
                roleRepository.save(new Role("ROLE_AUTHOR"));
            }
            if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
                roleRepository.save(new Role("ROLE_ADMIN"));
            }
            System.out.println("✅ Roles initialized successfully in PostgreSQL!");
        };
    }
}