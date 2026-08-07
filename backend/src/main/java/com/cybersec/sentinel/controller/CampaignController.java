package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.CampaignDTOs.CampaignResponse;
import com.cybersec.sentinel.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/campaigns")
@Tag(name = "AI Attack Campaign Engine", description = "Detect, graph, and analyze multi-stage APT attack chains (Reconnaissance to Ransomware).")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get All Attack Campaigns", description = "Retrieve list of all detected attack campaigns with attack graphs.")
    public ResponseEntity<List<CampaignResponse>> getAllCampaigns() {
        return ResponseEntity.ok(campaignService.getAllCampaigns());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Campaign By ID", description = "Retrieve details and attack graph nodes for a specific campaign.")
    public ResponseEntity<CampaignResponse> getCampaignById(@PathVariable Long id) {
        return ResponseEntity.ok(campaignService.getCampaignById(id));
    }

    @PostMapping("/analyze")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Trigger AI Campaign Graph Analysis", description = "Run AI graph correlation to detect multi-stage attack chains.")
    public ResponseEntity<CampaignResponse> analyzeCampaigns() {
        return ResponseEntity.ok(campaignService.analyzeAndGenerateCampaign());
    }
}
