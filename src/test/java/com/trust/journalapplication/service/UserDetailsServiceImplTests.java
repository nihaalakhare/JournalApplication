package com.trust.journalapplication.service;

import com.trust.journalapplication.repositories.UserRepository;
import com.trust.journalapplication.services.UserDetailsServiceImpl;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@Disabled
@SpringBootTest
class UserDetailsServiceImplTests {

    @MockitoBean
    private UserRepository userRepository;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Test
    void testUserDetailsServiceImpl() {
        // Using setters
        com.trust.journalapplication.entities.User mockUser =
                new com.trust.journalapplication.entities.User();
        mockUser.setUsername("ram");
        mockUser.setPassword("ram");
        mockUser.setRoles(List.of("USER"));

        when(userRepository.findByUsername(ArgumentMatchers.anyString()))
                .thenReturn(mockUser);

        UserDetails result = userDetailsService.loadUserByUsername("ram");

        assertNotNull(result);
        assertEquals("ram", result.getUsername());
    }
}