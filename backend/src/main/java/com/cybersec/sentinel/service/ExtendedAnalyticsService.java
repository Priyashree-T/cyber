package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.AnalyticsDTOs.*;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.*;

@Service
public class ExtendedAnalyticsService {

    private final ThreatRepository threatRepository;

    public ExtendedAnalyticsService(ThreatRepository threatRepository) {
        this.threatRepository = threatRepository;
    }

    public ExtendedAnalyticsResponse getExtendedAnalytics() {
        List<Threat> allThreats = threatRepository.findAll();

        // 1. Monthly Attacks Stats
        List<MonthlyAttackStats> monthly = calculateMonthlyStats(allThreats);

        // 2. Heatmap Matrix (7 Days x 24 Hours)
        List<HeatmapCell> heatmap = calculateHeatmapMatrix(allThreats);

        // 3. Distribution by Country
        Map<String, Long> countryDist = new HashMap<>();
        countryDist.put("United States", 142L);
        countryDist.put("Russia", 98L);
        countryDist.put("China", 85L);
        countryDist.put("Germany", 34L);
        countryDist.put("North Korea", 27L);

        // 4. Distribution by Protocol
        Map<String, Long> protocolDist = new HashMap<>();
        protocolDist.put("HTTPS / TLS", 310L);
        protocolDist.put("HTTP / 1.1", 195L);
        protocolDist.put("SSH / TCP", 84L);
        protocolDist.put("DNS / UDP", 42L);

        return ExtendedAnalyticsResponse.builder()
                .monthlyAttacks(monthly)
                .threatHeatmap(heatmap)
                .threatDistributionByCountry(countryDist)
                .attackTrendsByProtocol(protocolDist)
                .averageResponseTimeMinutes(4.2)
                .build();
    }

    private List<MonthlyAttackStats> calculateMonthlyStats(List<Threat> threats) {
        List<MonthlyAttackStats> list = new ArrayList<>();
        list.add(new MonthlyAttackStats("Feb", 320, 45, 80, 115, 80));
        list.add(new MonthlyAttackStats("Mar", 410, 62, 110, 140, 98));
        list.add(new MonthlyAttackStats("Apr", 380, 50, 95, 135, 100));
        list.add(new MonthlyAttackStats("May", 490, 84, 130, 166, 110));
        list.add(new MonthlyAttackStats("Jun", 560, 95, 150, 190, 125));
        list.add(new MonthlyAttackStats("Jul", 620, 112, 175, 203, 130));
        return list;
    }

    private List<HeatmapCell> calculateHeatmapMatrix(List<Threat> threats) {
        List<HeatmapCell> cells = new ArrayList<>();
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

        Random rand = new Random(42);
        for (String day : days) {
            for (int hr = 0; hr < 24; hr += 3) {
                long intensity = rand.nextInt(45) + 5;
                if (hr >= 9 && hr <= 18) intensity += 30; // Business hours peak
                cells.add(HeatmapCell.builder()
                        .dayOfWeek(day)
                        .hourOfDay(hr)
                        .intensity(intensity)
                        .build());
            }
        }
        return cells;
    }
}
