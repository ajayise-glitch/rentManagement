package com.example.rentmanagement.service;

import com.example.rentmanagement.dto.dashboard.NotificationDto;
import com.example.rentmanagement.dto.dashboard.SummaryDto;
import com.example.rentmanagement.dto.dashboard.TrendDto;

import java.util.List;
import java.util.UUID;

public interface DashboardService {
    SummaryDto summary(UUID ownerId);
    List<TrendDto> trends(UUID ownerId);
    List<NotificationDto> notifications(UUID ownerId);
}
