package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.dto.
        DashboardResponse;

import com.rakesh.careeraccelerator.service.
        DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService
            dashboardService;

    public DashboardController(
            DashboardService dashboardService) {

        this.dashboardService =
                dashboardService;
    }

    @GetMapping("/summary")
    public DashboardResponse summary() {

        return dashboardService
                .getDashboard();
    }
}