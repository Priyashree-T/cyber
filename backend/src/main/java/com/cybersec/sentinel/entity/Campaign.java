package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "campaigns")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String campaignCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String stage; // e.g. INITIAL_ACCESS, LATERAL_MOVEMENT, EXFILTRATION, RANSOMWARE

    @Column(nullable = false)
    private String severity; // LOW, MEDIUM, HIGH, CRITICAL

    private Double riskScore;
    private Double confidenceScore;
    private String likelyNextAttack;
    private Double estimatedSuccessProbability;

    @Column(columnDefinition = "TEXT")
    private String aiReasoning;

    private String targetSystems;
    private Integer threatCount;
    private String status; // ACTIVE, CONTAINED, RESOLVED

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public Campaign() {
    }

    public Campaign(Long id, String campaignCode, String name, String stage, String severity,
                    Double riskScore, Double confidenceScore, String likelyNextAttack,
                    Double estimatedSuccessProbability, String aiReasoning, String targetSystems,
                    Integer threatCount, String status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.campaignCode = campaignCode;
        this.name = name;
        this.stage = stage;
        this.severity = severity;
        this.riskScore = riskScore;
        this.confidenceScore = confidenceScore;
        this.likelyNextAttack = likelyNextAttack;
        this.estimatedSuccessProbability = estimatedSuccessProbability;
        this.aiReasoning = aiReasoning;
        this.targetSystems = targetSystems;
        this.threatCount = threatCount;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.updatedAt == null) {
            this.updatedAt = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCampaignCode() {
        return campaignCode;
    }

    public void setCampaignCode(String campaignCode) {
        this.campaignCode = campaignCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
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

    public String getLikelyNextAttack() {
        return likelyNextAttack;
    }

    public void setLikelyNextAttack(String likelyNextAttack) {
        this.likelyNextAttack = likelyNextAttack;
    }

    public Double getEstimatedSuccessProbability() {
        return estimatedSuccessProbability;
    }

    public void setEstimatedSuccessProbability(Double estimatedSuccessProbability) {
        this.estimatedSuccessProbability = estimatedSuccessProbability;
    }

    public String getAiReasoning() {
        return aiReasoning;
    }

    public void setAiReasoning(String aiReasoning) {
        this.aiReasoning = aiReasoning;
    }

    public String getTargetSystems() {
        return targetSystems;
    }

    public void setTargetSystems(String targetSystems) {
        this.targetSystems = targetSystems;
    }

    public Integer getThreatCount() {
        return threatCount;
    }

    public void setThreatCount(Integer threatCount) {
        this.threatCount = threatCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
