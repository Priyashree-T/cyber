package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatDTOs.AIResponseDTO;
import com.cybersec.sentinel.dto.ThreatDTOs.SimulationRequest;
import com.cybersec.sentinel.entity.*;
import com.cybersec.sentinel.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ThreatDetectionService {

    @Autowired
    private AIIntegrationService aiService;

    @Autowired
    private ThreatRepository threatRepository;

    @Autowired
    private ThreatLogRepository threatLogRepository;

    @Autowired
    private PredictionRepository predictionRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private ThreatNotificationPublisher notificationPublisher;

    private final ObjectMapper mapper = new ObjectMapper();

    @Transactional
    public Threat analyzeAndStoreThreat(SimulationRequest request, String currentUser) {
        AIResponseDTO aiRes = aiService.analyzeThreat(request);

        String sourceIp = request.getSourceIp() != null ? request.getSourceIp() : "192.168.1." + (int)(Math.random() * 200 + 10);
        
        // 1. Create Threat Record
        Threat threat = Threat.builder()
                .sourceIp(sourceIp)
                .targetIp("10.0.4.15") // Gateway server IP
                .attackType(aiRes.getAttackType())
                .severity(aiRes.getSeverity())
                .riskScore(aiRes.getRiskScore())
                .confidenceScore(aiRes.getConfidence())
                .status("DETECTED")
                .rawPayload(request.getRawPayload())
                .aiExplanation(aiRes.getExplanation())
                .originCountry("US")
                .timestamp(LocalDateTime.now())
                .build();

        threat = threatRepository.save(threat);

        // 2. Create Threat Log
        ThreatLog threatLog = ThreatLog.builder()
                .threatId(threat.getId())
                .logType(aiRes.getAttackType().contains("SQL") ? "HTTP_REQUEST" : "NETWORK")
                .payload(request.getRawPayload())
                .sourceIp(sourceIp)
                .originCountry("US")
                .portAccessed(request.getUniquePortsAccessed())
                .payloadEntropy(request.getPayloadEntropy())
                .failedAttempts(request.getFailedLoginsCount())
                .timestamp(LocalDateTime.now())
                .build();
        threatLogRepository.save(threatLog);

        // 3. Save AI Prediction metadata
        try {
            Prediction prediction = Prediction.builder()
                    .threatId(threat.getId())
                    .classification(aiRes.getClassification())
                    .attackType(aiRes.getAttackType())
                    .confidence(aiRes.getConfidence())
                    .riskScore(aiRes.getRiskScore())
                    .isAnomaly(aiRes.getIsAnomaly())
                    .anomalyScore(aiRes.getAnomalyScore())
                    .explanation(aiRes.getExplanation())
                    .mitigationsJson(mapper.writeValueAsString(aiRes.getRecommendedMitigations()))
                    .evaluatedAt(LocalDateTime.now())
                    .build();
            predictionRepository.save(prediction);
        } catch (Exception e) {
            // Ignore JSON serialization exception
        }

        // 4. Generate Alert if SUSPICIOUS or CRITICAL
        if (!"NORMAL".equals(aiRes.getClassification())) {
            Alert alert = Alert.builder()
                    .title("AI Detected Threat: " + aiRes.getAttackType())
                    .description(aiRes.getExplanation())
                    .threatLevel(aiRes.getSeverity())
                    .sourceIp(sourceIp)
                    .acknowledged(false)
                    .associatedThreatId(threat.getId())
                    .createdAt(LocalDateTime.now())
                    .build();
            alertRepository.save(alert);
        }

        // 5. Auto-create Incident if CRITICAL
        if ("CRITICAL".equals(aiRes.getSeverity())) {
            String incidentCode = "INC-" + System.currentTimeMillis() % 100000;
            Incident incident = Incident.builder()
                    .incidentCode(incidentCode)
                    .title("CRITICAL: " + aiRes.getAttackType() + " Attack from " + sourceIp)
                    .description("Automated Incident triggered by AI engine. Risk score: " + aiRes.getRiskScore() + ". " + aiRes.getExplanation())
                    .severity("CRITICAL")
                    .status("OPEN")
                    .assignedTo("Unassigned")
                    .threatId(threat.getId())
                    .mitigationSteps(aiRes.getRecommendedMitigations() != null ? String.join("; ", aiRes.getRecommendedMitigations()) : "Quarantine IP")
                    .createdAt(LocalDateTime.now())
                    .build();
            incidentRepository.save(incident);
        }

        // 6. Record Audit Log
        AuditLog audit = AuditLog.builder()
                .username(currentUser != null ? currentUser : "SYSTEM")
                .action("SIMULATE_THREAT_ANALYSIS")
                .resource("ThreatId#" + threat.getId())
                .clientIp(sourceIp)
                .status("SUCCESS")
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(audit);

        // 7. Publish Real-Time WebSocket Threat Notification (Feature 1)
        try {
            String mitigationStr = aiRes.getRecommendedMitigations() != null && !aiRes.getRecommendedMitigations().isEmpty()
                    ? aiRes.getRecommendedMitigations().get(0)
                    : "Investigate Source IP telemetry";
            notificationPublisher.publishFromThreat(threat, null, null, mitigationStr);
        } catch (Exception e) {
            // Ignore notification failure to keep threat store atomic
        }

        return threat;
    }

    public List<Threat> getAllThreats() {
        return threatRepository.findTop20ByOrderByTimestampDesc();
    }
}
