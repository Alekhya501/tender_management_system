package com.hackathon.services;

import com.hackathon.entity.User;
import com.hackathon.entity.Role;
import com.hackathon.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SecurityConfigTest {

    @Mock
    private UserRepository userRepository;

    @Test
    void testUserDetailsService() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password");
        user.setRole(Role.ADMIN);

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        SecurityConfig config = new SecurityConfig(null, userRepository);
        UserDetailsService service = config.userDetailsService();
        
        UserDetails details = service.loadUserByUsername("testuser");
        assertNotNull(details);
        assertEquals("testuser", details.getUsername());
    }
}
