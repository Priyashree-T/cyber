package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.entity.Alert;
import com.cybersec.sentinel.service.AlertManagementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/alerts-mgmt")
@Tag(name = "Alert Lifecycle Management", description = "Manage alert states (UNACKNOWLEDGED, ACKNOWLEDGED, RESOLVED, DISMISSED) and analyst assignments.")
public class AlertManagementController {

    private final AlertManagementService alertService;

    public AlertManagementController(AlertManagementService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "List Active Alerts")
    public ResponseEntity<List<Alert>> getAllAlerts() {
        return ResponseEntity.ok(alertService.getAllAlerts());
    }

    @PatchMapping("/{id}/lifecycle")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Update Alert Lifecycle Status", description = "Transition alert status to ACKNOWLEDGED, RESOLVED, or DISMISSED.")
    public ResponseEntity<Alert> updateAlertLifecycle(@PathVariable Long id,
                                                      @RequestParam String status,
                                                      Authentication authentication) {
        String username = authentication != null ? authentication.getName() : "ANALYST";
        return ResponseEntity.ok(alertService.updateAlertLifecycle(id, status, username));
    }
}
