package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ResponseRecommendationDTOs.ResponseRecommendation;
import com.cybersec.sentinel.entity.Threat;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AiResponseRecommendationServiceTest {

    @Mock
    private ThreatRepository threatRepository;

    @Mock
    private CampaignRepository campaignRepository;

    private AiResponseRecommendationService recommendationService;

    @BeforeEach
    public void setUp() {
        recommendationService = new AiResponseRecommendationService(threatRepository, campaignRepository);
    }

    @Test
    public void testGenerateThreatRecommendation_Critical() {
        Threat threat = Threat.builder()
                .id(100L)
                .attackType("DATA_EXFILTRATION")
                .severity("CRITICAL")
                .sourceIp("192.168.1.100")
                .confidenceScore(96.0)
                .build();

        when(threatRepository.findById(100L)).thenReturn(Optional.of(threat));

        ResponseRecommendation result = recommendationService.generateThreatRecommendation(100L);

        assertNotNull(result);
        assertEquals("THREAT", result.getTargetType());
        assertEquals("P1_IMMEDIATE", result.getPriority());
        assertTrue(result.getEstimatedRiskReduction() >= 90.0);
        assertFalse(result.getRecommendedActions().isEmpty());
    }
}
