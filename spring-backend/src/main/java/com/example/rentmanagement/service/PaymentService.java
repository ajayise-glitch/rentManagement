package com.example.rentmanagement.service;

import com.example.rentmanagement.dto.payment.CreatePaymentRequest;
import com.example.rentmanagement.dto.payment.PaymentDto;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    PaymentDto create(UUID ownerId, CreatePaymentRequest request);
    PaymentDto update(UUID ownerId, UUID paymentId, CreatePaymentRequest request);
    void delete(UUID ownerId, UUID paymentId);
    List<PaymentDto> list(UUID ownerId, String status, String month, String search);
    PaymentDto get(UUID ownerId, UUID paymentId);
}
