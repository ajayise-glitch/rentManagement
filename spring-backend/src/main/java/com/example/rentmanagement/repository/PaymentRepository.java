package com.example.rentmanagement.repository;

import com.example.rentmanagement.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    List<Payment> findByOwnerId(UUID ownerId);
    List<Payment> findByPropertyId(UUID propertyId);
    List<Payment> findByTenantId(UUID tenantId);
}
