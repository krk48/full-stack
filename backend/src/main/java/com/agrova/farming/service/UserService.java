package com.agrova.farming.service;

import com.agrova.farming.dto.AuthRequest;
import com.agrova.farming.dto.AuthResponse;
import com.agrova.farming.dto.SignupRequest;
import com.agrova.farming.dto.UserDTO;
import com.agrova.farming.model.User;
import com.agrova.farming.model.UserRole;
import com.agrova.farming.repository.UserRepository;
import com.agrova.farming.security.JwtProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
    }

    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(CONFLICT, "Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(CONFLICT, "Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        user.setFullName(request.getFullName().trim());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() == null ? UserRole.FARMER : request.getRole());

        User saved = userRepository.save(user);
        String token = jwtProvider.generateToken(saved.getUsername());
        return new AuthResponse(token, "Signup successful", UserDTO.from(saved));
    }

    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new ResponseStatusException(UNAUTHORIZED, "Invalid credentials");
        }

        // Validate role if provided
        if (request.getRole() != null && !request.getRole().isEmpty()) {
            try {
                UserRole requestedRole = UserRole.valueOf(request.getRole().toUpperCase());
                if (!user.getRole().equals(requestedRole)) {
                    throw new ResponseStatusException(UNAUTHORIZED, "User role does not match the requested role");
                }
            } catch (IllegalArgumentException e) {
                throw new ResponseStatusException(UNAUTHORIZED, "Invalid role provided");
            }
        }

        String token = jwtProvider.generateToken(user.getUsername());
        return new AuthResponse(token, "Login successful", UserDTO.from(user));
    }

    public User authenticateFromBearer(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(UNAUTHORIZED, "Missing Bearer token");
        }

        String token = authHeader.substring(7);
        if (!jwtProvider.validateToken(token)) {
            throw new ResponseStatusException(UNAUTHORIZED, "Invalid or expired token");
        }

        String username = jwtProvider.getUsernameFromToken(token);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "User not found"));
    }

    public boolean verify(String token) {
        return jwtProvider.validateToken(token);
    }
}
