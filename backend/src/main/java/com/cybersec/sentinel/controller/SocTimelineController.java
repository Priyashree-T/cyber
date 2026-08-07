package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.SocTimelineDTO.IncidentTimelineResponse;
import com.cybersec.sentinel.service.SocTimelineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/timeline")
@Tag(name = "SOC Event Timeline Engine", description = "Generates chronological event timelines from initial threat ingestion to incident closure.")
public class SocTimelineController {

    private final SocTimelineService timelineService;

    public SocTimelineController(SocTimelineService timelineService) {
        this.timelineService = timelineService;
    }

    @GetMapping("/incident/{incidentId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Incident Chronological Timeline", description = "Reconstructs full lifecycle timeline from threat detection to ticket containment.")
    public ResponseEntity<IncidentTimelineResponse> getIncidentTimeline(@PathVariable Long incidentId) {
        return ResponseEntity.ok(timelineService.getIncidentTimeline(incidentId));
    }

    @GetMapping("/threat/{threatId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Threat Timeline", description = "Reconstructs telemetry lifecycle events for a specific threat ID.")
    public ResponseEntity<IncidentTimelineResponse> getThreatTimeline(@PathVariable Long threatId) {
        return ResponseEntity.ok(timelineService.getThreatTimeline(threatId));
    }
}
