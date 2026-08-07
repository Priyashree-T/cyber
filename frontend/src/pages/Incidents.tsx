import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { Incident } from '../types';
import { AlertTriangle, Plus, CheckCircle, Clock, UserCheck, ShieldAlert } from 'lucide-react';

export const Incidents: React.FC = () => {
  const [incidents, setIncidents] = useState<Incident[]>([]);
  const [loading, setLoading] = useState(true);

  const fetchIncidents = async () => {
    setLoading(true);
    try {
      const res = await api.get('/incidents');
      setIncidents(res.data);
    } catch (err) {
      console.error('Error fetching incidents', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchIncidents();
  }, []);

  const updateStatus = async (id: number, newStatus: string) => {
    try {
      await api.patch(`/incidents/${id}/status?status=${newStatus}`);
      fetchIncidents();
    } catch (err) {
      console.error('Failed to update status', err);
    }
  };

  const statusColumns = ['OPEN', 'IN_PROGRESS', 'RESOLVED', 'CLOSED'];

  return (
    <div className="space-y-6 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <AlertTriangle className="h-5 w-5 text-amber-400" />
            <span>Incident Response Kanban</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">Triage, Assign, and Resolve Cyber Incidents</p>
        </div>
      </div>

      {/* Kanban Grid */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        {statusColumns.map((col) => {
          const colIncidents = incidents.filter((i) => i.status === col);
          return (
            <div key={col} className="cyber-card p-4 rounded-xl space-y-3 min-h-[500px]">
              <div className="flex items-center justify-between border-b border-cyber-border pb-2">
                <span className="text-xs font-mono font-bold text-white tracking-wider">{col}</span>
                <span className="text-xs font-mono px-2 py-0.5 rounded bg-cyber-bg text-slate-400">
                  {colIncidents.length}
                </span>
              </div>

              <div className="space-y-3">
                {colIncidents.map((inc) => (
                  <div key={inc.id} className="p-3 rounded-lg bg-cyber-bg border border-cyber-border space-y-2">
                    <div className="flex items-center justify-between">
                      <span className="text-[10px] font-mono text-cyan-400 font-bold">{inc.incidentCode}</span>
                      <span
                        className={`text-[9px] px-1.5 py-0.5 rounded font-mono font-bold ${
                          inc.severity === 'CRITICAL' ? 'bg-rose-500/20 text-rose-400' : 'bg-amber-500/20 text-amber-400'
                        }`}
                      >
                        {inc.severity}
                      </span>
                    </div>

                    <h4 className="text-xs font-semibold text-white">{inc.title}</h4>
                    <p className="text-[11px] text-slate-400 line-clamp-2">{inc.description}</p>

                    <div className="pt-2 border-t border-cyber-border/50 flex items-center justify-between text-[10px] font-mono">
                      <span className="text-slate-400">Assignee: <strong className="text-slate-200">{inc.assignedTo}</strong></span>

                      {col === 'OPEN' && (
                        <button
                          onClick={() => updateStatus(inc.id, 'IN_PROGRESS')}
                          className="px-2 py-1 rounded bg-blue-500/20 text-blue-300 hover:bg-blue-500/30"
                        >
                          Triage
                        </button>
                      )}
                      {col === 'IN_PROGRESS' && (
                        <button
                          onClick={() => updateStatus(inc.id, 'RESOLVED')}
                          className="px-2 py-1 rounded bg-emerald-500/20 text-emerald-300 hover:bg-emerald-500/30"
                        >
                          Resolve
                        </button>
                      )}
                    </div>
                  </div>
                ))}
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};
