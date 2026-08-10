package com.example.rentmanagement.service.impl;

import com.example.rentmanagement.dto.dashboard.NotificationDto;
import com.example.rentmanagement.dto.dashboard.SummaryDto;
import com.example.rentmanagement.dto.dashboard.TrendDto;
import com.example.rentmanagement.repository.PaymentRepository;
import com.example.rentmanagement.repository.PropertyRepository;
import com.example.rentmanagement.repository.TenantRepository;
import com.example.rentmanagement.service.DashboardService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;
    private final PaymentRepository paymentRepository;

    public DashboardServiceImpl(PropertyRepository propertyRepository,
                                TenantRepository tenantRepository,
                                PaymentRepository paymentRepository) {
        this.propertyRepository = propertyRepository;
        this.tenantRepository = tenantRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public SummaryDto summary(UUID ownerId) {
        SummaryDto dto = new SummaryDto();
        dto.setTotalProperties(propertyRepository.findByOwnerId(ownerId).size());
        dto.setTotalTenants(tenantRepository.findByOwnerId(ownerId).size());
        dto.setMonthlyRevenue(paymentRepository.findByOwnerId(ownerId).stream()
                .filter(payment -> "Paid".equalsIgnoreCase(payment.getStatus()))
                .mapToInt(payment -> payment.getAmount() != null ? payment.getAmount() : 0)
                .sum());
        dto.setPendingPayments((int) paymentRepository.findByOwnerId(ownerId).stream()
                .filter(payment -> !"Paid".equalsIgnoreCase(payment.getStatus()))
                .count());
        return dto;
    }

    @Override
    public List<TrendDto> trends(UUID ownerId) {
        return List.of(
                createTrend("Jan", 18),
                createTrend("Feb", 22),
                createTrend("Mar", 24),
                createTrend("Apr", 21),
                createTrend("May", 26),
                createTrend("Jun", 28)
        );
    }

    @Override
    public List<NotificationDto> notifications(UUID ownerId) {
        return List.of(
                createNotification("note-01", "2 overdue payments pending", "alert"),
                createNotification("note-02", "New tenant request for Harbor House", "info")
        );
    }

    private TrendDto createTrend(String label, int value) {
        TrendDto dto = new TrendDto();
        dto.setLabel(label);
        dto.setValue(value);
        return dto;
    }

    private NotificationDto createNotification(String id, String title, String type) {
        NotificationDto dto = new NotificationDto();
        dto.setId(id);
        dto.setTitle(title);
        dto.setType(type);
        return dto;
    }
}
