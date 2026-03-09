package com.pricewise.pricewise_backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.pricewise.pricewise_backend.entity.User;
import com.pricewise.pricewise_backend.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder;

    // Constructor
    public UserServiceImpl() {
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // ========= REGISTER =========
    @Override
    public User register(String name, String email, String password) {
        // Check if email already exists
        if (userRepository.findByEmail(email).isPresent()) {
            return null; // Email already registered
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(password));

        return userRepository.save(user);
    }

    // ========= LOGIN =========
    @Override
    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email.trim());

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            // Check password using BCrypt
            if (passwordEncoder.matches(password.trim(), user.getPassword())) {
                System.out.println("LOGIN SUCCESS: " + email);
                return user;
            } else {
                System.out.println("PASSWORD MISMATCH: " + email);
            }
        } else {
            System.out.println("EMAIL NOT FOUND: " + email);
        }

        return null;
    }
}
