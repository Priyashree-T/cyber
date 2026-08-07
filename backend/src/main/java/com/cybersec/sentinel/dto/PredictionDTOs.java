package com.cybersec.sentinel.dto;

import lombok.*;
import java.util.List;

public class PredictionDTOs {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FuturePredictionResponse {
        private String classification; // NORMAL, SUSPICIOUS, CRITICAL
        private String currentAttackType;
        private String predictedNextAttackType;
        private String futureRiskTrend; // INCREASING, STABLE, DECREASING
        private Double estimatedTimeToNextAttackHours;
        private Double confidence;
        private Double riskScore;
        private String explanation;
        private List<String> recommendedCountermeasures;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PredictionSummary {
        private long totalPredictions;
        private long normalCount;
        private long suspiciousCount;
        private long criticalCount;
        private double averageConfidence;
        private List<FuturePredictionResponse> recentForecasts;
    }
}
