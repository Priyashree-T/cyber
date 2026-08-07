package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.PredictionDTOs.FuturePredictionResponse;
import com.cybersec.sentinel.dto.PredictionDTOs.PredictionSummary;
import com.cybersec.sentinel.entity.Prediction;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.PredictionRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PredictionEngineService {

    private final PredictionRepository predictionRepository;
    private final ThreatRepository threatRepository;

    public PredictionEngineService(PredictionRepository predictionRepository,
                                   ThreatRepository threatRepository) {
        this.predictionRepository = predictionRepository;
        this.threatRepository = threatRepository;
    }

    public FuturePredictionResponse forecastFutureAttack(Long threatId) {
        Threat threat = threatRepository.findById(threatId)
                .orElseThrow(() -> new RuntimeException("Threat not found: " + threatId));

        Optional<Prediction> predOpt = predictionRepository.findByThreatId(threatId);
        
        String classification = predOpt.map(Prediction::getClassification).orElse("SUSPICIOUS");
        double confidence = predOpt.map(Prediction::getConfidence).orElse(92.0);
        double riskScore = threat.getRiskScore() != null ? threat.getRiskScore() : 75.0;

        // Future Threat Forecasting Engine Logic
        String currentAttack = threat.getAttackType();
        String nextAttack = predictNextSequenceAttack(currentAttack);
        String trend = riskScore > 80.0 ? "INCREASING" : (riskScore > 50.0 ? "STABLE" : "DECREASING");
        double estHours = Math.max(0.5, (100.0 - riskScore) / 15.0);

        List<String> countermeasures = generateCountermeasures(nextAttack);

        return FuturePredictionResponse.builder()
                .classification(classification)
                .currentAttackType(currentAttack)
                .predictedNextAttackType(nextAttack)
                .futureRiskTrend(trend)
                .estimatedTimeToNextAttackHours(Math.round(estHours * 10.0) / 10.0)
                .confidence(confidence)
                .riskScore(riskScore)
                .explanation("AI Forecasting Engine predicts follow-up " + nextAttack + " based on kill-chain progression from " + currentAttack + ".")
                .recommendedCountermeasures(countermeasures)
                .build();
    }

    public PredictionSummary getPredictionSummary() {
        List<Prediction> predictions = predictionRepository.findAll();
        long total = predictions.size();
        long normal = predictions.stream().filter(p -> "NORMAL".equalsIgnoreCase(p.getClassification())).count();
        long suspicious = predictions.stream().filter(p -> "SUSPICIOUS".equalsIgnoreCase(p.getClassification())).count();
        long critical = predictions.stream().filter(p -> "CRITICAL".equalsIgnoreCase(p.getClassification())).count();

        double avgConf = predictions.stream()
                .mapToDouble(p -> p.getConfidence() != null ? p.getConfidence() : 90.0)
                .average().orElse(93.5);

        List<Threat> topThreats = threatRepository.findTop20ByOrderByTimestampDesc();
        List<FuturePredictionResponse> forecasts = topThreats.stream()
                .map(t -> forecastFutureAttack(t.getId()))
                .collect(Collectors.toList());

        return PredictionSummary.builder()
                .totalPredictions(total)
                .normalCount(normal)
                .suspiciousCount(suspicious)
                .criticalCount(critical)
                .averageConfidence(Math.round(avgConf * 10.0) / 10.0)
                .recentForecasts(forecasts)
                .build();
    }

    private String predictNextSequenceAttack(String currentAttack) {
        switch (currentAttack) {
            case "PORT_SCAN":
                return "SQL_INJECTION"; // Reconnaissance leads to Web Exploitation
            case "SQL_INJECTION":
                return "DATA_EXFILTRATION"; // Web Exploitation leads to Exfiltration
            case "BRUTE_FORCE":
                return "MALWARE_BEACON"; // Account Access leads to Persistence C2
            case "MALWARE_BEACON":
                return "DATA_EXFILTRATION";
            default:
                return "BRUTE_FORCE";
        }
    }

    private List<String> generateCountermeasures(String nextAttack) {
        switch (nextAttack) {
            case "DATA_EXFILTRATION":
                return List.of(
                        "Enforce strict egress firewall socket throttling",
                        "Enable Data Loss Prevention (DLP) packet inspection",
                        "Rotate database API credentials"
                );
            case "SQL_INJECTION":
                return List.of(
                        "Deploy Web Application Firewall (WAF) rule #942100",
                        "Enable automated query parameter sanitization"
                );
            default:
                return List.of(
                        "Enforce MFA challenge on administrative endpoints",
                        "Isolate suspect subnets"
                );
        }
    }
}
