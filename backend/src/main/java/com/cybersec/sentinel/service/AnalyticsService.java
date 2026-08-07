package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatDTOs.DashboardStatsDTO;
import com.cybersec.sentinel.entity.Alert;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    @Autowired
    private ThreatRepository threatRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private BlockedIPRepository blockedIPRepository;

    public DashboardStatsDTO getDashboardStats() {
        long totalThreats = threatRepository.count();
        long todayThreats = threatRepository.countByTimestampAfter(LocalDateTime.now().minusDays(1));
        long criticalThreats = threatRepository.countBySeverity("CRITICAL");
        long openIncidents = incidentRepository.countByStatus("OPEN");
        long activeBlockedIPs = blockedIPRepository.findByIsActiveTrue().size();

        // Attack Categories breakdown
        List<Object[]> attackGroups = threatRepository.countByAttackTypeGroup();
        Map<String, Long> attackCategories = new HashMap<>();
        for (Object[] obj : attackGroups) {
            attackCategories.put((String) obj[0], (Long) obj[1]);
        }

        // Severity Breakdown
        List<Object[]> severityGroups = threatRepository.countBySeverityGroup();
        Map<String, Long> severityBreakdown = new HashMap<>();
        for (Object[] obj : severityGroups) {
            severityBreakdown.put((String) obj[0], (Long) obj[1]);
        }

        // Recent alerts
        List<Alert> alerts = alertRepository.findTop15ByOrderByCreatedAtDesc();
        List<Map<String, Object>> recentAlertsList = alerts.stream().map(a -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", a.getId());
            map.put("title", a.getTitle());
            map.put("description", a.getDescription());
            map.put("threatLevel", a.getThreatLevel());
            map.put("sourceIp", a.getSourceIp());
            map.put("acknowledged", a.getAcknowledged());
            map.put("createdAt", a.getCreatedAt() != null ? a.getCreatedAt().toString() : "");
            return map;
        }).collect(Collectors.toList());

        // Timeline
        List<Threat> threats = threatRepository.findTop20ByOrderByTimestampDesc();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        List<Map<String, Object>> timeline = threats.stream().map(t -> {
            Map<String, Object> m = new HashMap<>();
            m.put("time", t.getTimestamp() != null ? t.getTimestamp().format(timeFormatter) : "12:00");
            m.put("attackType", t.getAttackType());
            m.put("riskScore", t.getRiskScore());
            m.put("severity", t.getSeverity());
            m.put("sourceIp", t.getSourceIp());
            return m;
        }).collect(Collectors.toList());

        // Calculate weighted Risk Gauge Score (0 - 100)
        double riskGauge = Math.min(96.5, Math.max(12.0, (criticalThreats * 18.5 + todayThreats * 2.1)));

        return DashboardStatsDTO.builder()
                .totalThreats(totalThreats)
                .todayThreats(todayThreats)
                .criticalThreats(criticalThreats)
                .openIncidents(openIncidents)
                .activeBlockedIPs(activeBlockedIPs)
                .overallRiskGauge(Math.round(riskGauge * 10.0) / 10.0)
                .attackCategories(attackCategories)
                .severityBreakdown(severityBreakdown)
                .recentAlerts(recentAlertsList)
                .threatTimeline(timeline)
                .build();
    }
}
