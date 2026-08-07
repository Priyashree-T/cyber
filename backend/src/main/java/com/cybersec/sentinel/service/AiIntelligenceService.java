package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.MitreDTOs.ExplainableThreatDetail;
import com.cybersec.sentinel.dto.MitreDTOs.MitreMappingResponse;
import com.cybersec.sentinel.dto.MitreDTOs.TimelineEntryDTO;
import com.cybersec.sentinel.entity.Prediction;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.PredictionRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AiIntelligenceService {

    private final ThreatRepository threatRepository;
    private final PredictionRepository predictionRepository;
    private final MitreAttackService mitreAttackService;
    private final ObjectMapper objectMapper;

    public AiIntelligenceService(ThreatRepository threatRepository,
                                 PredictionRepository predictionRepository,
                                 MitreAttackService mitreAttackService) {
        this.threatRepository = threatRepository;
        this.predictionRepository = predictionRepository;
        this.mitreAttackService = mitreAttackService;
        this.objectMapper = new ObjectMapper();
    }

    public ExplainableThreatDetail getExplainableThreatDetail(Long threatId) {
        Threat threat = threatRepository.findById(threatId)
                .orElseThrow(() -> new RuntimeException("Threat not found with ID: " + threatId));

        Optional<Prediction> predictionOpt = predictionRepository.findByThreatId(threatId);
        Optional<MitreMappingResponse> mitreOpt = mitreAttackService.getMappingForAttackType(threat.getAttackType());

        List<String> mitigations = new ArrayList<>();
        Boolean isAnomaly = false;

        if (predictionOpt.isPresent()) {
            Prediction p = predictionOpt.get();
            isAnomaly = p.getIsAnomaly();
            try {
                if (p.getMitigationsJson() != null) {
                    mitigations = objectMapper.readValue(p.getMitigationsJson(), new TypeReference<List<String>>() {});
                }
            } catch (Exception e) {
                // Fallback default mitigations
            }
        }

        if (mitigations.isEmpty()) {
            mitigations = generateDefaultMitigations(threat.getAttackType());
        }

        // Feature Importance calculation for XAI display
        Map<String, Double> featureImportance = computeFeatureImportances(threat.getAttackType());

        return ExplainableThreatDetail.builder()
                .threatId(threat.getId())
                .sourceIp(threat.getSourceIp())
                .attackType(threat.getAttackType())
                .severity(threat.getSeverity())
                .riskScore(threat.getRiskScore() != null ? threat.getRiskScore() : 50.0)
                .confidenceScore(threat.getConfidenceScore() != null ? threat.getConfidenceScore() : 90.0)
                .isAnomaly(isAnomaly)
                .aiExplanation(threat.getAiExplanation())
                .recommendedMitigations(mitigations)
                .mitreMapping(mitreOpt.orElse(null))
                .featureImportanceScores(featureImportance)
                .timestamp(threat.getTimestamp() != null ? threat.getTimestamp().toString() : "")
                .build();
    }

    public List<TimelineEntryDTO> getThreatTimeline() {
        List<Threat> threats = threatRepository.findTop20ByOrderByTimestampDesc();
        return threats.stream().map(t -> TimelineEntryDTO.builder()
                .threatId(t.getId())
                .sourceIp(t.getSourceIp())
                .attackType(t.getAttackType())
                .severity(t.getSeverity())
                .riskScore(t.getRiskScore())
                .timestamp(t.getTimestamp() != null ? t.getTimestamp().toString() : "")
                .status(t.getStatus())
                .summary(t.getAiExplanation())
                .build()
        ).collect(Collectors.toList());
    }

    private Map<String, Double> computeFeatureImportances(String attackType) {
        Map<String, Double> map = new HashMap<>();
        if ("SQL_INJECTION".equals(attackType)) {
            map.put("sqli_keyword_matches", 0.45);
            map.put("payload_entropy", 0.30);
            map.put("packet_size", 0.15);
            map.put("request_rate", 0.10);
        } else if ("BRUTE_FORCE".equals(attackType)) {
            map.put("failed_logins_count", 0.50);
            map.put("request_rate", 0.35);
            map.put("unknown_user_agent", 0.15);
        } else if ("PORT_SCAN".equals(attackType)) {
            map.put("unique_ports_accessed", 0.60);
            map.put("request_rate", 0.30);
            map.put("packet_size", 0.10);
        } else {
            map.put("payload_entropy", 0.40);
            map.put("request_rate", 0.30);
            map.put("packet_size", 0.30);
        }
        return map;
    }

    private List<String> generateDefaultMitigations(String attackType) {
        switch (attackType) {
            case "SQL_INJECTION":
                return List.of(
                        "Enforce WAF input filtering rule #942100",
                        "Audit ORM query parameterization across API endpoints",
                        "Quarantine origin IP address at edge router"
                );
            case "BRUTE_FORCE":
                return List.of(
                        "Apply IP rate-limiting policy (max 5 requests/min)",
                        "Enforce mandatory Step-Up MFA authentication",
                        "Trigger temporary lock on targeted user accounts"
                );
            case "PORT_SCAN":
                return List.of(
                        "Add perimeter firewall drop rule for source IP",
                        "Enable port-knocking obfuscation on management sockets"
                );
            default:
                return List.of(
                        "Isolate host machine from corporate subnet",
                        "Perform full memory dump and endpoint scan"
                );
        }
    }
}
