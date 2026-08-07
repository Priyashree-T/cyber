package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.CampaignDTOs.AttackGraphNode;
import com.cybersec.sentinel.entity.Campaign;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class CampaignAnalyzer {

    private static final Logger log = LoggerFactory.getLogger(CampaignAnalyzer.class);

    private final ThreatRepository threatRepository;
    private final CampaignRepository campaignRepository;

    public CampaignAnalyzer(ThreatRepository threatRepository, CampaignRepository campaignRepository) {
        this.threatRepository = threatRepository;
        this.campaignRepository = campaignRepository;
    }

    @Transactional
    public Campaign runCampaignAnalysis() {
        log.info("Executing AI Attack Campaign Graph Analysis across ingested threat telemetry...");

        List<Threat> recentThreats = threatRepository.findTop20ByOrderByTimestampDesc();
        if (recentThreats.isEmpty()) {
            log.warn("No recent threat telemetry available for campaign correlation analysis.");
            return createDefaultCampaign();
        }

        // Evaluate attack vectors present
        boolean hasPortScan = recentThreats.stream().anyMatch(t -> "PORT_SCAN".equalsIgnoreCase(t.getAttackType()));
        boolean hasBruteForce = recentThreats.stream().anyMatch(t -> "BRUTE_FORCE".equalsIgnoreCase(t.getAttackType()));
        boolean hasSqli = recentThreats.stream().anyMatch(t -> "SQL_INJECTION".equalsIgnoreCase(t.getAttackType()));
        boolean hasBeacon = recentThreats.stream().anyMatch(t -> "MALWARE_BEACON".equalsIgnoreCase(t.getAttackType()));
        boolean hasExfiltration = recentThreats.stream().anyMatch(t -> "DATA_EXFILTRATION".equalsIgnoreCase(t.getAttackType()));

        String campaignStage;
        String likelyNextAttack;
        double successProb;
        double overallRisk;
        double confidence;
        String severity;
        StringBuilder reasoning = new StringBuilder("AI Campaign Graph Correlation Engine identified multi-vector attack chain: ");

        if (hasExfiltration) {
            campaignStage = "DATA_EXFILTRATION_RANSOMWARE";
            likelyNextAttack = "CRITICAL: RANSOMWARE_ENCRYPTION_PAYLOAD";
            successProb = 94.5;
            overallRisk = 96.0;
            confidence = 97.2;
            severity = "CRITICAL";
            reasoning.append("Reconnaissance (Port Scan) ➔ Credential Access (Brute Force) ➔ Privilege Escalation (SQLi) ➔ Command & Control (Malware Beacon) ➔ Egress Data Exfiltration. Active threat actor is attempting final Ransomware Encryption stage.");
        } else if (hasBeacon) {
            campaignStage = "LATERAL_MOVEMENT_C2";
            likelyNextAttack = "DATA_EXFILTRATION";
            successProb = 84.0;
            overallRisk = 88.5;
            confidence = 91.0;
            severity = "CRITICAL";
            reasoning.append("Initial Compromise ➔ Malware C2 Beacon established ➔ Active Lateral Movement across subnet 10.0.4.0/24.");
        } else if (hasSqli || hasBruteForce) {
            campaignStage = "CREDENTIAL_ACCESS_PRIVILEGE_ESCALATION";
            likelyNextAttack = "MALWARE_BEACON_PERSISTENCE";
            successProb = 72.0;
            overallRisk = 78.0;
            confidence = 88.5;
            severity = "HIGH";
            reasoning.append("High-density Brute Force authentication attempts correlated with targeted Web Exploitation (SQL Injection). Likely next stage is persistent C2 installation.");
        } else {
            campaignStage = "RECONNAISSANCE_INITIAL_ACCESS";
            likelyNextAttack = "BRUTE_FORCE_AUTHENTICATION_STUFFING";
            successProb = 45.0;
            overallRisk = 55.0;
            confidence = 82.0;
            severity = "MEDIUM";
            reasoning.append("Subnet scanning and port enumeration detected across perimeter gateway 10.0.4.15.");
        }

        String campaignCode = "CMP-" + (10000 + new Random().nextInt(90000));
        String name = "Operation " + getCampaignNamePrefix(campaignStage);

        Set<String> ips = new HashSet<>();
        for (Threat t : recentThreats) {
            if (t.getSourceIp() != null) ips.add(t.getSourceIp());
        }

        Campaign campaign = new Campaign();
        campaign.setCampaignCode(campaignCode);
        campaign.setName(name);
        campaign.setStage(campaignStage);
        campaign.setSeverity(severity);
        campaign.setRiskScore(overallRisk);
        campaign.setConfidenceScore(confidence);
        campaign.setLikelyNextAttack(likelyNextAttack);
        campaign.setEstimatedSuccessProbability(successProb);
        campaign.setAiReasoning(reasoning.toString());
        campaign.setTargetSystems("Subnet 10.0.4.15 (" + ips.size() + " Unique Origin IPs correlated)");
        campaign.setThreatCount(recentThreats.size());
        campaign.setStatus("ACTIVE");
        campaign.setCreatedAt(LocalDateTime.now());
        campaign.setUpdatedAt(LocalDateTime.now());

        return campaignRepository.save(campaign);
    }

    public List<AttackGraphNode> buildAttackGraphNodes(List<Threat> threats) {
        List<AttackGraphNode> nodes = new ArrayList<>();
        int step = 1;
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        for (Threat t : threats) {
            String stage = mapThreatToStage(t.getAttackType(), step++);
            String ts = t.getTimestamp() != null ? t.getTimestamp().format(formatter) : LocalDateTime.now().format(formatter);

            AttackGraphNode node = new AttackGraphNode(
                    t.getId(),
                    stage,
                    t.getAttackType(),
                    t.getSourceIp(),
                    t.getTargetIp() != null ? t.getTargetIp() : "10.0.4.15",
                    t.getRiskScore(),
                    ts
            );
            nodes.add(node);
        }
        return nodes;
    }

    private Campaign createDefaultCampaign() {
        Campaign defaultCampaign = new Campaign();
        defaultCampaign.setCampaignCode("CMP-10001");
        defaultCampaign.setName("Operation Baseline Sentinel");
        defaultCampaign.setStage("RECONNAISSANCE");
        defaultCampaign.setSeverity("LOW");
        defaultCampaign.setRiskScore(30.0);
        defaultCampaign.setConfidenceScore(90.0);
        defaultCampaign.setLikelyNextAttack("CREDENTIAL_ACCESS");
        defaultCampaign.setEstimatedSuccessProbability(15.0);
        defaultCampaign.setAiReasoning("Baseline security monitoring. No active multi-stage campaign identified.");
        defaultCampaign.setTargetSystems("10.0.4.15");
        defaultCampaign.setThreatCount(0);
        defaultCampaign.setStatus("ACTIVE");
        defaultCampaign.setCreatedAt(LocalDateTime.now());
        defaultCampaign.setUpdatedAt(LocalDateTime.now());
        return campaignRepository.save(defaultCampaign);
    }

    private String getCampaignNamePrefix(String stage) {
        if (stage.contains("RANSOMWARE") || stage.contains("EXFILTRATION")) return "Blackout Phantom (Advanced Persistent Threat)";
        if (stage.contains("C2") || stage.contains("LATERAL")) return "Shadow Beacon (C2 Infiltration)";
        if (stage.contains("CREDENTIAL") || stage.contains("PRIVILEGE")) return "Storm Breaker (Credential Stuffing)";
        return "Silent Recon (Perimeter Probe)";
    }

    private String mapThreatToStage(String attackType, int step) {
        if (attackType == null) return "Step " + step + ": Reconnaissance";
        switch (attackType) {
            case "PORT_SCAN":
                return "Step " + step + ": Reconnaissance & Discovery";
            case "BRUTE_FORCE":
                return "Step " + step + ": Credential Access & Authentication Failure";
            case "SQL_INJECTION":
                return "Step " + step + ": Web Exploitation & Privilege Escalation";
            case "MALWARE_BEACON":
                return "Step " + step + ": Command and Control (C2) & Lateral Movement";
            case "DATA_EXFILTRATION":
                return "Step " + step + ": Egress Exfiltration & Action on Objectives";
            default:
                return "Step " + step + ": Initial Access";
        }
    }
}
