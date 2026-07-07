package com.bookverse.api.service;

import com.bookverse.api.dto.LoginRequest;
import com.bookverse.api.dto.UserRegistrationRequest;
import com.bookverse.api.model.Role;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.RoleRepository;
import com.bookverse.api.repository.UserRepository;
import com.bookverse.api.security.JwtUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    // Constructor Injection updated to include JwtUtils
    public UserService(UserRepository userRepository, RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public User registerUser(UserRegistrationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username is already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use");
        }

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        Role readerRole = roleRepository.findByName("ROLE_READER")
                .orElseThrow(() -> new RuntimeException("Default role not found. Database seeded?"));
        newUser.setRoles(Set.of(readerRole));

        return userRepository.save(newUser);
    }

    // NEW METHOD FOR LOGIN
    public String loginUser(LoginRequest request) {
        // 1. Find the user
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        // 2. Check if the provided password matches the hashed password in the database
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid username or password");
        }

        // 3. Generate and return the JWT
        return jwtUtils.generateJwtToken(user.getUsername());
    }
}