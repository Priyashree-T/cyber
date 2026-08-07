import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Clock, ShieldAlert, CheckCircle, ArrowRight, UserCheck, AlertTriangle } from 'lucide-react';

export const Timeline: React.FC = () => {
  const [incidentId, setIncidentId] = useState<number>(1);
  const [timelineData, setTimelineData] = useState<any | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchTimeline = async () => {
      setLoading(true);
      try {
        const res = await api.get(`/timeline/incident/${incidentId}`);
        setTimelineData(res.data);
      } catch (err) {
        console.error('Failed to load incident timeline', err);
      } finally {
        setLoading(false);
      }
    };
    fetchTimeline();
  }, [incidentId]);

  return (
    <div className="space-y-6 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Clock className="h-5 w-5 text-cyber-cyan animate-pulse" />
            <span>SOC Event Lifecycle & Incident Timeline Engine</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">
            Reconstructed Chronological Event Progression (Threat Detected ➔ Alert ➔ Campaign ➔ Incident ➔ Containment ➔ Closure)
          </p>
        </div>

        <div className="flex items-center gap-2 font-mono text-xs">
          <span className="text-slate-400">Incident Ticket ID:</span>
          <select
            value={incidentId}
            onChange={(e) => setIncidentId(Number(e.target.value))}
            className="bg-cyber-bg border border-cyber-border rounded px-3 py-1 text-white font-bold"
          >
            <option value={1}>Incident Ticket #1</option>
            <option value={2}>Incident Ticket #2</option>
            <option value={3}>Incident Ticket #3</option>
          </select>
        </div>
      </div>

      {timelineData && (
        <div className="cyber-card p-6 rounded-xl space-y-6 border-cyber-cyan/40">
          <div className="flex items-center justify-between border-b border-cyber-border pb-4 font-mono">
            <div>
              <h3 className="font-bold text-base text-white flex items-center gap-2">
                <span>{timelineData.incidentCode}</span>
                <span className="text-xs px-2 py-0.5 rounded bg-rose-500/20 text-rose-300 font-bold border border-rose-500/30">
                  {timelineData.severity}
                </span>
              </h3>
              <span className="text-xs text-slate-400">Lifecycle Status: <strong className="text-cyber-cyan">{timelineData.currentStatus}</strong></span>
            </div>

            <div className="text-right">
              <span className="text-[10px] text-slate-400 uppercase block">Events Reconstructed</span>
              <strong className="text-xl text-emerald-400">{timelineData.timeline?.length || 0} events</strong>
            </div>
          </div>

          {/* Chronological Event Stepper */}
          <div className="space-y-4 font-mono">
            {timelineData.timeline?.map((evt: any, idx: number) => (
              <div key={idx} className="flex gap-4 items-start">
                <div className="flex flex-col items-center">
                  <div className="p-2 rounded-full bg-cyber-cyan/20 border border-cyber-cyan text-cyber-cyan shadow-glow-cyan shrink-0">
                    <CheckCircle className="h-4 w-4" />
                  </div>
                  {idx < timelineData.timeline.length - 1 && (
                    <div className="w-0.5 h-12 bg-cyber-border my-1"></div>
                  )}
                </div>

                <div className="flex-1 p-4 rounded-lg bg-cyber-bg border border-cyber-border space-y-1.5 hover:border-cyber-cyan/40 transition-all">
                  <div className="flex items-center justify-between text-xs">
                    <span className="font-bold text-cyber-cyan uppercase">{evt.eventType}</span>
                    <span className="text-[10px] text-slate-500">{evt.timestamp}</span>
                  </div>
                  <div className="text-sm font-bold text-white">{evt.title}</div>
                  <p className="text-xs text-slate-300">{evt.description}</p>
                  <div className="text-[10px] text-slate-400 pt-1">Actor: <span className="text-purple-300">{evt.actor}</span></div>
                </div>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
};
