package com.example.rentmanagement.service;

import com.example.rentmanagement.dto.tenant.CreateTenantRequest;
import com.example.rentmanagement.dto.tenant.TenantDto;

import java.util.List;
import java.util.UUID;

public interface TenantService {
    TenantDto create(UUID ownerId, CreateTenantRequest request);
    TenantDto update(UUID ownerId, UUID tenantId, CreateTenantRequest request);
    void delete(UUID ownerId, UUID tenantId);
    List<TenantDto> list(UUID ownerId, String search);
    TenantDto get(UUID ownerId, UUID tenantId);
}
