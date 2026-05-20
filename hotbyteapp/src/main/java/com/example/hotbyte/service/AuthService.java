package com.example.hotbyte.service;
import com.example.hotbyte.domain.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hotbyte.Exception.AlreadyExistsException;
import com.example.hotbyte.Exception.BadRequestException;
import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.domain.UserRole;
import com.example.hotbyte.entity.User;
import com.example.hotbyte.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER
    public User register(User user) {

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new ResourceNotFoundException("Email is required");
        }

        if (user.getPassword() == null || user.getPassword().length() < 4) {
            throw new ResourceNotFoundException("Password must be at least 4 characters");
        }

        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new AlreadyExistsException("Email already exists");
        }

        // ✅ DEFAULT ROLE ONLY IF ROLE NOT SENT
        if (user.getRole() == null) {
        	user.setRole(UserRole.CUSTOMER);
        }

        // 🔐 Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepo.save(user);
    }

    // LOGIN
    public User login(String email, String password) {

        if (email == null || password == null) {
            throw new BadRequestException("Email and password required");
        }

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadRequestException("Invalid password");
        }

        return user;
    }
}