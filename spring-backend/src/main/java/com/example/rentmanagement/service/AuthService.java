package com.example.rentmanagement.service;

import com.example.rentmanagement.dto.OwnerDto;
import com.example.rentmanagement.dto.auth.AuthResponse;
import com.example.rentmanagement.dto.auth.LoginRequest;
import com.example.rentmanagement.dto.auth.RegisterRequest;

import java.util.UUID;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
    OwnerDto getCurrentOwner(UUID ownerId);
}
