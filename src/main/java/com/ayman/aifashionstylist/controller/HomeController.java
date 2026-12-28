package com.ayman.aifashionstylist.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
                "application", "AI Fashion Stylist",
                "status", "UP",
                "message", "Application is running successfully!"
        );
    }
}