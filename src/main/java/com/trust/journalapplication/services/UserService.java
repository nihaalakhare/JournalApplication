package com.trust.journalapplication.services;


import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.repositories.UserImplRepository;
import com.trust.journalapplication.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserImplRepository userImplRepository;

    private static final PasswordEncoder encoder = new BCryptPasswordEncoder();


    public void save(User user) {
        userRepository.save(user);
    }

    public void saveNewUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRoles(List.of("ROLE_USER"));
        userRepository.save(user);
    }

    public void saveNewAdmin(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRoles(List.of("ROLE_USER","ROLE_ADMIN"));
        userRepository.save(user);
    }

    public User getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean deleteUser(String id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Transactional
    public void deleteByUsername(String username) {
        userRepository.deleteByUsername(username);
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public List<User> findUserforSentiment() {
        return userImplRepository.findUsersForSentimentAnalysis();
    }
}
