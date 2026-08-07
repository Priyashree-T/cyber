package com.cybersec.sentinel.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mitre_attack_mappings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MitreAttackMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String attackType; // e.g. SQL_INJECTION, BRUTE_FORCE, PORT_SCAN, MALWARE_BEACON, DATA_EXFILTRATION

    @Column(nullable = false)
    private String tacticId; // e.g. TA0001, TA0006

    @Column(nullable = false)
    private String tacticName; // e.g. Initial Access, Credential Access

    @Column(nullable = false)
    private String techniqueId; // e.g. T1190, T1110

    @Column(nullable = false)
    private String techniqueName; // e.g. Exploit Public-Facing Application, Brute Force

    @Column(nullable = false)
    private String killChainPhase; // Reconnaissance, Exploitation, C2, Exfiltration

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String mitigationGuide;
}
