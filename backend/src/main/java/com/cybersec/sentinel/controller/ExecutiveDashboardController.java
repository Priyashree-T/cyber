package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.ExecutiveDashboardDTO;
import com.cybersec.sentinel.service.ExecutiveDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/dashboard")
@Tag(name = "Executive SOC Dashboard", description = "Single enterprise overview endpoint summarizing threats, campaigns, alerts, incidents, and SOC health scores.")
public class ExecutiveDashboardController {

    private final ExecutiveDashboardService dashboardService;

    public ExecutiveDashboardController(ExecutiveDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/executive")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Executive SOC Overview", description = "Retrieves unified SOC metrics, top attack categories, highest risk threat, and SOC health score.")
    public ResponseEntity<ExecutiveDashboardDTO> getExecutiveDashboard() {
        return ResponseEntity.ok(dashboardService.getExecutiveSummary());
    }
}
