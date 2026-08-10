package com.example.rentmanagement.controller;

import com.example.rentmanagement.dto.tenant.CreateTenantRequest;
import com.example.rentmanagement.dto.tenant.TenantDto;
import com.example.rentmanagement.security.OwnerPrincipal;
import com.example.rentmanagement.service.TenantService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private static final Logger log = LoggerFactory.getLogger(TenantController.class);

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @GetMapping
    public List<TenantDto> list(@AuthenticationPrincipal OwnerPrincipal principal, @RequestParam Optional<String> search) {
        log.debug("API GET /api/tenants called by ownerId={}, search={}", principal.getId(), search.orElse(null));
        return tenantService.list(principal.getId(), search.orElse(null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantDto> get(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        log.debug("API GET /api/tenants/{} called by ownerId={}", id, principal.getId());
        return ResponseEntity.ok(tenantService.get(principal.getId(), id));
    }

    @PostMapping
    public ResponseEntity<TenantDto> create(@AuthenticationPrincipal OwnerPrincipal principal, @RequestBody CreateTenantRequest request) {
        log.debug("API POST /api/tenants called by ownerId={}, request={}", principal.getId(), request);
        return ResponseEntity.ok(tenantService.create(principal.getId(), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenantDto> update(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id, @RequestBody CreateTenantRequest request) {
        log.debug("API PUT /api/tenants/{} called by ownerId={}, request={}", id, principal.getId(), request);
        return ResponseEntity.ok(tenantService.update(principal.getId(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        log.debug("API DELETE /api/tenants/{} called by ownerId={}", id, principal.getId());
        tenantService.delete(principal.getId(), id);
        return ResponseEntity.noContent().build();
    }
}
