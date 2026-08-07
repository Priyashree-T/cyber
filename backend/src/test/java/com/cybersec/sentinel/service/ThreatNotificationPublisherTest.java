package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatNotificationDTO;
import com.cybersec.sentinel.entity.Threat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ThreatNotificationPublisherTest {

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    private ThreatNotificationPublisher publisher;

    @BeforeEach
    public void setUp() {
        publisher = new ThreatNotificationPublisher(messagingTemplate);
    }

    @Test
    public void testPublishThreatNotification_Success() {
        ThreatNotificationDTO dto = new ThreatNotificationDTO(
                101L, "SQL_INJECTION", "Real-Time Alert: SQL_INJECTION",
                "HIGH", 85.0, 95.0, "192.168.1.50", "10.0.4.15",
                "2026-07-25T18:00:00", "DETECTED", "Block Source IP",
                "WEB_APPLICATION", "T1190 - Exploit Public-Facing Application",
                "A03:2021-Injection"
        );

        publisher.publishThreatNotification(dto);

        verify(messagingTemplate).convertAndSend(eq("/topic/threats"), any(ThreatNotificationDTO.class));
        verify(messagingTemplate).convertAndSend(eq("/topic/alerts"), any(ThreatNotificationDTO.class));
    }

    @Test
    public void testPublishFromThreat_Success() {
        Threat threat = Threat.builder()
                .id(202L)
                .attackType("BRUTE_FORCE")
                .severity("CRITICAL")
                .riskScore(92.0)
                .confidenceScore(98.0)
                .sourceIp("10.0.0.99")
                .targetIp("10.0.4.15")
                .status("DETECTED")
                .timestamp(LocalDateTime.now())
                .build();

        publisher.publishFromThreat(threat, "T1110", "A07:2021", "Enforce MFA");

        verify(messagingTemplate).convertAndSend(eq("/topic/threats"), any(ThreatNotificationDTO.class));
        verify(messagingTemplate).convertAndSend(eq("/topic/alerts"), any(ThreatNotificationDTO.class));
    }
}
