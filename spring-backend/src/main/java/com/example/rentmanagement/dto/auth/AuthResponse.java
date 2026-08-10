package com.example.rentmanagement.dto.auth;

import com.example.rentmanagement.dto.OwnerDto;

public class AuthResponse {
    private String token;
    private OwnerDto owner;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public OwnerDto getOwner() {
        return owner;
    }

    public void setOwner(OwnerDto owner) {
        this.owner = owner;
    }
}
