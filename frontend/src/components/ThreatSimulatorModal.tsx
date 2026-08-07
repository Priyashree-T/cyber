import React, { useState } from 'react';
import { X, Zap, Cpu, AlertTriangle, ShieldCheck, CheckCircle2 } from 'lucide-react';
import api from '../services/api';

interface ThreatSimulatorModalProps {
  isOpen: boolean;
  onClose: () => void;
  onThreatSimulated?: () => void;
}

export const ThreatSimulatorModal: React.FC<ThreatSimulatorModalProps> = ({
  isOpen,
  onClose,
  onThreatSimulated,
}) => {
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState<any>(null);

  // Form State
  const [sourceIp, setSourceIp] = useState('185.220.101.45');
  const [packetSize, setPacketSize] = useState(1250);
  const [requestRate, setRequestRate] = useState(8.5);
  const [failedLoginsCount, setFailedLoginsCount] = useState(0);
  const [payloadEntropy, setPayloadEntropy] = useState(6.4);
  const [uniquePortsAccessed, setUniquePortsAccessed] = useState(1);
  const [sqliKeywordMatches, setSqliKeywordMatches] = useState(3);
  const [rawPayload, setRawPayload] = useState("SELECT * FROM users WHERE username='admin' AND '1'='1'");

  if (!isOpen) return null;

  const applyPreset = (preset: string) => {
    setResult(null);
    if (preset === 'SQLI') {
      setSourceIp('185.220.101.99');
      setPacketSize(1420);
      setRequestRate(4.0);
      setFailedLoginsCount(0);
      setPayloadEntropy(7.2);
      setUniquePortsAccessed(1);
      setSqliKeywordMatches(4);
      setRawPayload("GET /api/v1/auth?user=admin' UNION SELECT null, @@version, database()--");
    } else if (preset === 'BRUTE_FORCE') {
      setSourceIp('45.147.229.88');
      setPacketSize(280);
      setRequestRate(85.0);
      setFailedLoginsCount(28);
      setPayloadEntropy(3.8);
      setUniquePortsAccessed(1);
      setSqliKeywordMatches(0);
      setRawPayload("POST /api/v1/auth/login [Credential stuffing sequence]");
    } else if (preset === 'PORT_SCAN') {
      setSourceIp('198.51.100.12');
      setPacketSize(64);
      setRequestRate(140.0);
      setFailedLoginsCount(0);
      setPayloadEntropy(2.1);
      setUniquePortsAccessed(180);
      setSqliKeywordMatches(0);
      setRawPayload("SYN Probe across TCP range 20-443");
    } else if (preset === 'MALWARE_BEACON') {
      setSourceIp('103.253.42.50');
      setPacketSize(240);
      setRequestRate(0.1);
      setFailedLoginsCount(0);
      setPayloadEntropy(7.8);
      setUniquePortsAccessed(1);
      setSqliKeywordMatches(0);
      setRawPayload("Periodic TLS heartbeat POST to C2 domain https://cmd-gate.sec/beacon");
    }
  };

  const handleSimulate = async () => {
    setLoading(true);
    setResult(null);
    try {
      const res = await api.post('/threats/simulate', {
        sourceIp,
        packetSize,
        requestRate,
        failedLoginsCount,
        payloadEntropy,
        uniquePortsAccessed,
        sqliKeywordMatches,
        unknownUserAgent: 1,
        rawPayload,
      });
      setResult(res.data);
      if (onThreatSimulated) onThreatSimulated();
    } catch (err: any) {
      console.error('Simulation error:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-950/80 backdrop-blur-sm animate-fade-in">
      <div className="bg-cyber-dark border border-cyber-border rounded-xl max-w-2xl w-full p-6 shadow-2xl relative space-y-6">
        {/* Header */}
        <div className="flex items-center justify-between border-b border-cyber-border pb-4">
          <div className="flex items-center gap-3">
            <div className="p-2 rounded-lg bg-cyber-cyan/10 text-cyber-cyan border border-cyber-cyan/30">
              <Zap className="h-5 w-5" />
            </div>
            <div>
              <h3 className="text-lg font-bold text-white">AI Cyber Threat Simulator</h3>
              <p className="text-xs text-slate-400">Inject traffic parameters to trigger real-time AI ML threat prediction.</p>
            </div>
          </div>
          <button onClick={onClose} className="text-slate-400 hover:text-white">
            <X className="h-5 w-5" />
          </button>
        </div>

        {/* Quick Presets Buttons */}
        <div className="space-y-2">
          <label className="text-xs font-mono text-slate-400 uppercase tracking-wider">Quick Attack Presets:</label>
          <div className="grid grid-cols-2 sm:grid-cols-4 gap-2">
            <button
              onClick={() => applyPreset('SQLI')}
              className="px-3 py-2 rounded-lg bg-rose-500/10 border border-rose-500/30 text-rose-300 text-xs font-semibold hover:bg-rose-500/20 transition-all text-left"
            >
              SQL Injection
            </button>
            <button
              onClick={() => applyPreset('BRUTE_FORCE')}
              className="px-3 py-2 rounded-lg bg-amber-500/10 border border-amber-500/30 text-amber-300 text-xs font-semibold hover:bg-amber-500/20 transition-all text-left"
            >
              Brute Force Auth
            </button>
            <button
              onClick={() => applyPreset('PORT_SCAN')}
              className="px-3 py-2 rounded-lg bg-blue-500/10 border border-blue-500/30 text-blue-300 text-xs font-semibold hover:bg-blue-500/20 transition-all text-left"
            >
              Nmap Port Scan
            </button>
            <button
              onClick={() => applyPreset('MALWARE_BEACON')}
              className="px-3 py-2 rounded-lg bg-purple-500/10 border border-purple-500/30 text-purple-300 text-xs font-semibold hover:bg-purple-500/20 transition-all text-left"
            >
              Malware C2 Beacon
            </button>
          </div>
        </div>

        {/* Form Inputs */}
        <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 text-xs font-mono">
          <div>
            <label className="text-slate-400 block mb-1">Source Origin IP</label>
            <input
              type="text"
              value={sourceIp}
              onChange={(e) => setSourceIp(e.target.value)}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
          <div>
            <label className="text-slate-400 block mb-1">Packet Size (Bytes)</label>
            <input
              type="number"
              value={packetSize}
              onChange={(e) => setPacketSize(Number(e.target.value))}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
          <div>
            <label className="text-slate-400 block mb-1">Request Frequency (req/s)</label>
            <input
              type="number"
              value={requestRate}
              onChange={(e) => setRequestRate(Number(e.target.value))}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
          <div>
            <label className="text-slate-400 block mb-1">Failed Auth Attempts</label>
            <input
              type="number"
              value={failedLoginsCount}
              onChange={(e) => setFailedLoginsCount(Number(e.target.value))}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
          <div>
            <label className="text-slate-400 block mb-1">Payload Shannon Entropy (0-8)</label>
            <input
              type="number"
              step="0.1"
              value={payloadEntropy}
              onChange={(e) => setPayloadEntropy(Number(e.target.value))}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
          <div>
            <label className="text-slate-400 block mb-1">Unique Ports Attempted</label>
            <input
              type="number"
              value={uniquePortsAccessed}
              onChange={(e) => setUniquePortsAccessed(Number(e.target.value))}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-slate-200 focus:border-cyber-cyan focus:outline-none"
            />
          </div>
        </div>

        <div>
          <label className="text-slate-400 block mb-1 text-xs font-mono">Raw Payload / Inspection String</label>
          <input
            type="text"
            value={rawPayload}
            onChange={(e) => setRawPayload(e.target.value)}
            className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-xs font-mono text-cyan-300 focus:border-cyber-cyan focus:outline-none"
          />
        </div>

        {/* AI Output Result Box */}
        {result && (
          <div className="p-4 rounded-lg bg-cyber-bg border border-cyber-cyan/40 space-y-2 animate-fade-in">
            <div className="flex items-center justify-between">
              <div className="flex items-center gap-2">
                <Cpu className="h-4 w-4 text-cyber-cyan animate-pulse" />
                <span className="font-bold text-sm text-white">AI Classification Result:</span>
                <span
                  className={`px-2 py-0.5 rounded text-xs font-mono font-bold ${
                    result.severity === 'CRITICAL'
                      ? 'bg-rose-500/20 text-rose-400 border border-rose-500/40'
                      : result.severity === 'HIGH'
                      ? 'bg-amber-500/20 text-amber-400 border border-amber-500/40'
                      : 'bg-emerald-500/20 text-emerald-400 border border-emerald-500/40'
                  }`}
                >
                  {result.attackType} ({result.severity})
                </span>
              </div>
              <span className="text-xs font-mono text-slate-400">Risk Score: <strong className="text-cyber-cyan">{result.riskScore}/100</strong></span>
            </div>

            <p className="text-xs text-slate-300 bg-cyber-card p-2 rounded border border-cyber-border">
              {result.aiExplanation}
            </p>
          </div>
        )}

        {/* Action Controls */}
        <div className="flex justify-end gap-3 pt-2 border-t border-cyber-border">
          <button
            onClick={onClose}
            className="px-4 py-2 rounded-lg bg-cyber-card border border-cyber-border text-slate-300 hover:text-white text-sm"
          >
            Close
          </button>
          <button
            onClick={handleSimulate}
            disabled={loading}
            className="px-6 py-2 rounded-lg bg-gradient-to-r from-cyan-500 to-blue-600 text-slate-950 font-bold text-sm shadow-glow-cyan hover:from-cyan-400 hover:to-blue-500 transition-all flex items-center gap-2"
          >
            {loading ? (
              <span>Evaluating ML Model...</span>
            ) : (
              <>
                <Zap className="h-4 w-4 fill-current" />
                <span>Run AI Analysis</span>
              </>
            )}
          </button>
        </div>
      </div>
    </div>
  );
};
