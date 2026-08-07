package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.MitreDTOs.ExplainableThreatDetail;
import com.cybersec.sentinel.dto.MitreDTOs.MitreMappingResponse;
import com.cybersec.sentinel.dto.MitreDTOs.TacticMatrixResponse;
import com.cybersec.sentinel.dto.MitreDTOs.TimelineEntryDTO;
import com.cybersec.sentinel.service.AiIntelligenceService;
import com.cybersec.sentinel.service.MitreAttackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/ai")
@Tag(name = "AI Intelligence Engine", description = "Explainable AI (XAI), Risk & Confidence Scoring, Recommendation Engine, MITRE ATT&CK Mapping, and Threat Timelines.")
public class AiIntelligenceController {

    private final AiIntelligenceService aiIntelligenceService;
    private final MitreAttackService mitreAttackService;

    public AiIntelligenceController(AiIntelligenceService aiIntelligenceService,
                                   MitreAttackService mitreAttackService) {
        this.aiIntelligenceService = aiIntelligenceService;
        this.mitreAttackService = mitreAttackService;
    }

    @GetMapping("/explain/{threatId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Explainable AI (XAI) Diagnosis", description = "Retrieve XAI breakdown including risk score, confidence score, feature importances, and recommendations.")
    public ResponseEntity<ExplainableThreatDetail> getExplainableThreatDetail(@PathVariable Long threatId) {
        return ResponseEntity.ok(aiIntelligenceService.getExplainableThreatDetail(threatId));
    }

    @GetMapping("/mitre/matrix")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "MITRE ATT&CK Matrix", description = "Retrieve full MITRE ATT&CK Tactic and Technique Matrix.")
    public ResponseEntity<List<TacticMatrixResponse>> getMitreMatrix() {
        return ResponseEntity.ok(mitreAttackService.getTacticMatrix());
    }

    @GetMapping("/mitre/threat/{threatId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "MITRE Mapping for Threat", description = "Retrieve MITRE ATT&CK mapping for specific threat ID.")
    public ResponseEntity<MitreMappingResponse> getMitreForThreat(@PathVariable Long threatId) {
        ExplainableThreatDetail detail = aiIntelligenceService.getExplainableThreatDetail(threatId);
        return ResponseEntity.ok(detail.getMitreMapping());
    }

    @GetMapping("/timeline")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Chronological Threat Timeline", description = "Retrieve reconstructed threat timeline with risk score metrics.")
    public ResponseEntity<List<TimelineEntryDTO>> getThreatTimeline() {
        return ResponseEntity.ok(aiIntelligenceService.getThreatTimeline());
    }
}
