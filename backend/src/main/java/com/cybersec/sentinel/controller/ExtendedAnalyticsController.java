package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.AnalyticsDTOs.ExtendedAnalyticsResponse;
import com.cybersec.sentinel.service.ExtendedAnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/analytics-ext")
@Tag(name = "Extended Analytics & Heatmaps", description = "Monthly attack trends, 24x7 threat intensity heatmaps, and country distribution.")
public class ExtendedAnalyticsController {

    private final ExtendedAnalyticsService extendedAnalyticsService;

    public ExtendedAnalyticsController(ExtendedAnalyticsService extendedAnalyticsService) {
        this.extendedAnalyticsService = extendedAnalyticsService;
    }

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Extended Analytics & Heatmap", description = "Retrieve monthly threat trends, heatmap matrix cells, protocol distribution, and country maps.")
    public ResponseEntity<ExtendedAnalyticsResponse> getExtendedAnalytics() {
        return ResponseEntity.ok(extendedAnalyticsService.getExtendedAnalytics());
    }
}
