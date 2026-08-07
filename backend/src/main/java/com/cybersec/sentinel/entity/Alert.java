package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String threatLevel; // LOW, MEDIUM, HIGH, CRITICAL

    private String sourceIp;

    @Builder.Default
    private Boolean acknowledged = false;

    @Builder.Default
    private String status = "UNACKNOWLEDGED"; // UNACKNOWLEDGED, ACKNOWLEDGED, RESOLVED, DISMISSED

    private String acknowledgedBy;
    private LocalDateTime acknowledgedAt;

    private String actionTaken;
    private Long associatedThreatId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
