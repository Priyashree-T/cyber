package com.cybersec.sentinel.config;

import com.cybersec.sentinel.entity.*;
import com.cybersec.sentinel.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ThreatRepository threatRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private BlockedIPRepository blockedIPRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private MitreAttackRepository mitreAttackRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        logger.info("Initializing Sentinel SOC Database Seed Data...");

        // 1. Roles
        Role adminRole = roleRepository.findByName(Role.ERole.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(new Role(null, Role.ERole.ROLE_ADMIN)));
        Role analystRole = roleRepository.findByName(Role.ERole.ROLE_ANALYST)
                .orElseGet(() -> roleRepository.save(new Role(null, Role.ERole.ROLE_ANALYST)));
        Role viewerRole = roleRepository.findByName(Role.ERole.ROLE_VIEWER)
                .orElseGet(() -> roleRepository.save(new Role(null, Role.ERole.ROLE_VIEWER)));

        // 2. Users
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@sentinel.sec")
                    .password(encoder.encode("Password123!"))
                    .fullName("Chief Information Security Officer")
                    .department("Cyber Security Architecture")
                    .enabled(true)
                    .roles(Set.of(adminRole, analystRole, viewerRole))
                    .createdAt(LocalDateTime.now())
                    .build();
            userRepository.save(admin);
        }

        if (!userRepository.existsByUsername("analyst")) {
            User analyst = User.builder()
                    .username("analyst")
                    .email("analyst@sentinel.sec")
                    .password(encoder.encode("Password123!"))
                    .fullName("Senior SOC Threat Analyst")
                    .department("Incident Response Team")
                    .enabled(true)
                    .roles(Set.of(analystRole, viewerRole))
                    .createdAt(LocalDateTime.now())
                    .build();
            userRepository.save(analyst);
        }

        if (!userRepository.existsByUsername("viewer")) {
            User viewer = User.builder()
                    .username("viewer")
                    .email("viewer@sentinel.sec")
                    .password(encoder.encode("Password123!"))
                    .fullName("Compliance Officer")
                    .department("Audit & Governance")
                    .enabled(true)
                    .roles(Set.of(viewerRole))
                    .createdAt(LocalDateTime.now())
                    .build();
            userRepository.save(viewer);
        }

        // 3. Seed Threat Intelligence
        if (threatRepository.count() == 0) {
            Threat t1 = Threat.builder()
                    .sourceIp("185.220.101.5")
                    .targetIp("10.0.4.15")
                    .attackType("SQL_INJECTION")
                    .severity("CRITICAL")
                    .riskScore(94.5)
                    .confidenceScore(98.2)
                    .status("INVESTIGATING")
                    .rawPayload("GET /api/v1/users?id=1' UNION SELECT username, password_hash FROM admin_users--")
                    .aiExplanation("High-entropy string containing UNION SELECT statement attempting database exfiltration.")
                    .originCountry("RU")
                    .timestamp(LocalDateTime.now().minusMinutes(12))
                    .build();
            threatRepository.save(t1);

            Threat t2 = Threat.builder()
                    .sourceIp("45.147.229.11")
                    .targetIp("10.0.4.15")
                    .attackType("BRUTE_FORCE")
                    .severity("HIGH")
                    .riskScore(76.8)
                    .confidenceScore(92.0)
                    .status("DETECTED")
                    .rawPayload("POST /api/v1/auth/login [48 failed login attempts in 10 sec]")
                    .aiExplanation("Automated credential stuffing script targeting SSH/HTTP endpoints.")
                    .originCountry("CN")
                    .timestamp(LocalDateTime.now().minusMinutes(28))
                    .build();
            threatRepository.save(t2);

            Threat t3 = Threat.builder()
                    .sourceIp("198.51.100.42")
                    .targetIp("10.0.4.15")
                    .attackType("PORT_SCAN")
                    .severity("MEDIUM")
                    .riskScore(58.0)
                    .confidenceScore(88.0)
                    .status("MITIGATED")
                    .rawPayload("SYN Scan across TCP ports 21, 22, 80, 443, 3306, 8080, 5432")
                    .aiExplanation("Nmap stealth SYN reconnaissance probing for open listener sockets.")
                    .originCountry("US")
                    .timestamp(LocalDateTime.now().minusHours(1))
                    .build();
            threatRepository.save(t3);

            Threat t4 = Threat.builder()
                    .sourceIp("103.253.42.18")
                    .targetIp("10.0.4.15")
                    .attackType("MALWARE_BEACON")
                    .severity("CRITICAL")
                    .riskScore(98.0)
                    .confidenceScore(96.4)
                    .status("INVESTIGATING")
                    .rawPayload("Encrypted HTTP POST to /c2/gate.php with periodic 60s heartbeats")
                    .aiExplanation("Cobalt Strike Beacon C2 egress communication detected via entropy analysis.")
                    .originCountry("KP")
                    .timestamp(LocalDateTime.now().minusHours(2))
                    .build();
            threatRepository.save(t4);

            // Seed Alerts
            alertRepository.save(Alert.builder()
                    .title("CRITICAL: SQL Injection Detected")
                    .description("Source 185.220.101.5 executed DB exfiltration vector.")
                    .threatLevel("CRITICAL")
                    .sourceIp("185.220.101.5")
                    .acknowledged(false)
                    .createdAt(LocalDateTime.now().minusMinutes(12))
                    .build());

            alertRepository.save(Alert.builder()
                    .title("HIGH: Brute Force Authentication Threshold Exceeded")
                    .description("Source 45.147.229.11 triggered 48 authentication failures.")
                    .threatLevel("HIGH")
                    .sourceIp("45.147.229.11")
                    .acknowledged(false)
                    .createdAt(LocalDateTime.now().minusMinutes(28))
                    .build());

            // Seed Incidents
            incidentRepository.save(Incident.builder()
                    .incidentCode("INC-94012")
                    .title("Unauthed Database Probe Exfiltration Attempt")
                    .description("AI engine flagged high-confidence SQLi. IP quarantined.")
                    .severity("CRITICAL")
                    .status("OPEN")
                    .assignedTo("analyst")
                    .mitigationSteps("Quarantine 185.220.101.5 at edge router. Audit DB logs.")
                    .threatId(t1.getId())
                    .createdAt(LocalDateTime.now().minusMinutes(10))
                    .build());

            // Seed Blocked IPs
            blockedIPRepository.save(BlockedIP.builder()
                    .ipAddress("185.220.101.5")
                    .reason("Automated AI Block: SQL Injection Exfiltration")
                    .blockedBy("AI Sentinel Engine")
                    .isActive(true)
                    .createdAt(LocalDateTime.now().minusMinutes(12))
                    .build());

            blockedIPRepository.save(BlockedIP.builder()
                    .ipAddress("103.253.42.18")
                    .reason("Automated AI Block: Cobalt Strike C2 Beaconing")
                    .blockedBy("AI Sentinel Engine")
                    .isActive(true)
                    .createdAt(LocalDateTime.now().minusHours(2))
                    .build());

            // Seed Audit Logs
            auditLogRepository.save(AuditLog.builder()
                    .username("admin")
                    .action("SYSTEM_INITIALIZATION")
                    .resource("Sentinel SOC Kernel")
                    .clientIp("127.0.0.1")
                    .status("SUCCESS")
                    .timestamp(LocalDateTime.now().minusHours(3))
                    .build());
        }

        // Seed MITRE ATT&CK Framework Mappings
        if (mitreAttackRepository.count() == 0) {
            mitreAttackRepository.save(MitreAttackMapping.builder()
                    .attackType("SQL_INJECTION")
                    .tacticId("TA0001")
                    .tacticName("Initial Access")
                    .techniqueId("T1190")
                    .techniqueName("Exploit Public-Facing Application")
                    .killChainPhase("Exploitation")
                    .description("Adversaries attempt to exploit input validation weaknesses in web applications to execute arbitrary SQL queries.")
                    .mitigationGuide("Sanitize input via parameterized queries (PreparedStatements) and enforce WAF rules #942100.")
                    .build());

            mitreAttackRepository.save(MitreAttackMapping.builder()
                    .attackType("BRUTE_FORCE")
                    .tacticId("TA0006")
                    .tacticName("Credential Access")
                    .techniqueId("T1110")
                    .techniqueName("Brute Force: Credential Stuffing")
                    .killChainPhase("Credential Access")
                    .description("Adversaries systematically attempt usernames and passwords to gain unauthorized account access.")
                    .mitigationGuide("Enforce multi-factor authentication (MFA), account lockout thresholds, and IP rate limiting.")
                    .build());

            mitreAttackRepository.save(MitreAttackMapping.builder()
                    .attackType("PORT_SCAN")
                    .tacticId("TA0007")
                    .tacticName("Discovery")
                    .techniqueId("T1046")
                    .techniqueName("Network Service Discovery")
                    .killChainPhase("Reconnaissance")
                    .description("Adversaries attempt to get a listing of services running on target hosts across network ports.")
                    .mitigationGuide("Configure perimeter firewalls to drop silent SYN probes and implement port knocking.")
                    .build());

            mitreAttackRepository.save(MitreAttackMapping.builder()
                    .attackType("MALWARE_BEACON")
                    .tacticId("TA0011")
                    .tacticName("Command and Control")
                    .techniqueId("T1071")
                    .techniqueName("Application Layer Protocol: Web Protocols")
                    .killChainPhase("Command & Control")
                    .description("Adversaries communicate with compromised systems over application protocols to establish C2 beacons.")
                    .mitigationGuide("Isolate host machine, analyze outbound SSL/TLS entropy, and block C2 IP at egress firewall.")
                    .build());

            mitreAttackRepository.save(MitreAttackMapping.builder()
                    .attackType("DATA_EXFILTRATION")
                    .tacticId("TA0010")
                    .tacticName("Exfiltration")
                    .techniqueId("T1048")
                    .techniqueName("Exfiltration Over Alternative Protocol")
                    .killChainPhase("Actions on Objectives")
                    .description("Adversaries steal sensitive internal database or document data via large outbound socket flows.")
                    .mitigationGuide("Enforce Data Loss Prevention (DLP) bandwidth caps and revoke compromised credentials.")
                    .build());
        }

        logger.info("Database initialization completed successfully.");
    }
}
