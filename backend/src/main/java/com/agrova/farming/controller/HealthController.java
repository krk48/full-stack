package com.agrova.farming.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("")
public class HealthController {

    @GetMapping("")
    public Map<String, String> health() {
        return Map.of(
            "status", "RUNNING",
            "message", "Agrova Farming Backend API is running",
            "api_endpoints", "/auth, /farmer, /expert"
        );
    }

    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        return Map.of("status", "UP", "service", "Agrova Farming Backend");
    }
}
