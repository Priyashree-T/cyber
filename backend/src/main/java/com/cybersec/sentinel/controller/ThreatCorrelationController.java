package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.CorrelationDTOs.CorrelationResponse;
import com.cybersec.sentinel.service.ThreatCorrelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/correlations")
@Tag(name = "AI Threat Correlation Engine", description = "Correlate threats across Source IP, User, Device, Location, MITRE Technique, and Temporal Windows.")
public class ThreatCorrelationController {

    private final ThreatCorrelationService correlationService;

    public ThreatCorrelationController(ThreatCorrelationService correlationService) {
        this.correlationService = correlationService;
    }

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get All Threat Correlations", description = "Retrieve list of all identified threat correlation clusters.")
    public ResponseEntity<List<CorrelationResponse>> getAllCorrelations() {
        return ResponseEntity.ok(correlationService.getAllCorrelations());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Threat Correlation By ID", description = "Retrieve details and related threat IDs for a specific correlation cluster.")
    public ResponseEntity<CorrelationResponse> getCorrelationById(@PathVariable Long id) {
        return ResponseEntity.ok(correlationService.getCorrelationById(id));
    }

    @PostMapping("/analyze")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Trigger AI Threat Correlation Analysis", description = "Run multi-dimensional correlation engine over recent threat telemetry.")
    public ResponseEntity<CorrelationResponse> analyzeCorrelations() {
        return ResponseEntity.ok(correlationService.analyzeAndCorrelateThreats());
    }
}
