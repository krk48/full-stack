package com.agrova.farming.controller;

import com.agrova.farming.dto.AuthRequest;
import com.agrova.farming.dto.AuthResponse;
import com.agrova.farming.dto.SignupRequest;
import com.agrova.farming.service.UserService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public AuthResponse signup(@Valid @RequestBody SignupRequest request) {
        return userService.signup(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        return userService.login(request);
    }

    @GetMapping("/verify/{token}")
    public Map<String, Boolean> verify(@PathVariable String token) {
        return Map.of("valid", userService.verify(token));
    }
}
