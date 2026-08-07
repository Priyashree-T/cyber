package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "predictions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long threatId;

    @Column(nullable = false)
    private String classification; // NORMAL, SUSPICIOUS, CRITICAL

    @Column(nullable = false)
    private String attackType;

    private Double confidence;
    private Double riskScore;
    private Boolean isAnomaly;
    private Double anomalyScore;

    @Column(columnDefinition = "TEXT")
    private String explanation;

    @Column(columnDefinition = "TEXT")
    private String mitigationsJson;

    // Future Attack Prediction & Forecasting
    private String futureRiskTrend; // INCREASING, STABLE, DECREASING
    private String predictedNextAttackType; // e.g. DATA_EXFILTRATION, BRUTE_FORCE
    private Double estimatedTimeToNextAttackHours;

    @Column(nullable = false, updatable = false)
    private LocalDateTime evaluatedAt;

    @PrePersist
    protected void onCreate() {
        if (this.evaluatedAt == null) {
            this.evaluatedAt = LocalDateTime.now();
        }
    }
}
