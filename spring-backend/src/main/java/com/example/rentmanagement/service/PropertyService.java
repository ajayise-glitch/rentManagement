package com.example.rentmanagement.service;

import com.example.rentmanagement.dto.property.CreatePropertyRequest;
import com.example.rentmanagement.dto.property.PropertyDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PropertyService {
    PropertyDto create(UUID ownerId, CreatePropertyRequest request);
    PropertyDto update(UUID ownerId, UUID propertyId, CreatePropertyRequest request);
    void delete(UUID ownerId, UUID propertyId);
    Page<PropertyDto> list(UUID ownerId, Pageable pageable, String search, String type, String status);
    PropertyDto get(UUID ownerId, UUID propertyId);
}
