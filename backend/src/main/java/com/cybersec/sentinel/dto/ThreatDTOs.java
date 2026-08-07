package com.cybersec.sentinel.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

public class ThreatDTOs {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SimulationRequest {
        private Double packetSize;
        private Double requestRate;
        private Integer failedLoginsCount;
        private Double payloadEntropy;
        private Integer uniquePortsAccessed;
        private Integer sqliKeywordMatches;
        private Integer unknownUserAgent;
        private String sourceIp;
        private String rawPayload;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AIResponseDTO {
        private String classification;
        private String attackType;
        private String severity;
        private Double confidence;
        private Double riskScore;
        private Boolean isAnomaly;
        private Double anomalyScore;
        private String explanation;
        private List<String> recommendedMitigations;
        private String processedAt;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DashboardStatsDTO {
        private long totalThreats;
        private long todayThreats;
        private long criticalThreats;
        private long openIncidents;
        private long activeBlockedIPs;
        private double overallRiskGauge;
        private Map<String, Long> attackCategories;
        private Map<String, Long> severityBreakdown;
        private List<Map<String, Object>> recentAlerts;
        private List<Map<String, Object>> threatTimeline;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class IncidentRequest {
        private String title;
        private String description;
        private String severity;
        private String status;
        private String assignedTo;
        private String mitigationSteps;
        private Long threatId;
    }
}
