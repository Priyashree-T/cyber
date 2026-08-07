package com.cybersec.sentinel.service;

import com.cybersec.sentinel.entity.AuditLog;
import com.cybersec.sentinel.repository.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SecurityAuditService {

    private static final Logger log = LoggerFactory.getLogger(SecurityAuditService.class);

    private final AuditLogRepository auditLogRepository;

    public SecurityAuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public List<AuditLog> getRecentAuditLogs() {
        return auditLogRepository.findTop50ByOrderByTimestampDesc();
    }

    public AuditLog recordAuditAction(String username, String role, String action, String resource, String clientIp, String status) {
        log.info("Recording Security Audit Action: User '{}' ({}) executed '{}' on '{}' from IP '{}' [Status: {}]",
                username, role, action, resource, clientIp, status);

        AuditLog auditLog = AuditLog.builder()
                .username(username != null ? username : "ANONYMOUS")
                .action(action)
                .resource(resource)
                .clientIp(clientIp != null ? clientIp : "127.0.0.1")
                .status(status != null ? status : "SUCCESS")
                .timestamp(LocalDateTime.now())
                .build();

        return auditLogRepository.save(auditLog);
    }
}
