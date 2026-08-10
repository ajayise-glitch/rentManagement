package com.example.rentmanagement.controller;

import com.example.rentmanagement.dto.payment.CreatePaymentRequest;
import com.example.rentmanagement.dto.payment.PaymentDto;
import com.example.rentmanagement.security.OwnerPrincipal;
import com.example.rentmanagement.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<PaymentDto> list(
            @AuthenticationPrincipal OwnerPrincipal principal,
            @RequestParam Optional<String> status,
            @RequestParam Optional<String> month,
            @RequestParam Optional<String> search
    ) {
        return paymentService.list(principal.getId(), status.orElse(null), month.orElse(null), search.orElse(null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentDto> get(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        return ResponseEntity.ok(paymentService.get(principal.getId(), id));
    }

    @PostMapping
    public ResponseEntity<PaymentDto> create(@AuthenticationPrincipal OwnerPrincipal principal, @RequestBody CreatePaymentRequest request) {
        return ResponseEntity.ok(paymentService.create(principal.getId(), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentDto> update(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id, @RequestBody CreatePaymentRequest request) {
        return ResponseEntity.ok(paymentService.update(principal.getId(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal OwnerPrincipal principal, @PathVariable UUID id) {
        paymentService.delete(principal.getId(), id);
        return ResponseEntity.noContent().build();
    }
}
