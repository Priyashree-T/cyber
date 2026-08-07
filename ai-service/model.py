import os
import joblib
import numpy as np
import pandas as pd
from sklearn.ensemble import RandomForestClassifier, IsolationForest
from sklearn.preprocessing import StandardScaler

MODEL_DIR = os.path.dirname(os.path.abspath(__file__))
RF_MODEL_PATH = os.path.join(MODEL_DIR, "rf_threat_model.pkl")
IF_MODEL_PATH = os.path.join(MODEL_DIR, "if_anomaly_model.pkl")
SCALER_PATH = os.path.join(MODEL_DIR, "scaler.pkl")

# Feature mapping
# 0: packet_size (bytes)
# 1: request_rate (req/sec)
# 2: failed_logins_count
# 3: payload_entropy (0.0 to 8.0)
# 4: unique_ports_accessed
# 5: sqli_keyword_matches
# 6: unknown_user_agent (0 or 1)

FEATURE_NAMES = [
    "packet_size",
    "request_rate",
    "failed_logins_count",
    "payload_entropy",
    "unique_ports_accessed",
    "sqli_keyword_matches",
    "unknown_user_agent"
]

LABELS = [
    "BENIGN_TRAFFIC",
    "BRUTE_FORCE",
    "SQL_INJECTION",
    "PORT_SCAN",
    "MALWARE_BEACON",
    "DATA_EXFILTRATION"
]

def generate_synthetic_dataset(n_samples=3000):
    np.random.seed(42)
    n_per_class = n_samples // len(LABELS)
    
    data = []
    labels = []

    # 1. BENIGN_TRAFFIC
    for _ in range(n_per_class):
        packet_size = np.random.normal(500, 150)
        request_rate = np.random.uniform(0.1, 5.0)
        failed_logins = np.random.choice([0, 0, 0, 1])
        entropy = np.random.uniform(2.5, 4.5)
        unique_ports = np.random.choice([1, 2])
        sqli_keywords = 0
        unknown_ua = np.random.choice([0, 0, 0, 1], p=[0.9, 0.05, 0.03, 0.02])
        data.append([max(64, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("BENIGN_TRAFFIC")

    # 2. BRUTE_FORCE
    for _ in range(n_per_class):
        packet_size = np.random.normal(300, 80)
        request_rate = np.random.uniform(15.0, 120.0)
        failed_logins = np.random.randint(5, 50)
        entropy = np.random.uniform(3.0, 4.8)
        unique_ports = 1
        sqli_keywords = 0
        unknown_ua = np.random.choice([0, 1])
        data.append([max(64, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("BRUTE_FORCE")

    # 3. SQL_INJECTION
    for _ in range(n_per_class):
        packet_size = np.random.normal(1200, 400)
        request_rate = np.random.uniform(1.0, 10.0)
        failed_logins = np.random.choice([0, 1, 2])
        entropy = np.random.uniform(5.2, 7.5)
        unique_ports = 1
        sqli_keywords = np.random.randint(1, 6)
        unknown_ua = np.random.choice([0, 1])
        data.append([max(64, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("SQL_INJECTION")

    # 4. PORT_SCAN
    for _ in range(n_per_class):
        packet_size = np.random.normal(80, 20)
        request_rate = np.random.uniform(30.0, 200.0)
        failed_logins = 0
        entropy = np.random.uniform(1.5, 3.2)
        unique_ports = np.random.randint(20, 500)
        sqli_keywords = 0
        unknown_ua = 1
        data.append([max(40, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("PORT_SCAN")

    # 5. MALWARE_BEACON
    for _ in range(n_per_class):
        packet_size = np.random.normal(250, 40)
        request_rate = np.random.uniform(0.05, 0.5)
        failed_logins = 0
        entropy = np.random.uniform(6.8, 7.9) # High encrypted payload entropy
        unique_ports = 1
        sqli_keywords = 0
        unknown_ua = 1
        data.append([max(64, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("MALWARE_BEACON")

    # 6. DATA_EXFILTRATION
    for _ in range(n_per_class):
        packet_size = np.random.normal(50000, 15000) # Massive outbound size
        request_rate = np.random.uniform(5.0, 30.0)
        failed_logins = 0
        entropy = np.random.uniform(5.5, 7.8)
        unique_ports = np.random.randint(1, 5)
        sqli_keywords = 0
        unknown_ua = np.random.choice([0, 1])
        data.append([max(1000, packet_size), request_rate, failed_logins, entropy, unique_ports, sqli_keywords, unknown_ua])
        labels.append("DATA_EXFILTRATION")

    return np.array(data), np.array(labels)

class ThreatModelEngine:
    def __init__(self):
        self.scaler = None
        self.rf_model = None
        self.if_model = None
        self.load_or_train()

    def load_or_train(self):
        if os.path.exists(RF_MODEL_PATH) and os.path.exists(IF_MODEL_PATH) and os.path.exists(SCALER_PATH):
            try:
                self.rf_model = joblib.load(RF_MODEL_PATH)
                self.if_model = joblib.load(IF_MODEL_PATH)
                self.scaler = joblib.load(SCALER_PATH)
                print("[AI-Engine] Successfully loaded existing ML models from disk.")
                return
            except Exception as e:
                print(f"[AI-Engine] Failed to load models: {e}. Retraining...")

        self.train()

    def train(self):
        print("[AI-Engine] Training new Random Forest and Isolation Forest models...")
        X, y = generate_synthetic_dataset(3600)
        
        self.scaler = StandardScaler()
        X_scaled = self.scaler.fit_transform(X)

        self.rf_model = RandomForestClassifier(
            n_estimators=100,
            max_depth=12,
            random_state=42,
            class_weight="balanced"
        )
        self.rf_model.fit(X_scaled, y)

        self.if_model = IsolationForest(
            n_estimators=100,
            contamination=0.15,
            random_state=42
        )
        self.if_model.fit(X_scaled)

        joblib.dump(self.rf_model, RF_MODEL_PATH)
        joblib.dump(self.if_model, IF_MODEL_PATH)
        joblib.dump(self.scaler, SCALER_PATH)
        print("[AI-Engine] Training complete. Models saved successfully.")

    def evaluate(self, sample_features):
        """
        sample_features: list or array of 7 float features
        returns dict with classification result
        """
        arr = np.array(sample_features).reshape(1, -1)
        arr_scaled = self.scaler.transform(arr)

        attack_type = self.rf_model.predict(arr_scaled)[0]
        probs = self.rf_model.predict_proba(arr_scaled)[0]
        confidence = float(np.max(probs) * 100.0)

        # Isolation forest score: -1 for anomaly, 1 for normal
        anomaly_flag = self.if_model.predict(arr_scaled)[0]
        anomaly_score = float(self.if_model.decision_function(arr_scaled)[0])

        is_anomaly = True if anomaly_flag == -1 else False

        # Calculate Risk Score (0 - 100)
        risk_score = 0.0
        if attack_type == "BENIGN_TRAFFIC":
            risk_score = min(25.0, (1.0 - anomaly_score) * 15.0)
            classification = "NORMAL"
            severity = "LOW"
        elif attack_type in ["PORT_SCAN", "BRUTE_FORCE"]:
            risk_score = min(75.0, 50.0 + (confidence * 0.25))
            classification = "SUSPICIOUS"
            severity = "MEDIUM" if attack_type == "PORT_SCAN" else "HIGH"
        else: # SQL_INJECTION, MALWARE_BEACON, DATA_EXFILTRATION
            risk_score = min(100.0, 75.0 + (confidence * 0.25))
            classification = "CRITICAL"
            severity = "CRITICAL"

        # Generate Explainable AI text
        explanation, mitigations = self.generate_explanation(attack_type, sample_features, risk_score, is_anomaly)

        return {
            "classification": classification,
            "attackType": attack_type,
            "severity": severity,
            "confidence": round(confidence, 2),
            "riskScore": round(risk_score, 2),
            "isAnomaly": is_anomaly,
            "anomalyScore": round(anomaly_score, 4),
            "explanation": explanation,
            "recommendedMitigations": mitigations
        }

    def generate_explanation(self, attack_type, feats, risk_score, is_anomaly):
        pkt_sz, req_rate, failed_log, entropy, ports, sqli, ua = feats
        
        mitigations = []
        if attack_type == "BENIGN_TRAFFIC":
            exp = f"Traffic pattern matches standard application operations. Entropy is normal ({entropy:.2f}) with minimal failed authentication events."
            mitigations = ["Routine monitoring active", "No immediate response required"]
        elif attack_type == "BRUTE_FORCE":
            exp = f"Detected excessive authentication failures ({failed_log} attempts) at elevated request frequency ({req_rate:.1f} req/sec)."
            mitigations = [
                "Enforce rate limiting on endpoint",
                "Trigger temporary IP block via Security Gateway",
                "Require Multi-Factor Authentication (MFA) step-up"
            ]
        elif attack_type == "SQL_INJECTION":
            exp = f"Payload payload contains {sqli} SQL query syntax pattern matches with high string entropy ({entropy:.2f}) indicative of input tampering."
            mitigations = [
                "Block request at Web Application Firewall (WAF)",
                "Sanitize incoming input vectors & audit parameterized queries",
                "Quarantine client session ID immediately"
            ]
        elif attack_type == "PORT_SCAN":
            exp = f"Reconnaissance behavior detected: client attempted connections across {ports} distinct network ports in rapid succession."
            mitigations = [
                "Blacklist origin IP at perimeter firewall",
                "Obfuscate open management ports",
                "Notify Tier 1 Security Analyst"
            ]
        elif attack_type == "MALWARE_BEACON":
            exp = f"High payload entropy ({entropy:.2f}) coupled with periodic low-frequency outbound traffic suggests encrypted Command & Control (C2) beaconing."
            mitigations = [
                "Isolate host machine from internal subnet",
                "Perform full EDR memory dump and antivirus scan",
                "Revoke user kerberos/session tokens"
            ]
        elif attack_type == "DATA_EXFILTRATION":
            exp = f"Abnormal outbound data transfer detected ({pkt_sz/1024:.1f} KB in single request), exceeding baseline variance thresholds."
            mitigations = [
                "Terminate active socket connection",
                "Enforce Data Loss Prevention (DLP) egress rules",
                "Flag account for forensic audit"
            ]
        else:
            exp = f"Anomalous traffic profile detected with risk score of {risk_score:.1f}."
            mitigations = ["Investigate suspicious network trace", "Update threat intelligence rules"]

        return exp, mitigations

engine = ThreatModelEngine()
