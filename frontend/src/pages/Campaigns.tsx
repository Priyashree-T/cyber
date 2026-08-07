import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Network, ShieldAlert, Cpu, ArrowRight, Activity, Zap, RefreshCw } from 'lucide-react';

export const Campaigns: React.FC = () => {
  const [campaigns, setCampaigns] = useState<any[]>([]);
  const [selectedCampaign, setSelectedCampaign] = useState<any | null>(null);
  const [loading, setLoading] = useState(true);
  const [analyzing, setAnalyzing] = useState(false);

  const fetchCampaigns = async () => {
    setLoading(true);
    try {
      const res = await api.get('/campaigns');
      setCampaigns(res.data);
      if (res.data && res.data.length > 0) {
        setSelectedCampaign(res.data[0]);
      }
    } catch (err) {
      console.error('Failed to load attack campaigns', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCampaigns();
  }, []);

  const triggerAnalysis = async () => {
    setAnalyzing(true);
    try {
      const res = await api.post('/campaigns/analyze');
      await fetchCampaigns();
      setSelectedCampaign(res.data);
    } catch (err) {
      console.error('Failed to run campaign analysis', err);
    } finally {
      setAnalyzing(false);
    }
  };

  return (
    <div className="space-y-6 pb-12">
      {/* Header Bar */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Network className="h-5 w-5 text-purple-400 animate-pulse" />
            <span>AI Attack Campaign & Multi-Stage Graph Detection Engine</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">
            Automated APT Attack Chain Correlation (Reconnaissance ➔ Exploitation ➔ C2 ➔ Data Exfiltration ➔ Ransomware)
          </p>
        </div>

        <button
          onClick={triggerAnalysis}
          disabled={analyzing}
          className="flex items-center gap-2 px-4 py-2 rounded-lg bg-gradient-to-r from-purple-600 to-indigo-600 text-white font-mono text-xs font-bold shadow-glow-purple hover:from-purple-500 hover:to-indigo-500 transition-all disabled:opacity-50"
        >
          <RefreshCw className={`h-4 w-4 ${analyzing ? 'animate-spin' : ''}`} />
          <span>{analyzing ? 'Building AI Graph...' : 'Run Graph Correlation'}</span>
        </button>
      </div>

      {/* Campaign Inspector Cards */}
      {selectedCampaign && (
        <div className="cyber-card p-6 rounded-xl space-y-6 border-purple-500/40">
          <div className="flex flex-wrap items-center justify-between border-b border-cyber-border pb-4 gap-4">
            <div className="flex items-center gap-3">
              <div className="p-3 rounded-lg bg-purple-500/10 text-purple-400 border border-purple-500/30">
                <ShieldAlert className="h-6 w-6" />
              </div>
              <div>
                <h3 className="font-bold text-base text-white font-mono flex items-center gap-2">
                  <span>{selectedCampaign.name}</span>
                  <span className="text-xs px-2 py-0.5 rounded bg-purple-500/20 text-purple-300 font-bold border border-purple-500/30">
                    {selectedCampaign.campaignCode}
                  </span>
                </h3>
                <span className="text-xs font-mono text-slate-400">Stage: <strong className="text-rose-400">{selectedCampaign.stage}</strong></span>
              </div>
            </div>

            <div className="flex items-center gap-6 font-mono">
              <div className="text-right">
                <span className="text-[10px] text-slate-400 uppercase block">Campaign Risk</span>
                <strong className="text-xl text-rose-400">{selectedCampaign.riskScore} / 100</strong>
              </div>
              <div className="text-right border-l border-cyber-border pl-4">
                <span className="text-[10px] text-slate-400 uppercase block">Confidence</span>
                <strong className="text-xl text-purple-400">{selectedCampaign.confidenceScore}%</strong>
              </div>
              <div className="text-right border-l border-cyber-border pl-4">
                <span className="text-[10px] text-slate-400 uppercase block">Est. Success Prob.</span>
                <strong className="text-xl text-amber-400">{selectedCampaign.estimatedSuccessProbability}%</strong>
              </div>
            </div>
          </div>

          {/* AI Graph Chain Nodes */}
          <div>
            <h4 className="text-xs font-mono text-slate-400 uppercase tracking-wider mb-3 flex items-center gap-2">
              <Zap className="h-4 w-4 text-cyber-cyan" />
              <span>Correlated Multi-Stage Attack Chain Graph</span>
            </h4>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-3">
              {selectedCampaign.attackGraph?.map((node: any, idx: number) => (
                <div key={idx} className="p-3 rounded-lg bg-cyber-bg border border-cyber-border space-y-2 font-mono text-xs hover:border-cyber-cyan/50 transition-all">
                  <div className="flex items-center justify-between text-cyber-cyan font-bold border-b border-cyber-border pb-1">
                    <span>{node.stageName}</span>
                    <span className="text-[10px] text-slate-400">#{node.threatId}</span>
                  </div>
                  <div className="text-slate-200 font-bold">{node.attackType}</div>
                  <div className="text-[11px] text-slate-400">Source: <span className="text-cyber-cyan">{node.sourceIp}</span></div>
                  <div className="flex justify-between text-[10px] pt-1">
                    <span className="text-slate-500">Target: {node.targetIp}</span>
                    <span className="text-rose-400 font-bold">Risk: {node.riskScore}</span>
                  </div>
                </div>
              ))}
            </div>
          </div>

          {/* Reasoning & Forecast */}
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 font-mono text-xs">
            <div className="p-4 rounded-lg bg-cyber-bg border border-cyber-border space-y-2">
              <h4 className="font-bold text-slate-300 uppercase text-[11px] flex items-center gap-1.5">
                <Cpu className="h-4 w-4 text-purple-400" />
                <span>AI Graph Reasoning & Justification</span>
              </h4>
              <p className="text-slate-300 leading-relaxed text-[11px]">
                {selectedCampaign.aiReasoning}
              </p>
            </div>

            <div className="p-4 rounded-lg bg-rose-500/10 border border-rose-500/30 space-y-2">
              <h4 className="font-bold text-rose-300 uppercase text-[11px] flex items-center gap-1.5">
                <Activity className="h-4 w-4 text-rose-400" />
                <span>Likely Next Escalation Vector</span>
              </h4>
              <div className="text-white font-bold text-sm text-rose-300">
                {selectedCampaign.likelyNextAttack}
              </div>
              <p className="text-slate-400 text-[11px]">
                Targeted Systems: {selectedCampaign.targetSystems}
              </p>
            </div>
          </div>
        </div>
      )}

      {/* Campaigns History Table */}
      <div className="cyber-card rounded-xl overflow-hidden font-mono text-xs">
        <div className="p-4 border-b border-cyber-border font-bold text-sm text-white flex items-center justify-between">
          <span>Active & Historical Attack Campaigns</span>
          <span className="text-slate-400 text-xs">{campaigns.length} campaigns tracked</span>
        </div>
        <table className="w-full text-left">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">Campaign Code</th>
              <th className="p-3">Campaign Name</th>
              <th className="p-3">Stage</th>
              <th className="p-3">Severity</th>
              <th className="p-3">Risk Score</th>
              <th className="p-3">Threats Correlated</th>
              <th className="p-3 text-right">Actions</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {campaigns.map((c) => (
              <tr key={c.id} className="hover:bg-cyber-bg/50 cursor-pointer" onClick={() => setSelectedCampaign(c)}>
                <td className="p-3 font-bold text-purple-400">{c.campaignCode}</td>
                <td className="p-3 text-white font-bold">{c.name}</td>
                <td className="p-3 text-rose-300">{c.stage}</td>
                <td className="p-3">
                  <span className={`px-2 py-0.5 rounded text-[10px] font-bold ${
                    c.severity === 'CRITICAL' ? 'bg-rose-500/20 text-rose-400 border border-rose-500/30' : 'bg-amber-500/20 text-amber-300'
                  }`}>
                    {c.severity}
                  </span>
                </td>
                <td className="p-3 text-rose-400 font-bold">{c.riskScore}</td>
                <td className="p-3 text-cyber-cyan">{c.threatCount} threats</td>
                <td className="p-3 text-right">
                  <button
                    onClick={(e) => { e.stopPropagation(); setSelectedCampaign(c); }}
                    className="px-3 py-1 rounded bg-purple-500/20 text-purple-300 hover:bg-purple-500/30 border border-purple-500/30 text-[11px]"
                  >
                    Inspect Graph
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
