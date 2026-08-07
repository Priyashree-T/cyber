package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "threats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Threat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sourceIp;

    private String targetIp;

    @Column(nullable = false)
    private String attackType; // e.g. SQL_INJECTION, BRUTE_FORCE, PORT_SCAN, MALWARE_BEACON, DATA_EXFILTRATION

    @Column(nullable = false)
    private String severity; // LOW, MEDIUM, HIGH, CRITICAL

    private Double riskScore; // 0.0 to 100.0
    private Double confidenceScore; // 0.0 to 100.0

    @Column(nullable = false)
    private String status; // DETECTED, INVESTIGATING, MITIGATED, FALSE_POSITIVE

    @Column(columnDefinition = "TEXT")
    private String rawPayload;

    @Column(columnDefinition = "TEXT")
    private String aiExplanation;

    private String originCountry;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        if (this.timestamp == null) {
            this.timestamp = LocalDateTime.now();
        }
    }
}
