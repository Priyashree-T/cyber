# UML Sequence & Deployment Diagrams

## 1. Threat Detection Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor User as SOC Analyst
    participant FE as React SOC Dashboard
    participant BE as Spring Boot 3 Backend
    participant AI as Python AI Microservice
    participant DB as MySQL/H2 Database

    User->>FE: Click "Simulate Threat" / Submit Payload
    FE->>BE: POST /api/v1/threats/simulate (JWT Header)
    BE->>BE: Validate JWT & User Authorities
    BE->>AI: POST /api/v1/predict (Feature Vector)
    AI->>AI: Random Forest Classification & Isolation Forest Anomaly Scoring
    AI-->>BE: Return RiskScore, Severity, Explanation & Mitigations
    BE->>DB: Save Threat, ThreatLog, Prediction
    alt Severity is CRITICAL
        BE->>DB: Auto-create Incident (Status: OPEN) & BlockedIP Rule
    end
    BE-->>FE: Return Evaluated Threat Entity
    FE-->>User: Render Real-time AI Explanation & Risk Gauge update
```

---

## 2. Deployment Diagram

```mermaid
graph TD
    subgraph Client Tier
        Browser["Modern Web Browser (React 19 Frontend - Port 3000)"]
    end

    subgraph Security Operations Center Server
        API_GW["Spring Security Gateway (Port 8080)"]
        SPRING["Spring Boot 3 REST Application"]
        AI_SRV["FastAPI Python AI Microservice (Port 5000)"]
        ML_MODEL["Scikit-Learn Random Forest Model (.pkl)"]
        DATABASE[("MySQL / H2 In-Memory Database")]
    end

    Browser -->|HTTP / REST JWT| API_GW
    API_GW --> SPRING
    SPRING -->|REST API| AI_SRV
    AI_SRV --> ML_MODEL
    SPRING -->|JPA Hibernate| DATABASE
```
