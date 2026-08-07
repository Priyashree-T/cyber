package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.ThreatDTOs.IncidentRequest;
import com.cybersec.sentinel.entity.Incident;
import com.cybersec.sentinel.service.IncidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/incidents")
@Tag(name = "Incident Management", description = "Create, assign, triage, and resolve security incidents.")
public class IncidentController {

    @Autowired
    private IncidentService incidentService;

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "List Active Incidents")
    public ResponseEntity<List<Incident>> getAllIncidents() {
        return ResponseEntity.ok(incidentService.getAllIncidents());
    }

    @PostMapping
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Create Security Incident")
    public ResponseEntity<Incident> createIncident(@RequestBody IncidentRequest request) {
        return ResponseEntity.ok(incidentService.createIncident(request));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Update Incident Status")
    public ResponseEntity<Incident> updateStatus(@PathVariable Long id,
                                                 @RequestParam(required = false) String status,
                                                 @RequestParam(required = false) String assignedTo) {
        return ResponseEntity.ok(incidentService.updateIncidentStatus(id, status, assignedTo));
    }
}
