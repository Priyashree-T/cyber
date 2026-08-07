# AI-Powered Cyber Threat Detection & Incident Response System

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![React 19](https://img.shields.io/badge/React-19.0-blue.svg)](https://react.dev/)
[![FastAPI](https://img.shields.io/badge/FastAPI-0.100-teal.svg)](https://fastapi.tiangolo.com/)
[![Scikit-Learn](https://img.shields.io/badge/Scikit--Learn-1.3-orange.svg)](https://scikit-learn.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

An enterprise-grade Security Operations Center (SOC) platform designed for real-time cyber threat detection, AI-driven risk scoring, automated incident response, and compliance reporting. Ideal for placement demonstrations at enterprise cybersecurity firms such as **Skyhigh Security**, **Palo Alto Networks**, and **CrowdStrike**.

---

## 🌟 Key Features

- **Real-Time Threat Detection**: Identifies SQL Injection (SQLi), Brute Force Credential Stuffing, Nmap Reconnaissance Port Scans, and Cobalt Strike C2 Malware Beaconing.
- **Explainable AI (XAI)**: Scikit-learn Random Forest classifier coupled with Isolation Forest for anomaly detection, outputting confidence scores, risk gauge metrics, human-readable explanations, and mitigations.
- **Role-Based Access Control (RBAC)**: Enforces `ROLE_ADMIN`, `ROLE_ANALYST`, and `ROLE_VIEWER` access permissions with JWT signed tokens.
- **Cyber-Themed SOC Dashboard**: Glowing dark-themed React 19 UI built with Tailwind CSS, Chart.js visualizations, live alert stream ticker, and Framer Motion micro-animations.
- **Automated Incident Response**: Auto-generates incident tickets and perimeter IP firewall quarantine rules on Critical severity alerts.
- **Executive PDF & CSV Reports**: One-click download of CISO executive audit PDF reports and raw CSV threat telemetry log files.

---

## 🛠️ Technology Stack

| Layer | Technologies Used |
|---|---|
| **Frontend** | React 19, TypeScript, Vite, Tailwind CSS, Material UI, Chart.js, Lucide Icons, Framer Motion |
| **Backend** | Java 17/25, Spring Boot 3, Spring Security, JWT, JPA/Hibernate, Bean Validation, OpenAPI/Swagger |
| **AI/ML Engine** | Python 3.10+, FastAPI, Scikit-Learn (Random Forest + Isolation Forest), Pandas, NumPy, Joblib |
| **Database** | MySQL 8.0 / Embedded H2 In-Memory Database (Default) |
| **Reports** | OpenPDF, Apache POI |

---

## 📁 Repository Structure

```
D:\cyber-threat-detection/
├── backend/                # Java Spring Boot 3 Enterprise Backend
│   ├── src/main/java/com/cybersec/sentinel/
│   │   ├── config/         # SecurityConfig, JwtUtils, OpenApiConfig, DataInitializer
│   │   ├── controller/     # Auth, Threat, Incident, Analytics, Report, BlockedIP, Audit
│   │   ├── dto/            # AuthDTOs, ThreatDTOs
│   │   ├── entity/         # 11 Normalized JPA Entities
│   │   ├── repository/     # JPA Repositories
│   │   └── service/        # Business Logic & AI Integration
│   └── pom.xml
├── ai-service/             # Python FastAPI ML Microservice
│   ├── app.py              # REST FastAPI Service
│   ├── model.py            # Random Forest & Isolation Forest ML Engine
│   └── requirements.txt
├── frontend/               # React 19 TypeScript Cyber SOC Interface
│   ├── src/
│   │   ├── components/     # Navbar, Sidebar, ThreatSimulatorModal
│   │   ├── context/        # AuthContext
│   │   ├── pages/          # Login, Dashboard, ThreatMonitor, Incidents, ThreatIntel, Reports, Admin, Profile, Settings
│   │   └── services/       # Axios API client with JWT Interceptor
│   └── package.json
└── docs/                   # Full Architecture & System Documentation
    ├── ER_DIAGRAM.md
    ├── SYSTEM_ARCHITECTURE.md
    ├── API_SPECIFICATION.md
    └── UML_DIAGRAMS.md
```

---

## 🚀 Quick Start & Run Instructions

### 1. Run Python AI Microservice
```bash
cd D:\cyber-threat-detection\ai-service
pip install -r requirements.txt
python app.py
```
> The AI service will boot on `http://localhost:5000`.

### 2. Run Spring Boot 3 Backend
```bash
cd D:\cyber-threat-detection\backend
mvn spring-boot:run
```
> The Spring Boot backend will start on `http://localhost:8080`.
> - **Swagger UI API Docs**: `http://localhost:8080/swagger-ui.html`
> - **H2 Database Console**: `http://localhost:8080/h2-console`

### 3. Run React 19 Frontend
```bash
cd D:\cyber-threat-detection\frontend
npm install
npm run dev
```
> Access the SOC dashboard at `http://localhost:3000`.

---

## 🔑 Pre-seeded Placement Demo Credentials

| Role | Username | Password | Access Level |
|---|---|---|---|
| **CISO Admin** | `admin` | `Password123!` | Full System Access, Audit Trails, User Management |
| **SOC Analyst** | `analyst` | `Password123!` | Threat Simulation, Incident Triage, Report Exports |
| **Auditor / Viewer**| `viewer` | `Password123!` | Read-Only Dashboard & Matrix Inspection |

> **Placement Tip**: The Login screen features a 1-click **Quick Role Selector** for instant demonstration during interviews!

---

## 📄 License
This project is released under the **MIT License**. Created for Final Year Engineering Project & Placement Demonstration.
