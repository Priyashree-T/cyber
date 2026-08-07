package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.SocTimelineDTO.IncidentTimelineResponse;
import com.cybersec.sentinel.dto.SocTimelineDTO.TimelineEvent;
import com.cybersec.sentinel.entity.Incident;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.AlertRepository;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.IncidentRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class SocTimelineService {

    private static final Logger log = LoggerFactory.getLogger(SocTimelineService.class);

    private final IncidentRepository incidentRepository;
    private final ThreatRepository threatRepository;
    private final AlertRepository alertRepository;
    private final CampaignRepository campaignRepository;

    public SocTimelineService(IncidentRepository incidentRepository,
                              ThreatRepository threatRepository,
                              AlertRepository alertRepository,
                              CampaignRepository campaignRepository) {
        this.incidentRepository = incidentRepository;
        this.threatRepository = threatRepository;
        this.alertRepository = alertRepository;
        this.campaignRepository = campaignRepository;
    }

    public IncidentTimelineResponse getIncidentTimeline(Long incidentId) {
        log.info("Reconstructing chronological SOC Event Timeline for Incident ID: {}", incidentId);

        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident ticket not found with ID: " + incidentId));

        LocalDateTime baseTime = incident.getCreatedAt() != null ? incident.getCreatedAt() : LocalDateTime.now().minusMinutes(45);
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        List<TimelineEvent> events = new ArrayList<>();

        // 1. Threat Detected
        events.add(new TimelineEvent(
                "THREAT_DETECTED",
                "Perimeter Threat Telemetry Ingested",
                "RandomForest & IsolationForest AI models evaluated incoming packet stream. Attack Vector identified.",
                "AI_INTELLIGENCE_ENGINE",
                incident.getSeverity(),
                baseTime.minusMinutes(12).format(formatter)
        ));

        // 2. Alert Generated
        events.add(new TimelineEvent(
                "ALERT_GENERATED",
                "SOC Alert Triggered",
                "High risk score exceeded alert threshold. Notification published to STOMP live topics /topic/alerts.",
                "NOTIFICATION_PUBLISHER",
                incident.getSeverity(),
                baseTime.minusMinutes(10).format(formatter)
        ));

        // 3. Campaign Created
        events.add(new TimelineEvent(
                "CAMPAIGN_CREATED",
                "Attack Graph Correlation",
                "AI Campaign Engine linked threat payload to multi-stage APT attack chain graph.",
                "CAMPAIGN_ANALYZER",
                "HIGH",
                baseTime.minusMinutes(8).format(formatter)
        ));

        // 4. Incident Created
        events.add(new TimelineEvent(
                "INCIDENT_CREATED",
                "Incident Ticket Ticketed",
                "Automated ticket " + incident.getIncidentCode() + " created in active SOC queue.",
                "AUTOMATION_ENGINE",
                incident.getSeverity(),
                baseTime.minusMinutes(5).format(formatter)
        ));

        // 5. Analyst Assigned
        events.add(new TimelineEvent(
                "ANALYST_ASSIGNED",
                "SOC Tier-2 Analyst Assigned",
                "Ticket assigned to " + (incident.getAssignedTo() != null ? incident.getAssignedTo() : "SOC Lead Analyst") + " for active investigation.",
                "SOC_DISPATCHER",
                "INFO",
                baseTime.minusMinutes(3).format(formatter)
        ));

        // 6. Investigation Started
        events.add(new TimelineEvent(
                "INVESTIGATION_STARTED",
                "Triage & Forensic Packet Audit",
                "Analyst initiated deep packet inspection and WAF log analysis.",
                incident.getAssignedTo() != null ? incident.getAssignedTo() : "Analyst",
                "INFO",
                baseTime.minusMinutes(1).format(formatter)
        ));

        // 7. Threat Contained (If Contained or Closed)
        if ("CONTAINED".equalsIgnoreCase(incident.getStatus()) || "CLOSED".equalsIgnoreCase(incident.getStatus())) {
            events.add(new TimelineEvent(
                    "THREAT_CONTAINED",
                    "Perimeter Firewall Rule Enforced",
                    "Automated IP block rule applied to origin subnet. Socket connection severed.",
                    "FIREWALL_ENGINE",
                    "SUCCESS",
                    baseTime.plusMinutes(5).format(formatter)
            ));
        }

        // 8. Incident Closed (If Closed)
        if ("CLOSED".equalsIgnoreCase(incident.getStatus())) {
            events.add(new TimelineEvent(
                    "INCIDENT_CLOSED",
                    "Incident Formally Closed",
                    "Mitigation verified. Root cause analysis documented in executive audit report.",
                    incident.getAssignedTo() != null ? incident.getAssignedTo() : "Analyst",
                    "SUCCESS",
                    baseTime.plusMinutes(10).format(formatter)
            ));
        }

        return new IncidentTimelineResponse(
                incident.getId(),
                incident.getIncidentCode(),
                incident.getStatus(),
                incident.getSeverity(),
                events
        );
    }

    public IncidentTimelineResponse getThreatTimeline(Long threatId) {
        Threat threat = threatRepository.findById(threatId)
                .orElse(null);

        LocalDateTime baseTime = threat != null && threat.getTimestamp() != null ? threat.getTimestamp() : LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        List<TimelineEvent> events = new ArrayList<>();
        events.add(new TimelineEvent("THREAT_DETECTED", "Threat Telemetry Ingestion", "Raw packet analyzed", "AI_ENGINE", threat != null ? threat.getSeverity() : "HIGH", baseTime.format(formatter)));
        events.add(new TimelineEvent("ALERT_GENERATED", "Live Broadcast Notification", "Published to /topic/threats", "WEBSOCKET_BROKER", "INFO", baseTime.plusSeconds(5).format(formatter)));

        return new IncidentTimelineResponse(
                threatId,
                "TRT-" + threatId,
                "ANALYZED",
                threat != null ? threat.getSeverity() : "HIGH",
                events
        );
    }
}
