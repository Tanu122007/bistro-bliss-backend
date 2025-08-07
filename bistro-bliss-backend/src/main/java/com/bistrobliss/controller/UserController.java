package com.bistrobliss.controller;

import com.bistrobliss.entity.User;
import com.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Ensure this import is present
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder; // This will now be injected

    // Spring will automatically inject UserRepository and BCryptPasswordEncoder here
    public UserController(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        // Hash the password before saving it to the database
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // If you had a 'get' method that was causing an error, it might be due to
    // missing imports or incorrect return types/parameters.
    // For example, if you wanted to get a user by ID:
    // @GetMapping("/{id}")
    // public User getUserById(@PathVariable Long id) {
    //     return userRepository.findById(id).orElse(null); // Or throw an exception
    // }
}