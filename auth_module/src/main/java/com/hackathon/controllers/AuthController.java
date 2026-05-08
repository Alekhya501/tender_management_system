package com.hackathon.controllers;

import com.hackathon.dtos.AuthResponse;
import com.hackathon.dtos.LoginInput;
import com.hackathon.dtos.RegisterInput;
import com.hackathon.entity.User;
import com.hackathon.exceptions.ResourceNotFoundException;
import com.hackathon.repository.UserRepository;
import com.hackathon.services.JwtService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;

@Controller
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @MutationMapping
    public AuthResponse login(@Argument LoginInput input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(input.username(), input.password())
        );
        User user = userRepository.findByUsername(input.username())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + input.username()));
        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }

    @MutationMapping
    public User register(@Argument RegisterInput input) {
        try {
            System.out.println("Registering user: " + input.username());
            User user = User.builder()
                    .username(input.username())
                    .password(passwordEncoder.encode(input.password()))
                    .email(input.email())
                    .role(com.hackathon.entity.Role.valueOf(input.role().toUpperCase()))
                    .build();
            User saved = userRepository.save(user);
            System.out.println("User saved successfully with ID: " + saved.getId());
            return saved;
        } catch (Exception e) {
            System.err.println("Registration failed: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Registration failed: " + e.getMessage());
        }
    }
}
