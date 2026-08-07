package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ResponseRecommendationDTOs.ResponseRecommendation;
import com.cybersec.sentinel.entity.Campaign;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AiResponseRecommendationService {

    private static final Logger log = LoggerFactory.getLogger(AiResponseRecommendationService.class);

    private final ThreatRepository threatRepository;
    private final CampaignRepository campaignRepository;

    public AiResponseRecommendationService(ThreatRepository threatRepository, CampaignRepository campaignRepository) {
        this.threatRepository = threatRepository;
        this.campaignRepository = campaignRepository;
    }

    public ResponseRecommendation generateThreatRecommendation(Long threatId) {
        log.info("Generating AI Response Recommendation for Threat ID: {}", threatId);

        Threat threat = threatRepository.findById(threatId)
                .orElseThrow(() -> new RuntimeException("Threat not found with ID: " + threatId));

        String attackType = threat.getAttackType() != null ? threat.getAttackType() : "SQL_INJECTION";
        String severity = threat.getSeverity() != null ? threat.getSeverity() : "HIGH";

        List<String> actions = new ArrayList<>();
        String priority;
        double reduction;
        int timeMinutes;
        String reasoning;

        if ("CRITICAL".equalsIgnoreCase(severity) || attackType.contains("EXFILTRATION")) {
            priority = "P1_IMMEDIATE";
            reduction = 92.5;
            timeMinutes = 10;
            reasoning = "High risk of active data exfiltration and perimeter breach. Immediate automated quarantine required.";
            actions.add("Instant Perimeter Firewall IP Block (" + threat.getSourceIp() + ")");
            actions.add("Inject WAF Rule #942100 for SQL/Payload Sanitization");
            actions.add("Isolate target host 10.0.4.15 from internal subnet");
            actions.add("Trigger Emergency DLP Socket Inspection");
            actions.add("Rotate DB & API Service Access Credentials");
        } else if ("HIGH".equalsIgnoreCase(severity) || attackType.contains("SQL")) {
            priority = "P2_HIGH";
            reduction = 85.0;
            timeMinutes = 15;
            reasoning = "Web application exploitation vulnerability detected. Immediate patch and WAF enforcement recommended.";
            actions.add("Block Source IP on Web Application Firewall");
            actions.add("Enable Parametrized SQL PreparedStatement Audit");
            actions.add("Patch Target Vulnerability CVE-2024-8891");
            actions.add("Increase Telemetry Log Monitoring Frequency");
        } else {
            priority = "P3_MODERATE";
            reduction = 68.0;
            timeMinutes = 30;
            reasoning = "Reconnaissance or authentication anomaly detected. Rate limiting and MFA challenge recommended.";
            actions.add("Enforce Step-Up MFA Challenge on Login Gateway");
            actions.add("Apply Socket Throttling Rule (Max 10 req/sec)");
            actions.add("Review User Session Audit Logs");
        }

        return new ResponseRecommendation(
                threat.getId(),
                "THREAT",
                priority,
                reduction,
                timeMinutes,
                reasoning,
                threat.getConfidenceScore() != null ? threat.getConfidenceScore() : 94.0,
                actions
        );
    }

    public ResponseRecommendation generateCampaignRecommendation(Long campaignId) {
        log.info("Generating AI Response Recommendation for Campaign ID: {}", campaignId);

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElse(null);

        String stage = campaign != null ? campaign.getStage() : "LATERAL_MOVEMENT";

        List<String> actions = new ArrayList<>();
        actions.add("Isolate Subnet 10.0.4.0/24 from Egress Gateway");
        actions.add("Quarantine Correlated Origin IP addresses on Perimeter Edge");
        actions.add("Force Global Active Directory Credentials Reset");
        actions.add("Deploy EDR Full Disk Scan across connected Target Nodes");

        return new ResponseRecommendation(
                campaignId,
                "CAMPAIGN",
                "P1_IMMEDIATE",
                96.0,
                20,
                "Multi-stage APT Campaign detected at stage: " + stage + ". Subnet containment recommended.",
                95.5,
                actions
        );
    }
}
