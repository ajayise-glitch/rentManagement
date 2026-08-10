package com.example.rentmanagement.service.impl;

import com.example.rentmanagement.dto.OwnerDto;
import com.example.rentmanagement.dto.auth.AuthResponse;
import com.example.rentmanagement.dto.auth.LoginRequest;
import com.example.rentmanagement.dto.auth.RegisterRequest;
import com.example.rentmanagement.entity.Owner;
import com.example.rentmanagement.repository.OwnerRepository;
import com.example.rentmanagement.security.JwtTokenProvider;
import com.example.rentmanagement.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final OwnerRepository ownerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthServiceImpl(OwnerRepository ownerRepository,
                           PasswordEncoder passwordEncoder,
                           JwtTokenProvider jwtTokenProvider) {
        this.ownerRepository = ownerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Owner owner = ownerRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), owner.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return buildAuthResponse(owner);
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (ownerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        Owner owner = new Owner();
        owner.setName(request.getName());
        owner.setEmail(request.getEmail());
        owner.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        owner.setCompany("Frent Property Management");

        Owner saved = ownerRepository.save(owner);
        return buildAuthResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public OwnerDto getCurrentOwner(UUID ownerId) {
        return ownerRepository.findById(ownerId)
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found"));
    }

    private AuthResponse buildAuthResponse(Owner owner) {
        AuthResponse response = new AuthResponse();
        response.setToken(jwtTokenProvider.generateToken(owner.getId(), owner.getEmail()));
        response.setOwner(toDto(owner));
        return response;
    }

    private OwnerDto toDto(Owner owner) {
        OwnerDto dto = new OwnerDto();
        dto.setId(owner.getId());
        dto.setName(owner.getName());
        dto.setEmail(owner.getEmail());
        dto.setCompany(owner.getCompany());
        dto.setPhone(owner.getPhone());
        return dto;
    }
}
