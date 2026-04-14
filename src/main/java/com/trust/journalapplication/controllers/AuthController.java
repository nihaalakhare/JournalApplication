package com.trust.journalapplication.controllers;

import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.repositories.UserRepository;
import com.trust.journalapplication.utils.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.*;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Value("${spring.security.oauth2.client.registration.google.client-id}")
    private String client_id;

    @Value("${spring.security.oauth2.client.registration.google.client-secret}")
    private String client_secret;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login/google")
    public void googleLogin(HttpServletResponse response) throws IOException {
        response.sendRedirect("/softjournal/oauth2/authorization/google");
    }


    @GetMapping("/oauth2/success")
    public ResponseEntity<?> oauth2Success(Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Not authenticated"));
            }

            OAuth2User principal = (OAuth2User) authentication.getPrincipal();

            String email   = principal.getAttribute("email");
            String name    = principal.getAttribute("name");
//            String picture = principal.getAttribute("picture");

            log.info("OAuth2 login success for: {}", email);

            // Save user if not exists
            User user = userRepository.findByEmail(email);
            if (user == null) {
                String randomPassword = UUID.randomUUID().toString();

                user = new User();
                user.setUsername(name);
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode(randomPassword)); // random password
                user.setRoles(List.of("USER"));                      // default role
                user.setSentimentAnalysis(false);

                userRepository.save(user);
                log.info("New OAuth2 user created: {}", email);
            }

            // Generate JWT — now client uses this for all future requests
            String token = jwtUtil.generateToken(user.getUsername());

            // Invalidate session after JWT is issued — back to stateless
            // (optional but recommended)

            return ResponseEntity.ok(Map.of(
                    "message",  "OAuth2 login successful",
                    "token",    token,
                    "username", user.getUsername(),
                    "email",    user.getEmail()
//                    "picture",  picture != null ? picture : ""
            ));

        } catch (Exception e) {
            log.error("OAuth2 success handling failed: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "OAuth2 login failed: " + e.getMessage()));
        }
    }


    @GetMapping("/oauth2/failure")
    public ResponseEntity<?> oauth2Failure() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Google login failed. Please try again."));
    }
}