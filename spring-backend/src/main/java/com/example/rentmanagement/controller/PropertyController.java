package com.example.rentmanagement.controller;

import com.example.rentmanagement.dto.property.PropertyDto;
import com.example.rentmanagement.dto.property.CreatePropertyRequest;
import com.example.rentmanagement.security.OwnerPrincipal;
import com.example.rentmanagement.service.PropertyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public Page<PropertyDto> list(
            @AuthenticationPrincipal OwnerPrincipal principal,
            Pageable pageable,
            @RequestParam Optional<String> search,
            @RequestParam Optional<String> type,
            @RequestParam Optional<String> status
    ) {
        return propertyService.list(principal.getId(), pageable, search.orElse(null), type.orElse(null), status.orElse(null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDto> get(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        return ResponseEntity.ok(propertyService.get(principal.getId(), id));
    }

    @PostMapping
    public ResponseEntity<PropertyDto> create(@AuthenticationPrincipal OwnerPrincipal principal, @RequestBody CreatePropertyRequest request) {
        return ResponseEntity.ok(propertyService.create(principal.getId(), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyDto> update(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id, @RequestBody CreatePropertyRequest request) {
        return ResponseEntity.ok(propertyService.update(principal.getId(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        propertyService.delete(principal.getId(), id);
        return ResponseEntity.noContent().build();
    }
}
