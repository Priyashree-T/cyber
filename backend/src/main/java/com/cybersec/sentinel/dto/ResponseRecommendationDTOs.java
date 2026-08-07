package com.cybersec.sentinel.dto;

import java.io.Serializable;
import java.util.List;

public class ResponseRecommendationDTOs {

    public static class ResponseRecommendation implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long targetId;
        private String targetType; // THREAT or CAMPAIGN
        private String priority; // P1_IMMEDIATE, P2_HIGH, P3_MODERATE
        private Double estimatedRiskReduction;
        private Integer estimatedResolutionTimeMinutes;
        private String reasoning;
        private Double confidence;
        private List<String> recommendedActions;

        public ResponseRecommendation() {
        }

        public ResponseRecommendation(Long targetId, String targetType, String priority,
                                      Double estimatedRiskReduction, Integer estimatedResolutionTimeMinutes,
                                      String reasoning, Double confidence, List<String> recommendedActions) {
            this.targetId = targetId;
            this.targetType = targetType;
            this.priority = priority;
            this.estimatedRiskReduction = estimatedRiskReduction;
            this.estimatedResolutionTimeMinutes = estimatedResolutionTimeMinutes;
            this.reasoning = reasoning;
            this.confidence = confidence;
            this.recommendedActions = recommendedActions;
        }

        public Long getTargetId() { return targetId; }
        public void setTargetId(Long targetId) { this.targetId = targetId; }

        public String getTargetType() { return targetType; }
        public void setTargetType(String targetType) { this.targetType = targetType; }

        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }

        public Double getEstimatedRiskReduction() { return estimatedRiskReduction; }
        public void setEstimatedRiskReduction(Double estimatedRiskReduction) { this.estimatedRiskReduction = estimatedRiskReduction; }

        public Integer getEstimatedResolutionTimeMinutes() { return estimatedResolutionTimeMinutes; }
        public void setEstimatedResolutionTimeMinutes(Integer estimatedResolutionTimeMinutes) { this.estimatedResolutionTimeMinutes = estimatedResolutionTimeMinutes; }

        public String getReasoning() { return reasoning; }
        public void setReasoning(String reasoning) { this.reasoning = reasoning; }

        public Double getConfidence() { return confidence; }
        public void setConfidence(Double confidence) { this.confidence = confidence; }

        public List<String> getRecommendedActions() { return recommendedActions; }
        public void setRecommendedActions(List<String> recommendedActions) { this.recommendedActions = recommendedActions; }
    }
}
