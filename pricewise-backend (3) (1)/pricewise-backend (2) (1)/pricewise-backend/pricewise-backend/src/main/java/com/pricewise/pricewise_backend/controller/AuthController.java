package com.pricewise.pricewise_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pricewise.pricewise_backend.dto.RegisterRequest;
import com.pricewise.pricewise_backend.entity.User;
import com.pricewise.pricewise_backend.service.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private UserService userService;

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User loggedInUser = userService.login(
                user.getEmail(),
                user.getPassword()
        );

        if (loggedInUser != null) {
            return ResponseEntity.ok(loggedInUser);
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }


    // ================= REGISTER =================
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        User createdUser = userService.register(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );

        if (createdUser == null) {
            return ResponseEntity.badRequest()
                    .body("Email already exists");
        }

        // Auto-login behavior: return user directly
        return ResponseEntity.ok(createdUser);
    }
}
