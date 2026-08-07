package com.cybersec.sentinel.dto;

import java.io.Serializable;
import java.util.List;

public class CorrelationDTOs {

    public static class CorrelationResponse implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long id;
        private String correlationCode;
        private String clusterName;
        private String clusterType;
        private Double correlationScore;
        private Double confidenceScore;
        private List<Long> relatedThreatIds;
        private String primarySourceIp;
        private String primaryTargetIp;
        private String mitreTechnique;
        private String threatCategory;
        private String recommendedInvestigation;
        private String correlationExplanation;
        private String createdAt;

        public CorrelationResponse() {
        }

        public CorrelationResponse(Long id, String correlationCode, String clusterName, String clusterType,
                                   Double correlationScore, Double confidenceScore, List<Long> relatedThreatIds,
                                   String primarySourceIp, String primaryTargetIp, String mitreTechnique,
                                   String threatCategory, String recommendedInvestigation,
                                   String correlationExplanation, String createdAt) {
            this.id = id;
            this.correlationCode = correlationCode;
            this.clusterName = clusterName;
            this.clusterType = clusterType;
            this.correlationScore = correlationScore;
            this.confidenceScore = confidenceScore;
            this.relatedThreatIds = relatedThreatIds;
            this.primarySourceIp = primarySourceIp;
            this.primaryTargetIp = primaryTargetIp;
            this.mitreTechnique = mitreTechnique;
            this.threatCategory = threatCategory;
            this.recommendedInvestigation = recommendedInvestigation;
            this.correlationExplanation = correlationExplanation;
            this.createdAt = createdAt;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getCorrelationCode() { return correlationCode; }
        public void setCorrelationCode(String correlationCode) { this.correlationCode = correlationCode; }

        public String getClusterName() { return clusterName; }
        public void setClusterName(String clusterName) { this.clusterName = clusterName; }

        public String getClusterType() { return clusterType; }
        public void setClusterType(String clusterType) { this.clusterType = clusterType; }

        public Double getCorrelationScore() { return correlationScore; }
        public void setCorrelationScore(Double correlationScore) { this.correlationScore = correlationScore; }

        public Double getConfidenceScore() { return confidenceScore; }
        public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

        public List<Long> getRelatedThreatIds() { return relatedThreatIds; }
        public void setRelatedThreatIds(List<Long> relatedThreatIds) { this.relatedThreatIds = relatedThreatIds; }

        public String getPrimarySourceIp() { return primarySourceIp; }
        public void setPrimarySourceIp(String primarySourceIp) { this.primarySourceIp = primarySourceIp; }

        public String getPrimaryTargetIp() { return primaryTargetIp; }
        public void setPrimaryTargetIp(String primaryTargetIp) { this.primaryTargetIp = primaryTargetIp; }

        public String getMitreTechnique() { return mitreTechnique; }
        public void setMitreTechnique(String mitreTechnique) { this.mitreTechnique = mitreTechnique; }

        public String getThreatCategory() { return threatCategory; }
        public void setThreatCategory(String threatCategory) { this.threatCategory = threatCategory; }

        public String getRecommendedInvestigation() { return recommendedInvestigation; }
        public void setRecommendedInvestigation(String recommendedInvestigation) { this.recommendedInvestigation = recommendedInvestigation; }

        public String getCorrelationExplanation() { return correlationExplanation; }
        public void setCorrelationExplanation(String correlationExplanation) { this.correlationExplanation = correlationExplanation; }

        public String getCreatedAt() { return createdAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
}
