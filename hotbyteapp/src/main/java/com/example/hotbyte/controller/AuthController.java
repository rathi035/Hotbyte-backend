package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hotbyte.dto.*;
import com.example.hotbyte.entity.User;
import com.example.hotbyte.service.AuthService;
import com.example.hotbyte.config.JwtUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequestDto request) {

        // Convert DTO → Entity
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        // ✅ IMPORTANT
        user.setRole(request.getRole());

        // Save user
        User savedUser = authService.register(user);

        // Convert Entity → DTO
        UserDto dto = new UserDto();
        dto.setId(savedUser.getId());
        dto.setFullName(savedUser.getFullName());
        dto.setEmail(savedUser.getEmail());
        dto.setRole(savedUser.getRole());

        return ResponseEntity.ok(dto);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody AuthRequestDto request) {

        // Validate user
        User user = authService.login(request.getEmail(), request.getPassword());

        // Generate JWT
        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        // Convert Entity → DTO
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        // Final response
        AuthResponseDto response = new AuthResponseDto(token, dto);

        return ResponseEntity.ok(response);
    }
}