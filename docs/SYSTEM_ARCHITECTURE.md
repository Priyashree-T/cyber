# System Architecture & Component Interaction

## Architectural Topology

```
                               ┌─────────────────────────────────────────┐
                               │       React 19 Cyber SOC Dashboard      │
                               │   (TypeScript, Tailwind CSS, Chart.js)  │
                               └────────────────────┬────────────────────┘
                                                    │ HTTPS / REST API (JWT Bearer)
                                                    ▼
                               ┌─────────────────────────────────────────┐
                               │    Spring Boot 3 Enterprise Backend     │
                               │    - Spring Security (RBAC JWT Filter)  │
                               │    - REST Controllers & JPA Repositories│
                               │    - Global Exception & Swagger Engine  │
                               └───────────┬─────────────────┬───────────┘
                                           │                 │
                      Internal REST Call   │                 │ JPA / ORM
                     (POST /api/v1/predict)│                 │
                                           ▼                 ▼
             ┌───────────────────────────────────┐    ┌───────────────────────────┐
             │   Python FastAPI AI Microservice  │    │   H2 / MySQL Database     │
             │   - Scikit-Learn RandomForest     │    │   - 11 Normalized Tables  │
             │   - Isolation Forest Anomaly      │    │   - Audit & Security Logs │
             │   - Explainable Risk Engine       │    └───────────────────────────┘
             └───────────────────────────────────┘
```

## Core Security Design Principles
1. **Zero Trust Perimeter & RBAC**: Every request must carry a cryptographically signed JWT token evaluated against strict Spring Security filters.
2. **Defensive In-Depth Validation**: Data inputs are validated using Bean Validation (`@Valid`, `@NotBlank`) at the Controller boundary to prevent SQLi and XSS vectors.
3. **Decoupled AI Engine**: The Python machine learning service operates microservice-style over REST, allowing independent horizontal scaling.
4. **Fallback Resiliency**: If the AI service is unreachable, the Spring Boot backend gracefully switches to internal heuristic rules so zero user downtime occurs.
