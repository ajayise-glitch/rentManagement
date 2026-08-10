package com.example.rentmanagement.security;

import java.util.UUID;

public class OwnerPrincipal {
    private final UUID id;
    private final String email;

    public OwnerPrincipal(UUID id, String email) {
        this.id = id;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}
