package com.hackathon.controllers;

import com.hackathon.dtos.AuthResponse;
import com.hackathon.dtos.LoginInput;
import com.hackathon.entity.User;
import com.hackathon.entity.Role;
import com.hackathon.repository.UserRepository;
import com.hackathon.services.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthController authController;

    @Test
    void testLogin() {
        LoginInput input = new LoginInput("testuser", "password");
        User user = new User();
        user.setUsername("testuser");
        user.setRole(Role.ADMIN);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(null);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(jwtService.generateToken("testuser")).thenReturn("mock-token");

        AuthResponse response = authController.login(input);
        
        assertNotNull(response);
        assertEquals("mock-token", response.token());
        assertEquals("testuser", response.username());
    }
}
