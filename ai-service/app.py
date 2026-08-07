from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from typing import List, Optional
import time
from model import engine

app = FastAPI(
    title="AI Cyber Threat Analytics Engine",
    description="Microservice for real-time anomaly detection, threat classification, and explainable AI risk scoring.",
    version="1.0.0"
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

class ThreatPayload(BaseModel):
    packetSize: float = Field(..., description="Packet payload size in bytes", example=512.0)
    requestRate: float = Field(..., description="Requests per second", example=12.5)
    failedLoginsCount: int = Field(..., description="Consecutive failed authentication attempts", example=3)
    payloadEntropy: float = Field(..., description="Shannon entropy score of input string (0.0 - 8.0)", example=4.5)
    uniquePortsAccessed: int = Field(..., description="Count of distinct port attempts", example=1)
    sqliKeywordMatches: int = Field(..., description="Count of SQL syntax patterns detected in body/URI", example=0)
    unknownUserAgent: int = Field(0, description="1 if User Agent is unknown/anomalous scanner, else 0", example=0)
    sourceIp: Optional[str] = Field("192.168.1.100", description="Origin IP address")
    rawPayload: Optional[str] = Field("", description="Raw payload string for heuristic scanning")

class AIResponse(BaseModel):
    classification: str
    attackType: str
    severity: str
    confidence: float
    riskScore: float
    isAnomaly: bool
    anomalyScore: float
    explanation: str
    recommendedMitigations: List[str]
    processedAt: str

@app.get("/health")
def health_check():
    return {
        "status": "UP",
        "service": "AI-Cyber-Threat-Engine",
        "engineLoaded": engine.rf_model is not None,
        "timestamp": time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    }

@app.post("/api/v1/predict", response_model=AIResponse)
def predict_threat(payload: ThreatPayload):
    try:
        # Heuristic enhancement for raw string inspection if provided
        sqli_matches = payload.sqliKeywordMatches
        if payload.rawPayload:
            raw_upper = payload.rawPayload.upper()
            patterns = ["SELECT", "UNION", "DROP", "INSERT", "DELETE", "OR '1'='1", "--", "INFORMATION_SCHEMA", "<SCRIPT>"]
            found = sum(1 for p in patterns if p in raw_upper)
            sqli_matches = max(sqli_matches, found)

        feature_vector = [
            payload.packetSize,
            payload.requestRate,
            payload.failedLoginsCount,
            payload.payloadEntropy,
            payload.uniquePortsAccessed,
            sqli_matches,
            payload.unknownUserAgent
        ]

        result = engine.evaluate(feature_vector)
        result["processedAt"] = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
        return result
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Prediction Engine Failure: {str(e)}")

@app.post("/api/v1/train")
def train_model():
    try:
        engine.train()
        return {"status": "SUCCESS", "message": "ML Model retrained and persisted successfully."}
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Training error: {str(e)}")

if __name__ == "__main__":
    import uvicorn
    uvicorn.run("app:app", host="0.0.0.0", port=5000, reload=True)
