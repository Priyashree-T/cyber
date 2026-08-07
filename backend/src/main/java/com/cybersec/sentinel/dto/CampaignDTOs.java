package com.cybersec.sentinel.dto;

import java.io.Serializable;
import java.util.List;

public class CampaignDTOs {

    public static class AttackGraphNode implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long threatId;
        private String stageName;
        private String attackType;
        private String sourceIp;
        private String targetIp;
        private Double riskScore;
        private String timestamp;

        public AttackGraphNode() {}

        public AttackGraphNode(Long threatId, String stageName, String attackType, String sourceIp,
                               String targetIp, Double riskScore, String timestamp) {
            this.threatId = threatId;
            this.stageName = stageName;
            this.attackType = attackType;
            this.sourceIp = sourceIp;
            this.targetIp = targetIp;
            this.riskScore = riskScore;
            this.timestamp = timestamp;
        }

        public Long getThreatId() { return threatId; }
        public void setThreatId(Long threatId) { this.threatId = threatId; }

        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }

        public String getAttackType() { return attackType; }
        public void setAttackType(String attackType) { this.attackType = attackType; }

        public String getSourceIp() { return sourceIp; }
        public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }

        public String getTargetIp() { return targetIp; }
        public void setTargetIp(String targetIp) { this.targetIp = targetIp; }

        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double riskScore) { this.riskScore = riskScore; }

        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }

    public static class CampaignResponse implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long id;
        private String campaignCode;
        private String name;
        private String stage;
        private String severity;
        private Double riskScore;
        private Double confidenceScore;
        private String likelyNextAttack;
        private Double estimatedSuccessProbability;
        private String aiReasoning;
        private String targetSystems;
        private Integer threatCount;
        private String status;
        private String createdAt;
        private List<AttackGraphNode> attackGraph;

        public CampaignResponse() {}

        public CampaignResponse(Long id, String campaignCode, String name, String stage, String severity,
                                Double riskScore, Double confidenceScore, String likelyNextAttack,
                                Double estimatedSuccessProbability, String aiReasoning, String targetSystems,
                                Integer threatCount, String status, String createdAt, List<AttackGraphNode> attackGraph) {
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
            this.attackGraph = attackGraph;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getCampaignCode() { return campaignCode; }
        public void setCampaignCode(String campaignCode) { this.campaignCode = campaignCode; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getStage() { return stage; }
        public void setStage(String stage) { this.stage = stage; }

        public String getSeverity() { return severity; }
        public void setSeverity(String severity) { this.severity = severity; }

        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double riskScore) { this.riskScore = riskScore; }

        public Double getConfidenceScore() { return confidenceScore; }
        public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

        public String getLikelyNextAttack() { return likelyNextAttack; }
        public void setLikelyNextAttack(String likelyNextAttack) { this.likelyNextAttack = likelyNextAttack; }

        public Double getEstimatedSuccessProbability() { return estimatedSuccessProbability; }
        public void setEstimatedSuccessProbability(Double estimatedSuccessProbability) { this.estimatedSuccessProbability = estimatedSuccessProbability; }

        public String getAiReasoning() { return aiReasoning; }
        public void setAiReasoning(String aiReasoning) { this.aiReasoning = aiReasoning; }

        public String getTargetSystems() { return targetSystems; }
        public void setTargetSystems(String targetSystems) { this.targetSystems = targetSystems; }

        public Integer getThreatCount() { return threatCount; }
        public void setThreatCount(Integer threatCount) { this.threatCount = threatCount; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getCreatedAt() { return createdAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

        public List<AttackGraphNode> getAttackGraph() { return attackGraph; }
        public void setAttackGraph(List<AttackGraphNode> attackGraph) { this.attackGraph = attackGraph; }
    }
}
