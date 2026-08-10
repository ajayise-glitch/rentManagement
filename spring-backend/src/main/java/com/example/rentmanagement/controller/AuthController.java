package com.example.rentmanagement.controller;

import com.example.rentmanagement.dto.OwnerDto;
import com.example.rentmanagement.dto.auth.AuthResponse;
import com.example.rentmanagement.dto.auth.LoginRequest;
import com.example.rentmanagement.dto.auth.RegisterRequest;
import com.example.rentmanagement.security.OwnerPrincipal;
import com.example.rentmanagement.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @GetMapping("/me")
    public ResponseEntity<OwnerDto> me(@AuthenticationPrincipal OwnerPrincipal principal) {
        return ResponseEntity.ok(authService.getCurrentOwner(principal.getId()));
    }
}
