package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.entity.AuditLog;
import com.cybersec.sentinel.service.SecurityAuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/audit")
@Tag(name = "Security Audit Engine", description = "Record and query audit logs for user logins, threat ingestion, incident updates, report exports, and dashboard views.")
public class AuditLogController {

    private final SecurityAuditService auditService;

    public AuditLogController(SecurityAuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/logs")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get Audit Logs", description = "Retrieve list of top 50 user audit events.")
    public ResponseEntity<List<AuditLog>> getAuditLogs() {
        return ResponseEntity.ok(auditService.getRecentAuditLogs());
    }

    @PostMapping("/log")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Record Audit Action", description = "Logs analyst action event in security audit registry.")
    public ResponseEntity<AuditLog> recordAuditLog(@RequestParam String action,
                                                   @RequestParam String resource,
                                                   @RequestParam(required = false, defaultValue = "127.0.0.1") String clientIp,
                                                   @RequestParam(required = false, defaultValue = "SUCCESS") String status,
                                                   Authentication authentication) {
        String username = authentication != null ? authentication.getName() : "ANONYMOUS";
        String role = authentication != null && !authentication.getAuthorities().isEmpty()
                ? authentication.getAuthorities().iterator().next().getAuthority()
                : "ROLE_VIEWER";

        return ResponseEntity.ok(auditService.recordAuditAction(username, role, action, resource, clientIp, status));
    }
}
