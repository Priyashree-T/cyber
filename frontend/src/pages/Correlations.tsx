import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Layers, ShieldCheck, Cpu, RefreshCw, AlertCircle, FileSearch, HardDrive } from 'lucide-react';

export const Correlations: React.FC = () => {
  const [correlations, setCorrelations] = useState<any[]>([]);
  const [selectedCorrelation, setSelectedCorrelation] = useState<any | null>(null);
  const [loading, setLoading] = useState(true);
  const [analyzing, setAnalyzing] = useState(false);

  const fetchCorrelations = async () => {
    setLoading(true);
    try {
      const res = await api.get('/correlations');
      setCorrelations(res.data);
      if (res.data && res.data.length > 0) {
        setSelectedCorrelation(res.data[0]);
      }
    } catch (err) {
      console.error('Failed to load threat correlations', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCorrelations();
  }, []);

  const triggerAnalysis = async () => {
    setAnalyzing(true);
    try {
      const res = await api.post('/correlations/analyze');
      await fetchCorrelations();
      setSelectedCorrelation(res.data);
    } catch (err) {
      console.error('Failed to run correlation analysis', err);
    } finally {
      setAnalyzing(false);
    }
  };

  return (
    <div className="space-y-6 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Layers className="h-5 w-5 text-cyber-cyan animate-pulse" />
            <span>AI Threat Correlation & Cluster Analysis Engine</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">
            Multi-Dimensional Threat Clustering Across Source IP, Destination, MITRE Technique & Temporal Windows
          </p>
        </div>

        <button
          onClick={triggerAnalysis}
          disabled={analyzing}
          className="flex items-center gap-2 px-4 py-2 rounded-lg bg-gradient-to-r from-cyan-600 to-blue-600 text-white font-mono text-xs font-bold shadow-glow-cyan hover:from-cyan-500 hover:to-blue-500 transition-all disabled:opacity-50"
        >
          <RefreshCw className={`h-4 w-4 ${analyzing ? 'animate-spin' : ''}`} />
          <span>{analyzing ? 'Correlating Telemetry...' : 'Run Correlation Analysis'}</span>
        </button>
      </div>

      {/* Selected Correlation Inspector */}
      {selectedCorrelation && (
        <div className="cyber-card p-6 rounded-xl space-y-6 border-cyber-cyan/40">
          <div className="flex flex-wrap items-center justify-between border-b border-cyber-border pb-4 gap-4">
            <div className="flex items-center gap-3">
              <div className="p-3 rounded-lg bg-cyber-cyan/10 text-cyber-cyan border border-cyber-cyan/30">
                <FileSearch className="h-6 w-6" />
              </div>
              <div>
                <h3 className="font-bold text-base text-white font-mono flex items-center gap-2">
                  <span>{selectedCorrelation.clusterName}</span>
                  <span className="text-xs px-2 py-0.5 rounded bg-cyber-cyan/20 text-cyber-cyan font-bold border border-cyber-cyan/30">
                    {selectedCorrelation.correlationCode}
                  </span>
                </h3>
                <span className="text-xs font-mono text-slate-400">Cluster Type: <strong className="text-emerald-400">{selectedCorrelation.clusterType}</strong></span>
              </div>
            </div>

            <div className="flex items-center gap-6 font-mono">
              <div className="text-right">
                <span className="text-[10px] text-slate-400 uppercase block">Correlation Score</span>
                <strong className="text-xl text-cyber-cyan">{selectedCorrelation.correlationScore} / 100</strong>
              </div>
              <div className="text-right border-l border-cyber-border pl-4">
                <span className="text-[10px] text-slate-400 uppercase block">Confidence</span>
                <strong className="text-xl text-emerald-400">{selectedCorrelation.confidenceScore}%</strong>
              </div>
              <div className="text-right border-l border-cyber-border pl-4">
                <span className="text-[10px] text-slate-400 uppercase block">Correlated Events</span>
                <strong className="text-xl text-purple-400">{selectedCorrelation.relatedThreatIds?.length || 0} threats</strong>
              </div>
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 font-mono text-xs">
            <div className="p-4 rounded-lg bg-cyber-bg border border-cyber-border space-y-2">
              <h4 className="font-bold text-slate-300 uppercase text-[11px] flex items-center gap-1.5">
                <Cpu className="h-4 w-4 text-cyber-cyan" />
                <span>AI Correlation Explanation</span>
              </h4>
              <p className="text-slate-300 leading-relaxed text-[11px]">
                {selectedCorrelation.correlationExplanation}
              </p>
              <div className="pt-2 text-slate-400 text-[10px]">
                Primary Origin IP: <strong className="text-cyber-cyan">{selectedCorrelation.primarySourceIp}</strong> | Target: <strong className="text-slate-200">{selectedCorrelation.primaryTargetIp}</strong>
              </div>
            </div>

            <div className="p-4 rounded-lg bg-emerald-500/10 border border-emerald-500/30 space-y-2">
              <h4 className="font-bold text-emerald-300 uppercase text-[11px] flex items-center gap-1.5">
                <ShieldCheck className="h-4 w-4 text-emerald-400" />
                <span>Recommended Investigation Procedure</span>
              </h4>
              <pre className="whitespace-pre-wrap text-emerald-300 leading-relaxed text-[11px] font-mono">
                {selectedCorrelation.recommendedInvestigation}
              </pre>
            </div>
          </div>
        </div>
      )}

      {/* Correlations History Table */}
      <div className="cyber-card rounded-xl overflow-hidden font-mono text-xs">
        <div className="p-4 border-b border-cyber-border font-bold text-sm text-white flex items-center justify-between">
          <span>Identified Threat Clusters</span>
          <span className="text-slate-400 text-xs">{correlations.length} clusters active</span>
        </div>
        <table className="w-full text-left">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">Code</th>
              <th className="p-3">Cluster Name</th>
              <th className="p-3">Cluster Type</th>
              <th className="p-3">Origin IP</th>
              <th className="p-3">Correlation Score</th>
              <th className="p-3">Confidence</th>
              <th className="p-3 text-right">Actions</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {correlations.map((c) => (
              <tr key={c.id} className="hover:bg-cyber-bg/50 cursor-pointer" onClick={() => setSelectedCorrelation(c)}>
                <td className="p-3 font-bold text-cyber-cyan">{c.correlationCode}</td>
                <td className="p-3 text-white font-bold">{c.clusterName}</td>
                <td className="p-3 text-purple-300">{c.clusterType}</td>
                <td className="p-3 text-slate-300 font-bold">{c.primarySourceIp}</td>
                <td className="p-3 text-rose-400 font-bold">{c.correlationScore}</td>
                <td className="p-3 text-emerald-400 font-bold">{c.confidenceScore}%</td>
                <td className="p-3 text-right">
                  <button
                    onClick={(e) => { e.stopPropagation(); setSelectedCorrelation(c); }}
                    className="px-3 py-1 rounded bg-cyber-cyan/20 text-cyber-cyan hover:bg-cyber-cyan/30 border border-cyber-cyan/30 text-[11px]"
                  >
                    Inspect Cluster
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
