package hotel_management_system.example.hotel.controller;

import hotel_management_system.example.hotel.model.User;
import hotel_management_system.example.hotel.model.UserRole;
import hotel_management_system.example.hotel.repo.UserRepo;
import hotel_management_system.example.hotel.service.AuthService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepo userRepo;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        if (userRepo.existsById(user.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists.");
        }

        // Create default role and assign user (bi-directional setup)
        UserRole defaultRole = new UserRole();
        defaultRole.setRole("USER");
        defaultRole.setUser(user);

        user.getRoles().add(defaultRole);  // This ensures cascade works

        try {
            userRepo.save(user);  // Saves both user and role
            return ResponseEntity.ok("User registered successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        boolean valid = authService.authenticate(user.getUsername(), user.getPassword());
        if (valid) {
            return ResponseEntity.ok("Login successful!");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials.");
        }
    }
    
    
    @GetMapping("/getting")
    public ResponseEntity<?> getUserDetails(@RequestParam String username) {
        Optional<User> user = userRepo.findByUsername(username);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }

}

