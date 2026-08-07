import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Cpu, ShieldAlert, Zap, Layers, Activity, CheckCircle, HelpCircle } from 'lucide-react';

export const AiIntelligence: React.FC = () => {
  const [mitreMatrix, setMitreMatrix] = useState<any[]>([]);
  const [timeline, setTimeline] = useState<any[]>([]);
  const [selectedThreatId, setSelectedThreatId] = useState<number | null>(1);
  const [explainDetail, setExplainDetail] = useState<any | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      try {
        const [matrixRes, timelineRes] = await Promise.all([
          api.get('/ai/mitre/matrix'),
          api.get('/ai/timeline'),
        ]);
        setMitreMatrix(matrixRes.data);
        setTimeline(timelineRes.data);
        if (timelineRes.data && timelineRes.data.length > 0) {
          setSelectedThreatId(timelineRes.data[0].threatId);
        }
      } catch (err) {
        console.error('Failed to load AI Intelligence data', err);
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, []);

  useEffect(() => {
    if (!selectedThreatId) return;
    const fetchExplain = async () => {
      try {
        const res = await api.get(`/ai/explain/${selectedThreatId}`);
        setExplainDetail(res.data);
      } catch (err) {
        console.error('Failed to load threat explanation', err);
      }
    };
    fetchExplain();
  }, [selectedThreatId]);

  return (
    <div className="space-y-6 pb-12">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Cpu className="h-5 w-5 text-cyber-cyan animate-pulse" />
            <span>AI Intelligence Engine & MITRE ATT&CK Framework</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">
            Explainable AI (XAI) Diagnosis, Feature Importances, Risk & Confidence Metrics, Recommendation Engine & Timelines
          </p>
        </div>
      </div>

      {/* Top Split: Selected Threat XAI Inspector */}
      {explainDetail && (
        <div className="cyber-card p-6 rounded-xl space-y-6 border-cyber-cyan/40">
          <div className="flex items-center justify-between border-b border-cyber-border pb-4">
            <div className="flex items-center gap-3">
              <div className="p-2.5 rounded-lg bg-cyber-cyan/10 text-cyber-cyan border border-cyber-cyan/30">
                <ShieldAlert className="h-6 w-6" />
              </div>
              <div>
                <h3 className="font-bold text-base text-white">
                  Explainable AI Diagnosis - Threat #{explainDetail.threatId} ({explainDetail.attackType})
                </h3>
                <span className="text-xs font-mono text-slate-400">Origin IP: {explainDetail.sourceIp}</span>
              </div>
            </div>

            {/* Score Pill Badges */}
            <div className="flex items-center gap-4">
              <div className="text-right">
                <span className="text-[10px] font-mono text-slate-400 block uppercase">AI Risk Score</span>
                <strong className="text-xl font-mono text-rose-400">{explainDetail.riskScore} / 100</strong>
              </div>
              <div className="text-right border-l border-cyber-border pl-4">
                <span className="text-[10px] font-mono text-slate-400 block uppercase">Threat Confidence</span>
                <strong className="text-xl font-mono text-cyber-cyan">{explainDetail.confidenceScore}%</strong>
              </div>
            </div>
          </div>

          <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
            {/* Left: Diagnosis & XAI Feature Importances */}
            <div className="space-y-4">
              <div>
                <h4 className="text-xs font-mono text-slate-400 uppercase tracking-wider mb-2">Human-Readable Diagnosis</h4>
                <div className="p-3 rounded-lg bg-cyber-bg border border-cyber-border text-xs text-slate-200 leading-relaxed font-mono">
                  {explainDetail.aiExplanation}
                </div>
              </div>

              <div>
                <h4 className="text-xs font-mono text-slate-400 uppercase tracking-wider mb-2">XAI Feature Importance Weights</h4>
                <div className="space-y-2 bg-cyber-bg p-3 rounded-lg border border-cyber-border">
                  {explainDetail.featureImportanceScores &&
                    Object.entries(explainDetail.featureImportanceScores).map(([feat, val]: [string, any]) => (
                      <div key={feat} className="space-y-1">
                        <div className="flex justify-between text-[11px] font-mono text-slate-300">
                          <span>{feat}</span>
                          <span className="text-cyber-cyan">{(val * 100).toFixed(0)}%</span>
                        </div>
                        <div className="w-full bg-slate-800 h-1.5 rounded-full overflow-hidden">
                          <div
                            className="bg-gradient-to-r from-cyan-500 to-purple-500 h-full rounded-full"
                            style={{ width: `${val * 100}%` }}
                          ></div>
                        </div>
                      </div>
                    ))}
                </div>
              </div>
            </div>

            {/* Right: Recommendation Engine & MITRE Tactic */}
            <div className="space-y-4">
              <div>
                <h4 className="text-xs font-mono text-slate-400 uppercase tracking-wider mb-2">Recommendation Engine Mitigations</h4>
                <ul className="space-y-2">
                  {explainDetail.recommendedMitigations?.map((rec: string, idx: number) => (
                    <li key={idx} className="p-2.5 rounded-lg bg-cyber-bg border border-cyber-border flex items-center gap-2 text-xs font-mono text-emerald-300">
                      <CheckCircle className="h-4 w-4 text-emerald-400 shrink-0" />
                      <span>{rec}</span>
                    </li>
                  ))}
                </ul>
              </div>

              {explainDetail.mitreMapping && (
                <div className="p-3 rounded-lg bg-purple-500/10 border border-purple-500/30 space-y-2">
                  <div className="flex items-center justify-between text-xs font-mono">
                    <span className="text-purple-300 font-bold">MITRE ATT&CK Mapping</span>
                    <span className="px-2 py-0.5 rounded bg-purple-500/20 text-purple-200">{explainDetail.mitreMapping.tacticId} - {explainDetail.mitreMapping.tacticName}</span>
                  </div>
                  <div className="text-xs font-mono text-slate-200">
                    Technique: <strong>{explainDetail.mitreMapping.techniqueId} - {explainDetail.mitreMapping.techniqueName}</strong>
                  </div>
                  <p className="text-[11px] text-slate-400">{explainDetail.mitreMapping.description}</p>
                </div>
              )}
            </div>
          </div>
        </div>
      )}

      {/* MITRE ATT&CK Matrix Grid */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="text-sm font-bold text-white flex items-center gap-2">
          <Layers className="h-4 w-4 text-purple-400" />
          <span>MITRE ATT&CK Enterprise Matrix</span>
        </h3>

        <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-3">
          {mitreMatrix.map((tactic) => (
            <div key={tactic.tacticId} className="p-3 rounded-lg bg-cyber-bg border border-cyber-border space-y-2">
              <div className="text-xs font-mono font-bold text-cyber-cyan border-b border-cyber-border pb-1">
                {tactic.tacticId}: {tactic.tacticName}
              </div>
              <div className="space-y-1.5">
                {tactic.techniques?.map((tech: any) => (
                  <div key={tech.techniqueId} className="p-2 rounded bg-cyber-card border border-cyber-border text-[11px] font-mono space-y-1">
                    <div className="text-rose-400 font-bold">{tech.techniqueId}</div>
                    <div className="text-slate-200">{tech.techniqueName}</div>
                    <div className="text-[9px] text-slate-500">Kill-Chain: {tech.killChainPhase}</div>
                  </div>
                ))}
              </div>
            </div>
          ))}
        </div>
      </div>

      {/* Threat Timeline */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="text-sm font-bold text-white flex items-center gap-2">
          <Activity className="h-4 w-4 text-blue-400" />
          <span>Reconstructed Threat Timeline</span>
        </h3>

        <div className="space-y-3">
          {timeline.map((entry) => (
            <div
              key={entry.threatId}
              onClick={() => setSelectedThreatId(entry.threatId)}
              className={`p-3 rounded-lg border transition-all cursor-pointer flex items-center justify-between font-mono text-xs ${
                selectedThreatId === entry.threatId
                  ? 'bg-cyber-cyan/10 border-cyber-cyan text-white shadow-glow-cyan'
                  : 'bg-cyber-bg border-cyber-border text-slate-300 hover:border-slate-500'
              }`}
            >
              <div className="flex items-center gap-3">
                <span className="text-slate-400 text-[10px]">{entry.timestamp?.split('T')[1]?.substring(0, 8) || '12:00:00'}</span>
                <span className="font-bold text-cyber-cyan">{entry.sourceIp}</span>
                <span className="font-bold text-white">{entry.attackType}</span>
              </div>

              <div className="flex items-center gap-3">
                <span className="text-rose-400 font-bold">Risk: {entry.riskScore}</span>
                <span className="px-2 py-0.5 rounded text-[10px] bg-slate-800">{entry.severity}</span>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};
