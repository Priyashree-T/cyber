package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatNotificationDTO;
import com.cybersec.sentinel.entity.Threat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ThreatNotificationPublisher {

    private static final Logger log = LoggerFactory.getLogger(ThreatNotificationPublisher.class);

    private final SimpMessagingTemplate messagingTemplate;

    public ThreatNotificationPublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void publishThreatNotification(ThreatNotificationDTO notification) {
        if (notification == null) {
            log.warn("Attempted to publish null threat notification");
            return;
        }

        try {
            log.info("Broadcasting live threat notification for Threat ID: {} ({}) to /topic/threats and /topic/alerts",
                    notification.getThreatId(), notification.getAttackType());

            messagingTemplate.convertAndSend("/topic/threats", notification);
            messagingTemplate.convertAndSend("/topic/alerts", notification);
        } catch (Exception e) {
            log.error("Failed to broadcast real-time threat notification for Threat ID: {}", notification.getThreatId(), e);
        }
    }

    public void publishFromThreat(Threat threat, String mitreTechnique, String owaspCategory, String recommendedAction) {
        if (threat == null) {
            return;
        }

        String timestampStr = threat.getTimestamp() != null 
                ? threat.getTimestamp().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                : LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        String category = determineCategory(threat.getAttackType());
        String mitre = mitreTechnique != null ? mitreTechnique : mapMitreTechnique(threat.getAttackType());
        String owasp = owaspCategory != null ? owaspCategory : mapOwaspCategory(threat.getAttackType());
        String action = recommendedAction != null ? recommendedAction : mapRecommendedAction(threat.getAttackType(), threat.getSeverity());

        ThreatNotificationDTO dto = new ThreatNotificationDTO(
                threat.getId(),
                threat.getAttackType(),
                "Real-Time Alert: " + threat.getAttackType(),
                threat.getSeverity(),
                threat.getRiskScore(),
                threat.getConfidenceScore(),
                threat.getSourceIp(),
                threat.getTargetIp() != null ? threat.getTargetIp() : "10.0.4.15",
                timestampStr,
                threat.getStatus() != null ? threat.getStatus() : "DETECTED",
                action,
                category,
                mitre,
                owasp
        );

        publishThreatNotification(dto);
    }

    private String determineCategory(String attackType) {
        if (attackType == null) return "NETWORK_SECURITY";
        if (attackType.contains("SQL") || attackType.contains("XSS") || attackType.contains("INJECTION")) {
            return "WEB_APPLICATION";
        } else if (attackType.contains("BRUTE") || attackType.contains("AUTH")) {
            return "IDENTITY_ACCESS";
        } else if (attackType.contains("MALWARE") || attackType.contains("BEACON")) {
            return "ENDPOINT_THREAT";
        } else if (attackType.contains("EXFILTRATION")) {
            return "DATA_SECURITY";
        }
        return "NETWORK_SECURITY";
    }

    private String mapMitreTechnique(String attackType) {
        if (attackType == null) return "T1046 - Network Service Discovery";
        switch (attackType) {
            case "SQL_INJECTION":
                return "T1190 - Exploit Public-Facing Application";
            case "BRUTE_FORCE":
                return "T1110 - Brute Force";
            case "PORT_SCAN":
                return "T1046 - Network Service Discovery";
            case "MALWARE_BEACON":
                return "T1071 - Application Layer Protocol";
            case "DATA_EXFILTRATION":
                return "T1048 - Exfiltration Over Alternative Protocol";
            default:
                return "T1059 - Command and Scripting Interpreter";
        }
    }

    private String mapOwaspCategory(String attackType) {
        if (attackType == null) return "A06:2021-Vulnerable Components";
        switch (attackType) {
            case "SQL_INJECTION":
                return "A03:2021-Injection";
            case "BRUTE_FORCE":
                return "A07:2021-Identification and Authentication Failures";
            case "PORT_SCAN":
                return "A05:2021-Security Misconfiguration";
            case "MALWARE_BEACON":
                return "A08:2021-Software and Data Integrity Failures";
            case "DATA_EXFILTRATION":
                return "A01:2021-Broken Access Control";
            default:
                return "A03:2021-Injection";
        }
    }

    private String mapRecommendedAction(String attackType, String severity) {
        if ("CRITICAL".equalsIgnoreCase(severity)) {
            return "Instant Perimeter Firewall Quarantine and WAF Rule Isolation";
        }
        if (attackType == null) return "Investigate Source IP telemetry";
        switch (attackType) {
            case "SQL_INJECTION":
                return "Block Source IP on WAF and inspect database queries";
            case "BRUTE_FORCE":
                return "Enforce immediate MFA step-up and rate limiting";
            case "PORT_SCAN":
                return "Throttle TCP connection rate from source subnet";
            case "MALWARE_BEACON":
                return "Isolate endpoint socket and kill process ID";
            case "DATA_EXFILTRATION":
                return "Drop socket connection and trigger DLP incident";
            default:
                return "Isolate source host and review SOC audit logs";
        }
    }
}
