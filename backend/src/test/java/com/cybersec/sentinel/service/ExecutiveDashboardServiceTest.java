package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ExecutiveDashboardDTO;
import com.cybersec.sentinel.entity.Threat;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExecutiveDashboardServiceTest {

    @Mock
    private ThreatRepository threatRepository;

    @Mock
    private AlertRepository alertRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private CampaignRepository campaignRepository;

    private ExecutiveDashboardService dashboardService;

    @BeforeEach
    public void setUp() {
        dashboardService = new ExecutiveDashboardService(threatRepository, alertRepository, incidentRepository, campaignRepository);
    }

    @Test
    public void testGetExecutiveSummary_Success() {
        Threat t1 = Threat.builder()
                .id(1L)
                .attackType("SQL_INJECTION")
                .severity("CRITICAL")
                .riskScore(95.0)
                .confidenceScore(98.0)
                .sourceIp("192.168.1.10")
                .timestamp(LocalDateTime.now())
                .build();

        when(threatRepository.findAll()).thenReturn(List.of(t1));
        when(alertRepository.count()).thenReturn(5L);
        when(incidentRepository.count()).thenReturn(2L);
        when(campaignRepository.count()).thenReturn(1L);

        ExecutiveDashboardDTO result = dashboardService.getExecutiveSummary();

        assertNotNull(result);
        assertEquals(1, result.getTotalThreats());
        assertEquals(1, result.getCriticalThreats());
        assertEquals("HEALTHY", result.getSystemHealth());
        assertTrue(result.getSocHealthScore() > 0);
    }
}
