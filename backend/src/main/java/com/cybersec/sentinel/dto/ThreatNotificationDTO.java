package com.cybersec.sentinel.dto;

import java.io.Serializable;

public class ThreatNotificationDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long threatId;
    private String attackType;
    private String threatName;
    private String severity;
    private Double riskScore;
    private Double confidenceScore;
    private String sourceIp;
    private String destinationIp;
    private String timestamp;
    private String status;
    private String recommendedAction;
    private String threatCategory;
    private String mitreTechnique;
    private String owaspCategory;

    public ThreatNotificationDTO() {
    }

    public ThreatNotificationDTO(Long threatId, String attackType, String threatName, String severity,
                                 Double riskScore, Double confidenceScore, String sourceIp,
                                 String destinationIp, String timestamp, String status,
                                 String recommendedAction, String threatCategory,
                                 String mitreTechnique, String owaspCategory) {
        this.threatId = threatId;
        this.attackType = attackType;
        this.threatName = threatName;
        this.severity = severity;
        this.riskScore = riskScore;
        this.confidenceScore = confidenceScore;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.timestamp = timestamp;
        this.status = status;
        this.recommendedAction = recommendedAction;
        this.threatCategory = threatCategory;
        this.mitreTechnique = mitreTechnique;
        this.owaspCategory = owaspCategory;
    }

    public Long getThreatId() {
        return threatId;
    }

    public void setThreatId(Long threatId) {
        this.threatId = threatId;
    }

    public String getAttackType() {
        return attackType;
    }

    public void setAttackType(String attackType) {
        this.attackType = attackType;
    }

    public String getThreatName() {
        return threatName;
    }

    public void setThreatName(String threatName) {
        this.threatName = threatName;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public Double getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(Double riskScore) {
        this.riskScore = riskScore;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getDestinationIp() {
        return destinationIp;
    }

    public void setDestinationIp(String destinationIp) {
        this.destinationIp = destinationIp;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRecommendedAction() {
        return recommendedAction;
    }

    public void setRecommendedAction(String recommendedAction) {
        this.recommendedAction = recommendedAction;
    }

    public String getThreatCategory() {
        return threatCategory;
    }

    public void setThreatCategory(String threatCategory) {
        this.threatCategory = threatCategory;
    }

    public String getMitreTechnique() {
        return mitreTechnique;
    }

    public void setMitreTechnique(String mitreTechnique) {
        this.mitreTechnique = mitreTechnique;
    }

    public String getOwaspCategory() {
        return owaspCategory;
    }

    public void setOwaspCategory(String owaspCategory) {
        this.owaspCategory = owaspCategory;
    }
}
