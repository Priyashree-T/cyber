package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.ThreatDTOs.SimulationRequest;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.service.ThreatDetectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/threats")
@Tag(name = "Threat Detection Module", description = "Real-time threat monitoring, live traffic ingestion, and AI threat simulation.")
public class ThreatController {

    @Autowired
    private ThreatDetectionService threatService;

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Recent Threats", description = "Retrieve list of recent detected security threats.")
    public ResponseEntity<List<Threat>> getRecentThreats() {
        return ResponseEntity.ok(threatService.getAllThreats());
    }

    @PostMapping("/simulate")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Simulate Cyber Attack", description = "Trigger AI model classification on incoming payload/log features.")
    public ResponseEntity<Threat> simulateThreat(@RequestBody SimulationRequest request, Authentication authentication) {
        String username = authentication != null ? authentication.getName() : "ANALYST";
        Threat threat = threatService.analyzeAndStoreThreat(request, username);
        return ResponseEntity.ok(threat);
    }
}
