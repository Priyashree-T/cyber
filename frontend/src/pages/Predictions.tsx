import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Cpu, TrendingUp, ShieldAlert, ArrowRight, CheckCircle2 } from 'lucide-react';

export const Predictions: React.FC = () => {
  const [summary, setSummary] = useState<any | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPredictions = async () => {
      setLoading(true);
      try {
        const res = await api.get('/predictions/summary');
        setSummary(res.data);
      } catch (err) {
        console.error('Failed to load predictions', err);
      } finally {
        setLoading(false);
      }
    };
    fetchPredictions();
  }, []);

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <TrendingUp className="h-5 w-5 text-cyber-cyan animate-pulse" />
          <span>AI Prediction & Future Threat Forecasting Engine</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">Kill-Chain Sequence Prediction & Automated Countermeasure Recommendations</p>
      </div>

      {/* Overview Cards */}
      <div className="grid grid-cols-1 sm:grid-cols-4 gap-4 font-mono">
        <div className="cyber-card p-4 rounded-xl">
          <span className="text-xs text-slate-400 block">Total Evaluations</span>
          <strong className="text-2xl text-white">{summary?.totalPredictions || 0}</strong>
        </div>
        <div className="cyber-card p-4 rounded-xl">
          <span className="text-xs text-slate-400 block">Normal Baseline</span>
          <strong className="text-2xl text-emerald-400">{summary?.normalCount || 0}</strong>
        </div>
        <div className="cyber-card p-4 rounded-xl">
          <span className="text-xs text-slate-400 block">Suspicious Vector</span>
          <strong className="text-2xl text-amber-400">{summary?.suspiciousCount || 0}</strong>
        </div>
        <div className="cyber-card p-4 rounded-xl border-rose-500/30">
          <span className="text-xs text-rose-400 block">Critical Threshold</span>
          <strong className="text-2xl text-rose-400">{summary?.criticalCount || 0}</strong>
        </div>
      </div>

      {/* Forecast Cards List */}
      <div className="space-y-4">
        <h3 className="text-sm font-bold text-white font-mono flex items-center gap-2">
          <Cpu className="h-4 w-4 text-cyber-cyan" />
          <span>Predicted Follow-Up Attack Sequences</span>
        </h3>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {summary?.recentForecasts?.map((fc: any, idx: number) => (
            <div key={idx} className="cyber-card p-5 rounded-xl space-y-3 border-cyber-border hover:border-cyber-cyan/40 transition-colors">
              <div className="flex items-center justify-between font-mono text-xs border-b border-cyber-border pb-2">
                <span className="text-white font-bold">{fc.currentAttackType}</span>
                <div className="flex items-center gap-2">
                  <ArrowRight className="h-4 w-4 text-cyber-cyan" />
                  <span className="text-rose-400 font-bold">{fc.predictedNextAttackType}</span>
                </div>
              </div>

              <div className="flex items-center justify-between text-xs font-mono">
                <span className="text-slate-400">Future Risk Trend: <strong className="text-rose-400">{fc.futureRiskTrend}</strong></span>
                <span className="text-slate-400">Est. Window: <strong className="text-cyber-cyan">{fc.estimatedTimeToNextAttackHours} hrs</strong></span>
              </div>

              <p className="text-xs text-slate-300 bg-cyber-bg p-3 rounded border border-cyber-border font-mono">
                {fc.explanation}
              </p>

              <div>
                <span className="text-[10px] font-mono text-slate-400 uppercase tracking-wider block mb-1">Recommended Countermeasures:</span>
                <ul className="space-y-1">
                  {fc.recommendedCountermeasures?.map((cm: string, i: number) => (
                    <li key={i} className="text-[11px] font-mono text-emerald-300 flex items-center gap-1.5">
                      <CheckCircle2 className="h-3.5 w-3.5 text-emerald-400 shrink-0" />
                      <span>{cm}</span>
                    </li>
                  ))}
                </ul>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};
