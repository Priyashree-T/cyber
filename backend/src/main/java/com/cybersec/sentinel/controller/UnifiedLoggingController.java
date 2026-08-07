package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.LogDTOs.SystemLogsOverview;
import com.cybersec.sentinel.service.ComprehensiveLoggingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/logs")
@Tag(name = "Unified Compliance & Audit Logs", description = "Aggregates User Audit Logs, Attack Logs, System Logs, Firewall Logs, and AI Decision Traces.")
public class UnifiedLoggingController {

    private final ComprehensiveLoggingService loggingService;

    public UnifiedLoggingController(ComprehensiveLoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @GetMapping("/unified")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get Unified System Logs", description = "Retrieve aggregated User Audit, Threat, System, Firewall, and AI Decision logs.")
    public ResponseEntity<SystemLogsOverview> getUnifiedLogs() {
        return ResponseEntity.ok(loggingService.getUnifiedLogs());
    }
}
