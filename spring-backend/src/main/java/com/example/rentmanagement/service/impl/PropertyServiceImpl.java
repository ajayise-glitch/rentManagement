package com.example.rentmanagement.service.impl;

import com.example.rentmanagement.dto.property.CreatePropertyRequest;
import com.example.rentmanagement.dto.property.PropertyDto;
import com.example.rentmanagement.entity.Owner;
import com.example.rentmanagement.entity.Property;
import com.example.rentmanagement.repository.OwnerRepository;
import com.example.rentmanagement.repository.PropertyRepository;
import com.example.rentmanagement.service.PropertyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final OwnerRepository ownerRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository, OwnerRepository ownerRepository) {
        this.propertyRepository = propertyRepository;
        this.ownerRepository = ownerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PropertyDto> list(UUID ownerId, Pageable pageable, String search, String type, String status) {
        List<PropertyDto> properties = propertyRepository.findByOwnerId(ownerId).stream()
                .filter(property -> matches(property, search, type, status))
                .map(this::toDto)
                .collect(Collectors.toList());

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), properties.size());
        return new PageImpl<>(properties.subList(start, Math.max(start, end)), pageable, properties.size());
    }

    @Override
    @Transactional(readOnly = true)
    public PropertyDto get(UUID ownerId, UUID propertyId) {
        return propertyRepository.findById(propertyId)
                .filter(property -> property.getOwner().getId().equals(ownerId))
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));
    }

    @Override
    public PropertyDto create(UUID ownerId, CreatePropertyRequest request) {
        Owner owner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found"));

        Property property = new Property();
        property.setOwner(owner);
        property.setName(request.getName());
        property.setType(request.getType());
        property.setAddress(request.getAddress());
        property.setRent(request.getRent());
        property.setStatus(request.getStatus());

        return toDto(propertyRepository.save(property));
    }

    @Override
    public PropertyDto update(UUID ownerId, UUID propertyId, CreatePropertyRequest request) {
        Property property = propertyRepository.findById(propertyId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Property not found or access denied"));

        property.setName(request.getName());
        property.setType(request.getType());
        property.setAddress(request.getAddress());
        property.setRent(request.getRent());
        property.setStatus(request.getStatus());

        return toDto(propertyRepository.save(property));
    }

    @Override
    public void delete(UUID ownerId, UUID propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Property not found or access denied"));

        propertyRepository.delete(property);
    }

    private boolean matches(Property property, String search, String type, String status) {
        boolean matchesSearch = search == null || property.getName().toLowerCase().contains(search.toLowerCase())
                || property.getType().toLowerCase().contains(search.toLowerCase())
                || property.getAddress().toLowerCase().contains(search.toLowerCase())
                || property.getStatus().toLowerCase().contains(search.toLowerCase());
        boolean matchesType = type == null || property.getType().equalsIgnoreCase(type);
        boolean matchesStatus = status == null || property.getStatus().equalsIgnoreCase(status);
        return matchesSearch && matchesType && matchesStatus;
    }

    private PropertyDto toDto(Property property) {
        PropertyDto dto = new PropertyDto();
        dto.setId(property.getId());
        dto.setName(property.getName());
        dto.setType(property.getType());
        dto.setAddress(property.getAddress());
        dto.setRent(property.getRent());
        dto.setStatus(property.getStatus());
        return dto;
    }
}
