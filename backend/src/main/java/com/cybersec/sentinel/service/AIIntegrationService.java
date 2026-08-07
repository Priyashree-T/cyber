package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatDTOs.AIResponseDTO;
import com.cybersec.sentinel.dto.ThreatDTOs.SimulationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class AIIntegrationService {

    private static final Logger logger = LoggerFactory.getLogger(AIIntegrationService.class);

    @Value("${ai.service.url:http://localhost:5000/api/v1/predict}")
    private String aiServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public AIResponseDTO analyzeThreat(SimulationRequest request) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<SimulationRequest> entity = new HttpEntity<>(request, headers);

            ResponseEntity<AIResponseDTO> response = restTemplate.postForEntity(aiServiceUrl, entity, AIResponseDTO.class);
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                logger.info("Successfully received prediction from Python AI Service.");
                return response.getBody();
            }
        } catch (Exception e) {
            logger.warn("Python AI Service unavailable at {}. Executing Fallback AI Engine: {}", aiServiceUrl, e.getMessage());
        }

        // Fallback Heuristic AI Engine
        return executeFallbackAIEngine(request);
    }

    private AIResponseDTO executeFallbackAIEngine(SimulationRequest req) {
        double pktSz = req.getPacketSize() != null ? req.getPacketSize() : 500;
        double reqRate = req.getRequestRate() != null ? req.getRequestRate() : 2.0;
        int failedLogins = req.getFailedLoginsCount() != null ? req.getFailedLoginsCount() : 0;
        double entropy = req.getPayloadEntropy() != null ? req.getPayloadEntropy() : 3.5;
        int ports = req.getUniquePortsAccessed() != null ? req.getUniquePortsAccessed() : 1;
        int sqli = req.getSqliKeywordMatches() != null ? req.getSqliKeywordMatches() : 0;
        int ua = req.getUnknownUserAgent() != null ? req.getUnknownUserAgent() : 0;

        String classification = "NORMAL";
        String attackType = "BENIGN_TRAFFIC";
        String severity = "LOW";
        double confidence = 95.0;
        double riskScore = 15.0;
        boolean isAnomaly = false;
        String exp = "Traffic baseline within standard parameters.";
        List<String> mitigations = new ArrayList<>(List.of("Routine network log archiving"));

        if (sqli > 0 || (req.getRawPayload() != null && req.getRawPayload().toUpperCase().contains("SELECT"))) {
            classification = "CRITICAL";
            attackType = "SQL_INJECTION";
            severity = "CRITICAL";
            confidence = 98.5;
            riskScore = 92.0;
            isAnomaly = true;
            exp = "High-risk SQL Injection syntax pattern detected in HTTP request payload with entropy score " + String.format("%.2f", entropy) + ".";
            mitigations = List.of(
                    "Block origin IP at Web Application Firewall (WAF)",
                    "Audit database prepared statement sanitization",
                    "Invalidate user session tokens"
            );
        } else if (failedLogins >= 5 || reqRate > 30) {
            classification = "SUSPICIOUS";
            attackType = "BRUTE_FORCE";
            severity = "HIGH";
            confidence = 91.2;
            riskScore = 78.4;
            isAnomaly = true;
            exp = "Excessive authentication failures (" + failedLogins + " attempts) detected at elevated request rate.";
            mitigations = List.of(
                    "Enforce rate limit throttling on auth endpoints",
                    "Trigger MFA challenge requirement",
                    "Apply temporary IP quarantine"
            );
        } else if (ports > 10) {
            classification = "SUSPICIOUS";
            attackType = "PORT_SCAN";
            severity = "MEDIUM";
            confidence = 89.0;
            riskScore = 65.0;
            isAnomaly = true;
            exp = "Reconnaissance port scan targeting " + ports + " unique ports.";
            mitigations = List.of(
                    "Blacklist source IP on perimeter firewall",
                    "Hide passive ports with port knocking rules"
            );
        } else if (entropy > 6.5) {
            classification = "CRITICAL";
            attackType = "MALWARE_BEACON";
            severity = "CRITICAL";
            confidence = 94.0;
            riskScore = 88.0;
            isAnomaly = true;
            exp = "Encrypted high-entropy beaconing traffic detected indicative of C2 communication.";
            mitigations = List.of(
                    "Isolate target host from internal network",
                    "Execute endpoint EDR memory diagnostic"
            );
        }

        return AIResponseDTO.builder()
                .classification(classification)
                .attackType(attackType)
                .severity(severity)
                .confidence(confidence)
                .riskScore(riskScore)
                .isAnomaly(isAnomaly)
                .anomalyScore(isAnomaly ? -0.35 : 0.42)
                .explanation(exp)
                .recommendedMitigations(mitigations)
                .processedAt(Instant.now().toString())
                .build();
    }
}
