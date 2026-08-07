package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.entity.BlockedIP;
import com.cybersec.sentinel.repository.BlockedIPRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/security/blocked-ips")
@Tag(name = "Threat Intel & Firewall Rules", description = "IP Blacklisting and Perimeter Quarantine management.")
public class BlockedIPController {

    @Autowired
    private BlockedIPRepository blockedIPRepository;

    @GetMapping
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Active Blocked IPs")
    public ResponseEntity<List<BlockedIP>> getBlockedIPs() {
        return ResponseEntity.ok(blockedIPRepository.findByIsActiveTrue());
    }

    @PostMapping
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Block IP Address")
    public ResponseEntity<BlockedIP> blockIP(@RequestParam String ipAddress, @RequestParam String reason) {
        BlockedIP blockedIP = BlockedIP.builder()
                .ipAddress(ipAddress)
                .reason(reason)
                .blockedBy("SOC Analyst")
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(blockedIPRepository.save(blockedIP));
    }
}
