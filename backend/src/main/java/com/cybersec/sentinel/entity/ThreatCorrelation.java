package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "threat_correlations")
public class ThreatCorrelation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String correlationCode;

    @Column(nullable = false)
    private String clusterName;

    @Column(nullable = false)
    private String clusterType; // e.g. IP_MATCH, MITRE_TECHNIQUE_MATCH, TEMPORAL_BURST, USER_DEVICE_CLUSTER

    private Double correlationScore;
    private Double confidenceScore;

    @Column(columnDefinition = "TEXT")
    private String relatedThreatIdsJson;

    private String primarySourceIp;
    private String primaryTargetIp;
    private String mitreTechnique;
    private String threatCategory;

    @Column(columnDefinition = "TEXT")
    private String recommendedInvestigation;

    @Column(columnDefinition = "TEXT")
    private String correlationExplanation;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ThreatCorrelation() {
    }

    public ThreatCorrelation(Long id, String correlationCode, String clusterName, String clusterType,
                             Double correlationScore, Double confidenceScore, String relatedThreatIdsJson,
                             String primarySourceIp, String primaryTargetIp, String mitreTechnique,
                             String threatCategory, String recommendedInvestigation,
                             String correlationExplanation, LocalDateTime createdAt) {
        this.id = id;
        this.correlationCode = correlationCode;
        this.clusterName = clusterName;
        this.clusterType = clusterType;
        this.correlationScore = correlationScore;
        this.confidenceScore = confidenceScore;
        this.relatedThreatIdsJson = relatedThreatIdsJson;
        this.primarySourceIp = primarySourceIp;
        this.primaryTargetIp = primaryTargetIp;
        this.mitreTechnique = mitreTechnique;
        this.threatCategory = threatCategory;
        this.recommendedInvestigation = recommendedInvestigation;
        this.correlationExplanation = correlationExplanation;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCorrelationCode() {
        return correlationCode;
    }

    public void setCorrelationCode(String correlationCode) {
        this.correlationCode = correlationCode;
    }

    public String getClusterName() {
        return clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public String getClusterType() {
        return clusterType;
    }

    public void setClusterType(String clusterType) {
        this.clusterType = clusterType;
    }

    public Double getCorrelationScore() {
        return correlationScore;
    }

    public void setCorrelationScore(Double correlationScore) {
        this.correlationScore = correlationScore;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getRelatedThreatIdsJson() {
        return relatedThreatIdsJson;
    }

    public void setRelatedThreatIdsJson(String relatedThreatIdsJson) {
        this.relatedThreatIdsJson = relatedThreatIdsJson;
    }

    public String getPrimarySourceIp() {
        return primarySourceIp;
    }

    public void setPrimarySourceIp(String primarySourceIp) {
        this.primarySourceIp = primarySourceIp;
    }

    public String getPrimaryTargetIp() {
        return primaryTargetIp;
    }

    public void setPrimaryTargetIp(String primaryTargetIp) {
        this.primaryTargetIp = primaryTargetIp;
    }

    public String getMitreTechnique() {
        return mitreTechnique;
    }

    public void setMitreTechnique(String mitreTechnique) {
        this.mitreTechnique = mitreTechnique;
    }

    public String getThreatCategory() {
        return threatCategory;
    }

    public void setThreatCategory(String threatCategory) {
        this.threatCategory = threatCategory;
    }

    public String getRecommendedInvestigation() {
        return recommendedInvestigation;
    }

    public void setRecommendedInvestigation(String recommendedInvestigation) {
        this.recommendedInvestigation = recommendedInvestigation;
    }

    public String getCorrelationExplanation() {
        return correlationExplanation;
    }

    public void setCorrelationExplanation(String correlationExplanation) {
        this.correlationExplanation = correlationExplanation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
