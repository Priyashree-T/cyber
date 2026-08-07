# Entity-Relationship (ER) Diagram & Database Schema

## Overview
The database schema is normalized to 3NF standards, supporting multi-role security access control, threat telemetry tracking, AI predictions, incident triage, and audit compliance logging.

---

## Mermaid ER Diagram

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    THREATS ||--o{ THREAT_LOGS : produces
    THREATS ||--o| PREDICTIONS : evaluates
    THREATS ||--o{ ALERTS : triggers
    THREATS ||--o| INCIDENTS : escalates

    USERS {
        bigint id PK
        varchar username UK
        varchar email UK
        varchar password
        boolean enabled
        varchar full_name
        varchar department
        datetime created_at
    }

    ROLES {
        bigint id PK
        varchar name UK "ROLE_ADMIN, ROLE_ANALYST, ROLE_VIEWER"
    }

    USER_ROLES {
        bigint user_id FK
        bigint role_id FK
    }

    THREATS {
        bigint id PK
        varchar source_ip
        varchar target_ip
        varchar attack_type "SQL_INJECTION, BRUTE_FORCE, PORT_SCAN, MALWARE_BEACON"
        varchar severity "CRITICAL, HIGH, MEDIUM, LOW"
        double risk_score
        double confidence_score
        varchar status "DETECTED, INVESTIGATING, MITIGATED"
        text raw_payload
        text ai_explanation
        varchar origin_country
        datetime timestamp
    }

    THREAT_LOGS {
        bigint id PK
        bigint threat_id FK
        varchar log_type
        text payload
        varchar source_ip
        varchar origin_country
        int port_accessed
        double payload_entropy
        int failed_attempts
        datetime timestamp
    }

    PREDICTIONS {
        bigint id PK
        bigint threat_id FK
        varchar classification "NORMAL, SUSPICIOUS, CRITICAL"
        varchar attack_type
        double confidence
        double risk_score
        boolean is_anomaly
        double anomaly_score
        text explanation
        text mitigations_json
        datetime evaluated_at
    }

    ALERTS {
        bigint id PK
        varchar title
        text description
        varchar threat_level
        varchar source_ip
        boolean acknowledged
        bigint associated_threat_id FK
        datetime created_at
    }

    INCIDENTS {
        bigint id PK
        varchar incident_code UK
        varchar title
        text description
        varchar severity
        varchar status "OPEN, IN_PROGRESS, RESOLVED, CLOSED"
        varchar assigned_to
        text mitigation_steps
        bigint threat_id FK
        datetime created_at
        datetime updated_at
    }

    REPORTS {
        bigint id PK
        varchar title
        varchar report_type "EXECUTIVE, THREAT_ANALYTICS"
        varchar generated_by
        varchar file_format "PDF, EXCEL"
        varchar file_url
        text summary
        datetime generated_at
    }

    BLOCKED_IPS {
        bigint id PK
        varchar ip_address UK
        varchar reason
        varchar blocked_by
        datetime expires_at
        boolean is_active
        datetime created_at
    }

    SYSTEM_LOGS {
        bigint id PK
        varchar level "INFO, WARN, ERROR, CRITICAL"
        varchar component
        text message
        text exception_details
        datetime timestamp
    }

    AUDIT_LOGS {
        bigint id PK
        varchar username
        varchar action
        varchar resource
        varchar client_ip
        varchar status
        datetime timestamp
    }
```
