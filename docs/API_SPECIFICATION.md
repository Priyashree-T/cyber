# REST API Specification Guide

## Base URL
- Backend: `http://localhost:8080/api/v1`
- AI Microservice: `http://localhost:5000/api/v1`

---

## 1. Authentication Endpoints

### `POST /auth/login`
- **Description**: Authenticate user credentials and return signed JWT.
- **Request Body**:
```json
{
  "username": "admin",
  "password": "Password123!"
}
```
- **Response `200 OK`**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "admin",
  "email": "admin@sentinel.sec",
  "roles": ["ROLE_ADMIN", "ROLE_ANALYST", "ROLE_VIEWER"]
}
```

---

## 2. Threat Detection Endpoints

### `POST /threats/simulate`
- **Header**: `Authorization: Bearer <TOKEN>`
- **Description**: Submit traffic features for real-time AI classification and anomaly scoring.
- **Request Body**:
```json
{
  "sourceIp": "185.220.101.45",
  "packetSize": 1250,
  "requestRate": 8.5,
  "failedLoginsCount": 0,
  "payloadEntropy": 6.4,
  "uniquePortsAccessed": 1,
  "sqliKeywordMatches": 3,
  "rawPayload": "SELECT * FROM users WHERE '1'='1'"
}
```
- **Response `200 OK`**:
```json
{
  "id": 105,
  "sourceIp": "185.220.101.45",
  "attackType": "SQL_INJECTION",
  "severity": "CRITICAL",
  "riskScore": 94.5,
  "confidenceScore": 98.5,
  "status": "DETECTED",
  "aiExplanation": "High-risk SQL Injection syntax pattern detected...",
  "timestamp": "2026-07-23T13:30:00"
}
```

---

## 3. Analytics & Incident Management

### `GET /analytics/dashboard`
- **Header**: `Authorization: Bearer <TOKEN>`
- **Description**: Retrieve real-time dashboard stats, risk gauge metrics, and attack categories.

### `GET /reports/export/pdf`
- **Header**: `Authorization: Bearer <TOKEN>`
- **Description**: Generate and download CISO executive audit report PDF.
