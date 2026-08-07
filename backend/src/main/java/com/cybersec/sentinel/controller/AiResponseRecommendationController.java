package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.ResponseRecommendationDTOs.ResponseRecommendation;
import com.cybersec.sentinel.service.AiResponseRecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/recommendations")
@Tag(name = "AI Response Recommendation Engine", description = "Generates targeted response recommendations, risk reduction metrics, and containment priorities.")
public class AiResponseRecommendationController {

    private final AiResponseRecommendationService recommendationService;

    public AiResponseRecommendationController(AiResponseRecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/threat/{threatId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Threat Recommendations", description = "Generates actionable AI mitigation recommendations for a specific threat.")
    public ResponseEntity<ResponseRecommendation> getThreatRecommendation(@PathVariable Long threatId) {
        return ResponseEntity.ok(recommendationService.generateThreatRecommendation(threatId));
    }

    @GetMapping("/campaign/{campaignId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Campaign Recommendations", description = "Generates subnet containment recommendations for an attack campaign.")
    public ResponseEntity<ResponseRecommendation> getCampaignRecommendation(@PathVariable Long campaignId) {
        return ResponseEntity.ok(recommendationService.generateCampaignRecommendation(campaignId));
    }
}
