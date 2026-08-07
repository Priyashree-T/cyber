package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.SocTimelineDTO.IncidentTimelineResponse;
import com.cybersec.sentinel.entity.Incident;
import com.cybersec.sentinel.repository.AlertRepository;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.IncidentRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SocTimelineServiceTest {

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private ThreatRepository threatRepository;

    @Mock
    private AlertRepository alertRepository;

    @Mock
    private CampaignRepository campaignRepository;

    private SocTimelineService timelineService;

    @BeforeEach
    public void setUp() {
        timelineService = new SocTimelineService(incidentRepository, threatRepository, alertRepository, campaignRepository);
    }

    @Test
    public void testGetIncidentTimeline_Success() {
        Incident incident = Incident.builder()
                .id(50L)
                .incidentCode("INC-88123")
                .status("OPEN")
                .severity("CRITICAL")
                .createdAt(LocalDateTime.now())
                .build();

        when(incidentRepository.findById(50L)).thenReturn(Optional.of(incident));

        IncidentTimelineResponse response = timelineService.getIncidentTimeline(50L);

        assertNotNull(response);
        assertEquals("INC-88123", response.getIncidentCode());
        assertTrue(response.getTimeline().size() >= 6);
    }
}
