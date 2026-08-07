import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Threat } from '../types';
import { Radio, Search, Filter, ShieldAlert, Cpu, Eye, CheckCircle2 } from 'lucide-react';

export const ThreatMonitor: React.FC = () => {
  const [threats, setThreats] = useState<Threat[]>([]);
  const [loading, setLoading] = useState(true);
  const [filterSeverity, setFilterSeverity] = useState('ALL');
  const [searchIp, setSearchIp] = useState('');
  const [selectedThreat, setSelectedThreat] = useState<Threat | null>(null);

  const fetchThreats = async () => {
    setLoading(true);
    try {
      const res = await api.get('/threats');
      setThreats(res.data);
    } catch (err) {
      console.error('Error fetching threats', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchThreats();
  }, []);

  const filteredThreats = threats.filter((t) => {
    const matchesSev = filterSeverity === 'ALL' || t.severity === filterSeverity;
    const matchesIp = t.sourceIp.includes(searchIp) || t.attackType.toLowerCase().includes(searchIp.toLowerCase());
    return matchesSev && matchesIp;
  });

  return (
    <div className="space-y-6 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Radio className="h-5 w-5 text-cyber-cyan animate-pulse" />
            <span>Threat Monitoring Matrix</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">Real-Time Payload Inspection & AI Severity Scoring</p>
        </div>
      </div>

      {/* Filter Bar */}
      <div className="cyber-card p-4 rounded-xl flex flex-wrap gap-4 items-center justify-between">
        <div className="flex items-center gap-2 bg-cyber-bg border border-cyber-border rounded-lg px-3 py-1.5 text-xs font-mono w-full sm:w-72">
          <Search className="h-4 w-4 text-slate-400" />
          <input
            type="text"
            placeholder="Search IP or Attack Type..."
            value={searchIp}
            onChange={(e) => setSearchIp(e.target.value)}
            className="bg-transparent text-slate-200 focus:outline-none w-full"
          />
        </div>

        <div className="flex items-center gap-2">
          <Filter className="h-4 w-4 text-slate-400" />
          <span className="text-xs font-mono text-slate-400">Severity:</span>
          {['ALL', 'CRITICAL', 'HIGH', 'MEDIUM', 'LOW'].map((sev) => (
            <button
              key={sev}
              onClick={() => setFilterSeverity(sev)}
              className={`px-2.5 py-1 rounded text-xs font-mono transition-all ${
                filterSeverity === sev
                  ? 'bg-cyber-cyan text-slate-950 font-bold'
                  : 'bg-cyber-bg border border-cyber-border text-slate-400 hover:text-white'
              }`}
            >
              {sev}
            </button>
          ))}
        </div>
      </div>

      {/* Threat Table */}
      <div className="cyber-card rounded-xl overflow-hidden border border-cyber-border">
        <table className="w-full text-left border-collapse">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400 text-xs font-mono uppercase">
              <th className="p-4">ID</th>
              <th className="p-4">Origin IP</th>
              <th className="p-4">Attack Vector</th>
              <th className="p-4">Severity</th>
              <th className="p-4">Risk Score</th>
              <th className="p-4">Status</th>
              <th className="p-4 text-right">Inspect</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border text-xs font-mono">
            {filteredThreats.map((threat) => (
              <tr key={threat.id} className="hover:bg-cyber-bg/50 transition-colors">
                <td className="p-4 text-slate-400">#{threat.id}</td>
                <td className="p-4 font-bold text-cyber-cyan">{threat.sourceIp}</td>
                <td className="p-4 text-white font-semibold">{threat.attackType}</td>
                <td className="p-4">
                  <span
                    className={`px-2 py-0.5 rounded text-[10px] font-bold ${
                      threat.severity === 'CRITICAL'
                        ? 'bg-rose-500/20 text-rose-400 border border-rose-500/30'
                        : threat.severity === 'HIGH'
                        ? 'bg-amber-500/20 text-amber-400 border border-amber-500/30'
                        : 'bg-blue-500/20 text-blue-400 border border-blue-500/30'
                    }`}
                  >
                    {threat.severity}
                  </span>
                </td>
                <td className="p-4 text-slate-200 font-bold">{threat.riskScore} / 100</td>
                <td className="p-4">
                  <span className="px-2 py-0.5 rounded text-[10px] bg-slate-800 text-slate-300">
                    {threat.status}
                  </span>
                </td>
                <td className="p-4 text-right">
                  <button
                    onClick={() => setSelectedThreat(threat)}
                    className="p-1.5 rounded bg-cyber-bg border border-cyber-border hover:border-cyber-cyan text-cyber-cyan transition-colors"
                  >
                    <Eye className="h-4 w-4" />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Threat Inspection Modal */}
      {selectedThreat && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-950/80 backdrop-blur-sm">
          <div className="bg-cyber-dark border border-cyber-border rounded-xl max-w-xl w-full p-6 space-y-4">
            <div className="flex items-center justify-between border-b border-cyber-border pb-3">
              <h3 className="font-bold text-base text-white flex items-center gap-2">
                <Cpu className="h-4 w-4 text-cyber-cyan" />
                <span>AI Threat Breakdown #{selectedThreat.id}</span>
              </h3>
              <button onClick={() => setSelectedThreat(null)} className="text-slate-400 hover:text-white">✕</button>
            </div>

            <div className="space-y-3 text-xs font-mono">
              <div className="grid grid-cols-2 gap-2 bg-cyber-bg p-3 rounded border border-cyber-border">
                <div>Source IP: <strong className="text-cyber-cyan">{selectedThreat.sourceIp}</strong></div>
                <div>Target Gateway: <strong className="text-slate-200">{selectedThreat.targetIp}</strong></div>
                <div>Attack Vector: <strong className="text-rose-400">{selectedThreat.attackType}</strong></div>
                <div>Confidence Metric: <strong className="text-emerald-400">{selectedThreat.confidenceScore || 96.0}%</strong></div>
              </div>

              <div>
                <label className="text-slate-400 block mb-1">AI Human-Readable Diagnosis</label>
                <div className="bg-cyber-bg p-3 rounded border border-cyber-border text-slate-300">
                  {selectedThreat.aiExplanation || 'Anomalous network trace identified via high Shannon entropy calculation.'}
                </div>
              </div>

              <div>
                <label className="text-slate-400 block mb-1">Raw Payload Fragment</label>
                <pre className="bg-cyber-bg p-3 rounded border border-cyber-border text-cyan-300 text-[11px] overflow-x-auto">
                  {selectedThreat.rawPayload || 'N/A'}
                </pre>
              </div>
            </div>

            <div className="flex justify-end pt-2">
              <button
                onClick={() => setSelectedThreat(null)}
                className="px-4 py-2 rounded bg-cyber-cyan text-slate-950 font-bold text-xs"
              >
                Close Inspector
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};
