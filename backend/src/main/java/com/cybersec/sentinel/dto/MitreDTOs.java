package com.cybersec.sentinel.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

public class MitreDTOs {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MitreMappingResponse {
        private String attackType;
        private String tacticId;
        private String tacticName;
        private String techniqueId;
        private String techniqueName;
        private String killChainPhase;
        private String description;
        private String mitigationGuide;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TacticMatrixResponse {
        private String tacticId;
        private String tacticName;
        private int techniqueCount;
        private List<MitreMappingResponse> techniques;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ExplainableThreatDetail {
        private Long threatId;
        private String sourceIp;
        private String attackType;
        private String severity;
        private Double riskScore;
        private Double confidenceScore;
        private Boolean isAnomaly;
        private String aiExplanation;
        private List<String> recommendedMitigations;
        private MitreMappingResponse mitreMapping;
        private Map<String, Double> featureImportanceScores;
        private String timestamp;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TimelineEntryDTO {
        private Long threatId;
        private String sourceIp;
        private String attackType;
        private String severity;
        private Double riskScore;
        private String timestamp;
        private String status;
        private String summary;
    }
}
