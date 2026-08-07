package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "threat_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThreatLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long threatId;

    @Column(nullable = false)
    private String logType; // NETWORK, HTTP_REQUEST, AUTHENTICATION, SYSTEM_EVENT

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String sourceIp;
    private String originCountry;
    private Integer portAccessed;
    private String userAgent;
    private Double payloadEntropy;
    private Integer failedAttempts;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        if (this.timestamp == null) {
            this.timestamp = LocalDateTime.now();
        }
    }
}
