package com.example.rentmanagement.service.impl;

import com.example.rentmanagement.dto.tenant.CreateTenantRequest;
import com.example.rentmanagement.dto.tenant.TenantDto;
import com.example.rentmanagement.entity.Property;
import com.example.rentmanagement.entity.Tenant;
import com.example.rentmanagement.repository.PropertyRepository;
import com.example.rentmanagement.repository.TenantRepository;
import com.example.rentmanagement.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.rentmanagement.service.TenantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TenantServiceImpl implements TenantService {

    private static final Logger log = LoggerFactory.getLogger(TenantServiceImpl.class);

    private final TenantRepository tenantRepository;
    private final PropertyRepository propertyRepository;
    private final PaymentRepository paymentRepository;

    public TenantServiceImpl(TenantRepository tenantRepository, PropertyRepository propertyRepository, PaymentRepository paymentRepository) {
        this.tenantRepository = tenantRepository;
        this.propertyRepository = propertyRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TenantDto> list(UUID ownerId, String search) {
        log.debug("list called for ownerId={}, search={}", ownerId, search);
        return tenantRepository.findByOwnerId(ownerId).stream()
                .filter(tenant -> matches(tenant, search))
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TenantDto get(UUID ownerId, UUID tenantId) {
        log.debug("get called for ownerId={}, tenantId={}", ownerId, tenantId);
        return tenantRepository.findById(tenantId)
                .filter(tenant -> tenant.getOwner().getId().equals(ownerId))
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Tenant not found"));
    }

    @Override
    public TenantDto create(UUID ownerId, CreateTenantRequest request) {
        log.debug("create called for ownerId={}, request={}", ownerId, request);
        validateCreateRequest(request);

        Property property = propertyRepository.findById(request.getPropertyId())
                .filter(prop -> prop.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Property not found or access denied"));

        // check for duplicate email for same property
        boolean duplicate = tenantRepository.findByPropertyId(request.getPropertyId()).stream()
                .anyMatch(t -> t.getEmail() != null && t.getEmail().equalsIgnoreCase(request.getEmail()));
        if (duplicate) {
            throw new IllegalArgumentException("A tenant with the same email already exists for this property");
        }

        Tenant tenant = new Tenant();
        tenant.setOwner(property.getOwner());
        tenant.setProperty(property);
        tenant.setName(request.getName());
        tenant.setPhone(request.getPhone());
        tenant.setEmail(request.getEmail());
        tenant.setIdProof(request.getIdProof());

        Tenant saved = tenantRepository.save(tenant);
        log.info("tenant created id={} ownerId={}", saved.getId(), ownerId);
        return toDto(saved);
    }

    @Override
    public TenantDto update(UUID ownerId, UUID tenantId, CreateTenantRequest request) {
        log.debug("update called for ownerId={}, tenantId={}, request={}", ownerId, tenantId, request);
        Tenant tenant = tenantRepository.findById(tenantId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Tenant not found or access denied"));
        validateCreateRequest(request);

        Property property = propertyRepository.findById(request.getPropertyId())
            .filter(prop -> prop.getOwner().getId().equals(ownerId))
            .orElseThrow(() -> new IllegalArgumentException("Property not found or access denied"));

        // check duplicate email on update (ignore same tenant)
        boolean duplicate = tenantRepository.findByPropertyId(request.getPropertyId()).stream()
            .anyMatch(t -> !t.getId().equals(tenantId) && t.getEmail() != null && t.getEmail().equalsIgnoreCase(request.getEmail()));
        if (duplicate) {
            throw new IllegalArgumentException("Another tenant with the same email exists for this property");
        }

        tenant.setName(request.getName());
        tenant.setPhone(request.getPhone());
        tenant.setEmail(request.getEmail());
        tenant.setIdProof(request.getIdProof());
        tenant.setProperty(property);

        Tenant saved = tenantRepository.save(tenant);
        log.info("tenant updated id={} ownerId={}", saved.getId(), ownerId);
        return toDto(saved);
    }

    @Override
    public void delete(UUID ownerId, UUID tenantId) {
        log.debug("delete called for ownerId={}, tenantId={}", ownerId, tenantId);
        Tenant tenant = tenantRepository.findById(tenantId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Tenant not found or access denied"));
        // check for dependent payments
        boolean hasPayments = !paymentRepository.findByTenantId(tenantId).isEmpty();
        if (hasPayments) {
            throw new IllegalArgumentException("Cannot delete tenant with existing payments");
        }

        tenantRepository.delete(tenant);
        log.info("tenant deleted id={} ownerId={}", tenantId, ownerId);
    }

    private void validateCreateRequest(CreateTenantRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tenant name is required");
        }
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Tenant email is required");
        }
        if (request.getPhone() == null || request.getPhone().trim().isEmpty()) {
            throw new IllegalArgumentException("Tenant phone is required");
        }
        if (request.getPropertyId() == null) {
            throw new IllegalArgumentException("PropertyId is required");
        }
    }

    private boolean matches(Tenant tenant, String search) {
        return search == null || tenant.getName().toLowerCase().contains(search.toLowerCase())
                || tenant.getEmail().toLowerCase().contains(search.toLowerCase())
                || tenant.getPhone().toLowerCase().contains(search.toLowerCase())
                || tenant.getProperty().getName().toLowerCase().contains(search.toLowerCase());
    }

    private TenantDto toDto(Tenant tenant) {
        TenantDto dto = new TenantDto();
        dto.setId(tenant.getId());
        dto.setName(tenant.getName());
        dto.setPhone(tenant.getPhone());
        dto.setEmail(tenant.getEmail());
        dto.setIdProof(tenant.getIdProof());
        dto.setPropertyId(tenant.getProperty().getId());
        dto.setPropertyName(tenant.getProperty().getName());
        return dto;
    }
}
