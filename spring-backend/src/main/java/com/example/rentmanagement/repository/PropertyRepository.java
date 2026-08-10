package com.example.rentmanagement.repository;

import com.example.rentmanagement.entity.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PropertyRepository extends JpaRepository<Property, UUID> {
    Page<Property> findByOwnerId(UUID ownerId, Pageable pageable);
    List<Property> findByOwnerId(UUID ownerId);
}
