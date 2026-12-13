package com.nova.todo.service;

import com.nova.todo.model.User;
import com.nova.todo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * Register and login logic.
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create a new account.
     * Returns an error message, or null if everything is fine.
     */
    public String register(String name, String username, String password) {
        if (name.isBlank() || username.isBlank() || password.isBlank()) {
            return "Please fill in all the boxes.";
        }
        if (userRepository.findByUsername(username) != null) {
            return "This username is already taken. Try another one.";
        }
        User user = new User(0, name, username, hash(password));
        userRepository.save(user);
        return null;
    }

    /**
     * Check username and password.
     * Returns the user if correct, or null if wrong.
     */
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            return null;
        }
        if (!user.getPassword().equals(hash(password))) {
            return null;
        }
        return user;
    }

    // Turn a password into a hash so the real password
    // is never saved in the database.
    private String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
