package com.cybersec.sentinel.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

public class AnalyticsDTOs {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MonthlyAttackStats {
        private String month;
        private long totalAttacks;
        private long criticalCount;
        private long highCount;
        private long mediumCount;
        private long lowCount;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class HeatmapCell {
        private String dayOfWeek; // Mon, Tue, Wed, Thu, Fri, Sat, Sun
        private int hourOfDay; // 0 to 23
        private long intensity;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ExtendedAnalyticsResponse {
        private List<MonthlyAttackStats> monthlyAttacks;
        private List<HeatmapCell> threatHeatmap;
        private Map<String, Long> threatDistributionByCountry;
        private Map<String, Long> attackTrendsByProtocol;
        private double averageResponseTimeMinutes;
    }
}
