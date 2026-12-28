
package com.ayman.aifashionstylist.controller;

import com.ayman.aifashionstylist.dto.AuthResponse;
import com.ayman.aifashionstylist.dto.LoginRequest;
import com.ayman.aifashionstylist.dto.RegisterRequest;
import com.ayman.aifashionstylist.dto.UserResponse;
import com.ayman.aifashionstylist.entity.User;
import com.ayman.aifashionstylist.mapper.UserMapper;
import com.ayman.aifashionstylist.service.JwtService;
import com.ayman.aifashionstylist.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(
            UserService userService,
            JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = userService.registerUser(
                request.getFullName(),
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UserMapper.toResponse(user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtService.generateToken(user);

        AuthResponse response = new AuthResponse(
                "Login successful.",
                token,
                user.getId(),
                user.getFullName(),
                user.getEmail()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> currentUser(
            @AuthenticationPrincipal Jwt jwt) {

        return ResponseEntity.ok(Map.of(
                "userId", jwt.getClaim("userId"),
                "fullName", jwt.getClaimAsString("fullName"),
                "email", jwt.getSubject()
        ));
    }
}
