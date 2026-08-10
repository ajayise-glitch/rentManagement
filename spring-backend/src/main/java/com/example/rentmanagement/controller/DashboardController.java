package com.example.rentmanagement.controller;

import com.example.rentmanagement.dto.dashboard.NotificationDto;
import com.example.rentmanagement.dto.dashboard.SummaryDto;
import com.example.rentmanagement.dto.dashboard.TrendDto;
import com.example.rentmanagement.security.OwnerPrincipal;
import com.example.rentmanagement.service.DashboardService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public SummaryDto summary(@AuthenticationPrincipal OwnerPrincipal principal) {
        return dashboardService.summary(principal.getId());
    }

    @GetMapping("/rent-trends")
    public List<TrendDto> trends(@AuthenticationPrincipal OwnerPrincipal principal) {
        return dashboardService.trends(principal.getId());
    }

    @GetMapping("/notifications")
    public List<NotificationDto> notifications(@AuthenticationPrincipal OwnerPrincipal principal) {
        return dashboardService.notifications(principal.getId());
    }
}
