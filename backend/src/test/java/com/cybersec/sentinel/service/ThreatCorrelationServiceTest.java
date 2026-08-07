package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.CorrelationDTOs.CorrelationResponse;
import com.cybersec.sentinel.entity.ThreatCorrelation;
import com.cybersec.sentinel.repository.ThreatCorrelationRepository;
import com.cybersec.sentinel.repository.ThreatRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ThreatCorrelationServiceTest {

    @Mock
    private ThreatCorrelationRepository correlationRepository;

    @Mock
    private ThreatRepository threatRepository;

    private ThreatCorrelationService correlationService;

    @BeforeEach
    public void setUp() {
        correlationService = new ThreatCorrelationService(correlationRepository, threatRepository);
    }

    @Test
    public void testGetAllCorrelations_Success() {
        ThreatCorrelation correlation = new ThreatCorrelation();
        correlation.setId(1L);
        correlation.setCorrelationCode("CORR-9999");
        correlation.setClusterName("IP Cluster 192.168.1.50");
        correlation.setClusterType("IP_MATCH");
        correlation.setCorrelationScore(88.0);
        correlation.setConfidenceScore(94.0);
        correlation.setRelatedThreatIdsJson("[101, 102]");
        correlation.setPrimarySourceIp("192.168.1.50");
        correlation.setCreatedAt(LocalDateTime.now());

        when(correlationRepository.findAll()).thenReturn(List.of(correlation));

        List<CorrelationResponse> list = correlationService.getAllCorrelations();

        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals("CORR-9999", list.get(0).getCorrelationCode());
        assertEquals(2, list.get(0).getRelatedThreatIds().size());
    }

    @Test
    public void testGetCorrelationById_Success() {
        ThreatCorrelation correlation = new ThreatCorrelation();
        correlation.setId(10L);
        correlation.setCorrelationCode("CORR-1010");
        correlation.setClusterName("Temporal Burst Cluster");
        correlation.setClusterType("TEMPORAL_BURST");
        correlation.setCorrelationScore(92.0);

        when(correlationRepository.findById(10L)).thenReturn(Optional.of(correlation));

        CorrelationResponse response = correlationService.getCorrelationById(10L);

        assertNotNull(response);
        assertEquals("CORR-1010", response.getCorrelationCode());
        assertEquals("TEMPORAL_BURST", response.getClusterType());
    }
}
