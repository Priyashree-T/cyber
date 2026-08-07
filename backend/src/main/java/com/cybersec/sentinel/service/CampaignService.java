package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.CampaignDTOs.AttackGraphNode;
import com.cybersec.sentinel.dto.CampaignDTOs.CampaignResponse;
import com.cybersec.sentinel.entity.Campaign;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampaignService {

    private static final Logger log = LoggerFactory.getLogger(CampaignService.class);

    private final CampaignRepository campaignRepository;
    private final ThreatRepository threatRepository;
    private final CampaignAnalyzer campaignAnalyzer;

    public CampaignService(CampaignRepository campaignRepository,
                           ThreatRepository threatRepository,
                           CampaignAnalyzer campaignAnalyzer) {
        this.campaignRepository = campaignRepository;
        this.threatRepository = threatRepository;
        this.campaignAnalyzer = campaignAnalyzer;
    }

    public List<CampaignResponse> getAllCampaigns() {
        List<Campaign> campaigns = campaignRepository.findAll();
        if (campaigns.isEmpty()) {
            log.info("No campaign records found. Running initial AI Campaign Analysis...");
            Campaign newCampaign = campaignAnalyzer.runCampaignAnalysis();
            campaigns = List.of(newCampaign);
        }

        List<Threat> topThreats = threatRepository.findTop20ByOrderByTimestampDesc();
        List<AttackGraphNode> graphNodes = campaignAnalyzer.buildAttackGraphNodes(topThreats);

        return campaigns.stream()
                .map(c -> toResponseDTO(c, graphNodes))
                .collect(Collectors.toList());
    }

    public CampaignResponse getCampaignById(Long id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attack Campaign not found with ID: " + id));

        List<Threat> topThreats = threatRepository.findTop20ByOrderByTimestampDesc();
        List<AttackGraphNode> graphNodes = campaignAnalyzer.buildAttackGraphNodes(topThreats);

        return toResponseDTO(campaign, graphNodes);
    }

    public CampaignResponse analyzeAndGenerateCampaign() {
        log.info("Triggering dynamic AI Attack Campaign analysis over telemetry data...");
        Campaign campaign = campaignAnalyzer.runCampaignAnalysis();

        List<Threat> topThreats = threatRepository.findTop20ByOrderByTimestampDesc();
        List<AttackGraphNode> graphNodes = campaignAnalyzer.buildAttackGraphNodes(topThreats);

        return toResponseDTO(campaign, graphNodes);
    }

    private CampaignResponse toResponseDTO(Campaign c, List<AttackGraphNode> graph) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String createdAtStr = c.getCreatedAt() != null ? c.getCreatedAt().format(formatter) : "";

        return new CampaignResponse(
                c.getId(),
                c.getCampaignCode(),
                c.getName(),
                c.getStage(),
                c.getSeverity(),
                c.getRiskScore(),
                c.getConfidenceScore(),
                c.getLikelyNextAttack(),
                c.getEstimatedSuccessProbability(),
                c.getAiReasoning(),
                c.getTargetSystems(),
                c.getThreatCount(),
                c.getStatus(),
                createdAtStr,
                graph
        );
    }
}
