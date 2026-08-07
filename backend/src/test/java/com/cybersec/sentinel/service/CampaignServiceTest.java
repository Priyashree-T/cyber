package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.CampaignDTOs.CampaignResponse;
import com.cybersec.sentinel.entity.Campaign;
import com.cybersec.sentinel.repository.CampaignRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CampaignServiceTest {

    @Mock
    private CampaignRepository campaignRepository;

    @Mock
    private ThreatRepository threatRepository;

    @Mock
    private CampaignAnalyzer campaignAnalyzer;

    private CampaignService campaignService;

    @BeforeEach
    public void setUp() {
        campaignService = new CampaignService(campaignRepository, threatRepository, campaignAnalyzer);
    }

    @Test
    public void testGetAllCampaigns_Existing() {
        Campaign campaign = new Campaign();
        campaign.setId(1L);
        campaign.setCampaignCode("CMP-9999");
        campaign.setName("Operation Test");
        campaign.setStage("LATERAL_MOVEMENT");
        campaign.setSeverity("CRITICAL");
        campaign.setRiskScore(90.0);
        campaign.setConfidenceScore(95.0);
        campaign.setCreatedAt(LocalDateTime.now());

        when(campaignRepository.findAll()).thenReturn(List.of(campaign));
        when(threatRepository.findTop20ByOrderByTimestampDesc()).thenReturn(Collections.emptyList());
        when(campaignAnalyzer.buildAttackGraphNodes(anyList())).thenReturn(Collections.emptyList());

        List<CampaignResponse> results = campaignService.getAllCampaigns();

        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("CMP-9999", results.get(0).getCampaignCode());
    }

    @Test
    public void testGetCampaignById_Success() {
        Campaign campaign = new Campaign();
        campaign.setId(5L);
        campaign.setCampaignCode("CMP-5005");
        campaign.setName("Operation Shield");
        campaign.setStage("EXFILTRATION");
        campaign.setSeverity("HIGH");

        when(campaignRepository.findById(5L)).thenReturn(Optional.of(campaign));
        when(threatRepository.findTop20ByOrderByTimestampDesc()).thenReturn(Collections.emptyList());
        when(campaignAnalyzer.buildAttackGraphNodes(anyList())).thenReturn(Collections.emptyList());

        CampaignResponse response = campaignService.getCampaignById(5L);

        assertNotNull(response);
        assertEquals("CMP-5005", response.getCampaignCode());
    }
}
