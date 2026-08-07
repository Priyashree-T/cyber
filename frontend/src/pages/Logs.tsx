import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Terminal, ShieldCheck, Cpu, Lock, Radio, Database } from 'lucide-react';

export const Logs: React.FC = () => {
  const [logs, setLogs] = useState<any | null>(null);
  const [activeTab, setActiveTab] = useState<'AUDIT' | 'ATTACK' | 'FIREWALL' | 'AI_DECISION'>('AUDIT');

  useEffect(() => {
    const fetchLogs = async () => {
      try {
        const res = await api.get('/logs/unified');
        setLogs(res.data);
      } catch (err) {
        console.error('Failed to load unified logs', err);
      }
    };
    fetchLogs();
  }, []);

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <Terminal className="h-5 w-5 text-cyber-cyan" />
          <span>Unified Enterprise Compliance & AI Decision Logs</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">User Audit Logs, Attack Telemetry, Firewall Rules & AI Model Decision Traces</p>
      </div>

      {/* Tabs */}
      <div className="flex gap-2 border-b border-cyber-border pb-3">
        {[
          { key: 'AUDIT', label: 'User Audit Logs', icon: ShieldCheck },
          { key: 'ATTACK', label: 'Attack Telemetry Logs', icon: Radio },
          { key: 'FIREWALL', label: 'Firewall Block Logs', icon: Lock },
          { key: 'AI_DECISION', label: 'AI Decision Traces', icon: Cpu },
        ].map((tab) => {
          const Icon = tab.icon;
          return (
            <button
              key={tab.key}
              onClick={() => setActiveTab(tab.key as any)}
              className={`flex items-center gap-2 px-4 py-2 rounded-lg text-xs font-mono font-semibold transition-all ${
                activeTab === tab.key
                  ? 'bg-gradient-to-r from-cyber-cyan/20 to-cyber-purple/20 text-cyber-cyan border border-cyber-cyan/40 shadow-glow-cyan'
                  : 'bg-cyber-dark text-slate-400 border border-cyber-border hover:text-white'
              }`}
            >
              <Icon className="h-4 w-4" />
              <span>{tab.label}</span>
            </button>
          );
        })}
      </div>

      {/* Log Output Table */}
      <div className="cyber-card rounded-xl overflow-hidden font-mono text-xs">
        {activeTab === 'AUDIT' && (
          <table className="w-full text-left">
            <thead>
              <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
                <th className="p-3">User</th>
                <th className="p-3">Action</th>
                <th className="p-3">Resource Target</th>
                <th className="p-3">Client IP</th>
                <th className="p-3">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-cyber-border">
              {logs?.userAuditLogs?.map((log: any, idx: number) => (
                <tr key={idx} className="hover:bg-cyber-bg/50">
                  <td className="p-3 text-cyber-cyan font-bold">{log.username}</td>
                  <td className="p-3 text-white">{log.action}</td>
                  <td className="p-3 text-slate-300">{log.resource}</td>
                  <td className="p-3 text-slate-400">{log.clientIp}</td>
                  <td className="p-3 text-emerald-400">{log.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}

        {activeTab === 'ATTACK' && (
          <table className="w-full text-left">
            <thead>
              <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
                <th className="p-3">Log Type</th>
                <th className="p-3">Origin IP</th>
                <th className="p-3">Port</th>
                <th className="p-3">Entropy</th>
                <th className="p-3">Payload Fragment</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-cyber-border">
              {logs?.attackThreatLogs?.map((log: any, idx: number) => (
                <tr key={idx} className="hover:bg-cyber-bg/50">
                  <td className="p-3 text-rose-400 font-bold">{log.logType}</td>
                  <td className="p-3 text-cyber-cyan">{log.sourceIp}</td>
                  <td className="p-3 text-slate-300">{log.portAccessed || '80'}</td>
                  <td className="p-3 text-amber-400">{log.payloadEntropy || 4.2}</td>
                  <td className="p-3 text-slate-400 truncate max-w-xs">{log.payload}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}

        {activeTab === 'FIREWALL' && (
          <table className="w-full text-left">
            <thead>
              <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
                <th className="p-3">Blocked IP</th>
                <th className="p-3">Quarantine Justification</th>
                <th className="p-3">Issuer</th>
                <th className="p-3">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-cyber-border">
              {logs?.firewallQuarantineLogs?.map((log: any, idx: number) => (
                <tr key={idx} className="hover:bg-cyber-bg/50">
                  <td className="p-3 text-rose-400 font-bold">{log.ipAddress}</td>
                  <td className="p-3 text-slate-300">{log.reason}</td>
                  <td className="p-3 text-slate-400">{log.blockedBy}</td>
                  <td className="p-3 text-rose-400">ACTIVE BLOCK</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}

        {activeTab === 'AI_DECISION' && (
          <table className="w-full text-left">
            <thead>
              <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
                <th className="p-3">Classification</th>
                <th className="p-3">Attack Vector</th>
                <th className="p-3">Confidence</th>
                <th className="p-3">Risk Score</th>
                <th className="p-3">Anomaly</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-cyber-border">
              {logs?.aiDecisionLogs?.map((log: any, idx: number) => (
                <tr key={idx} className="hover:bg-cyber-bg/50">
                  <td className="p-3 text-cyber-cyan font-bold">{log.classification}</td>
                  <td className="p-3 text-white">{log.attackType}</td>
                  <td className="p-3 text-emerald-400">{log.confidence}%</td>
                  <td className="p-3 text-rose-400">{log.riskScore}</td>
                  <td className="p-3">{log.isAnomaly ? 'YES' : 'NO'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
};
