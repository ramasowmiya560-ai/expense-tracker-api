package com.expensetracker.controller;

import com.expensetracker.dto.DashboardResponse;
import com.expensetracker.service.DashboardService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // GET /api/dashboard
    @GetMapping
    public DashboardResponse getDashboard(Authentication auth) {
        return dashboardService.getDashboard(auth.getName());
    }
}
