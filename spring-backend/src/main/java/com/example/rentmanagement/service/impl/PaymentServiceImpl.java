package com.example.rentmanagement.service.impl;

import com.example.rentmanagement.dto.payment.CreatePaymentRequest;
import com.example.rentmanagement.dto.payment.PaymentDto;
import com.example.rentmanagement.entity.Payment;
import com.example.rentmanagement.entity.Property;
import com.example.rentmanagement.entity.Tenant;
import com.example.rentmanagement.repository.PaymentRepository;
import com.example.rentmanagement.repository.PropertyRepository;
import com.example.rentmanagement.repository.TenantRepository;
import com.example.rentmanagement.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final TenantRepository tenantRepository;
    private final PropertyRepository propertyRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              TenantRepository tenantRepository,
                              PropertyRepository propertyRepository) {
        this.paymentRepository = paymentRepository;
        this.tenantRepository = tenantRepository;
        this.propertyRepository = propertyRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentDto> list(UUID ownerId, String status, String month, String search) {
        return paymentRepository.findByOwnerId(ownerId).stream()
                .filter(payment -> matches(payment, status, month, search))
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentDto get(UUID ownerId, UUID paymentId) {
        return paymentRepository.findById(paymentId)
                .filter(payment -> payment.getOwner().getId().equals(ownerId))
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));
    }

    @Override
    public PaymentDto create(UUID ownerId, CreatePaymentRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .filter(t -> t.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Tenant not found or access denied"));

        Property property = tenant.getProperty();

        Payment payment = new Payment();
        payment.setOwner(tenant.getOwner());
        payment.setTenant(tenant);
        payment.setProperty(property);
        payment.setMonth(request.getMonth());
        payment.setAmount(request.getAmount());
        payment.setStatus(request.getStatus());
        payment.setMethod(request.getMethod());

        return toDto(paymentRepository.save(payment));
    }

    @Override
    public PaymentDto update(UUID ownerId, UUID paymentId, CreatePaymentRequest request) {
        Payment payment = paymentRepository.findById(paymentId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Payment not found or access denied"));

        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .filter(t -> t.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Tenant not found or access denied"));

        payment.setTenant(tenant);
        payment.setProperty(tenant.getProperty());
        payment.setMonth(request.getMonth());
        payment.setAmount(request.getAmount());
        payment.setStatus(request.getStatus());
        payment.setMethod(request.getMethod());

        return toDto(paymentRepository.save(payment));
    }

    @Override
    public void delete(UUID ownerId, UUID paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .filter(existing -> existing.getOwner().getId().equals(ownerId))
                .orElseThrow(() -> new IllegalArgumentException("Payment not found or access denied"));

        paymentRepository.delete(payment);
    }

    private boolean matches(Payment payment, String status, String month, String search) {
        boolean statusMatches = status == null || payment.getStatus().equalsIgnoreCase(status);
        boolean monthMatches = month == null || payment.getMonth().equalsIgnoreCase(month);
        boolean searchMatches = search == null || payment.getTenant().getName().toLowerCase().contains(search.toLowerCase())
                || payment.getProperty().getName().toLowerCase().contains(search.toLowerCase())
                || payment.getMonth().toLowerCase().contains(search.toLowerCase())
                || payment.getStatus().toLowerCase().contains(search.toLowerCase());
        return statusMatches && monthMatches && searchMatches;
    }

    private PaymentDto toDto(Payment payment) {
        PaymentDto dto = new PaymentDto();
        dto.setId(payment.getId());
        dto.setTenantId(payment.getTenant().getId());
        dto.setTenantName(payment.getTenant().getName());
        dto.setPropertyId(payment.getProperty().getId());
        dto.setPropertyName(payment.getProperty().getName());
        dto.setMonth(payment.getMonth());
        dto.setAmount(payment.getAmount());
        dto.setStatus(payment.getStatus());
        dto.setMethod(payment.getMethod());
        return dto;
    }
}
