package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.LogDTOs.SystemLogsOverview;
import com.cybersec.sentinel.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ComprehensiveLoggingService {

    private final AuditLogRepository auditLogRepository;
    private final ThreatLogRepository threatLogRepository;
    private final SystemLogRepository systemLogRepository;
    private final BlockedIPRepository blockedIPRepository;
    private final PredictionRepository predictionRepository;

    public ComprehensiveLoggingService(AuditLogRepository auditLogRepository,
                                       ThreatLogRepository threatLogRepository,
                                       SystemLogRepository systemLogRepository,
                                       BlockedIPRepository blockedIPRepository,
                                       PredictionRepository predictionRepository) {
        this.auditLogRepository = auditLogRepository;
        this.threatLogRepository = threatLogRepository;
        this.systemLogRepository = systemLogRepository;
        this.blockedIPRepository = blockedIPRepository;
        this.predictionRepository = predictionRepository;
    }

    public SystemLogsOverview getUnifiedLogs() {
        return SystemLogsOverview.builder()
                .userAuditLogs(new ArrayList<>(auditLogRepository.findTop50ByOrderByTimestampDesc()))
                .attackThreatLogs(new ArrayList<>(threatLogRepository.findTop50ByOrderByTimestampDesc()))
                .systemHealthLogs(new ArrayList<>(systemLogRepository.findTop50ByOrderByTimestampDesc()))
                .firewallQuarantineLogs(new ArrayList<>(blockedIPRepository.findByIsActiveTrue()))
                .aiDecisionLogs(new ArrayList<>(predictionRepository.findAll()))
                .build();
    }
}
