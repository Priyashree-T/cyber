import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { AlertItem } from '../types';
import { Bell, CheckCircle, ShieldAlert, Check, X, RefreshCw } from 'lucide-react';

export const AlertsMgmt: React.FC = () => {
  const [alerts, setAlerts] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);

  const fetchAlerts = async () => {
    setLoading(true);
    try {
      const res = await api.get('/alerts-mgmt');
      setAlerts(res.data);
    } catch (err) {
      console.error('Failed to load alerts', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAlerts();
  }, []);

  const handleLifecycle = async (id: number, status: string) => {
    try {
      await api.patch(`/alerts-mgmt/${id}/lifecycle?status=${status}`);
      fetchAlerts();
    } catch (err) {
      console.error('Failed to update alert lifecycle', err);
    }
  };

  return (
    <div className="space-y-6 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <Bell className="h-5 w-5 text-amber-400" />
            <span>Alert Lifecycle & Notification Management</span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">Triage, Acknowledge, Resolve, or Dismiss Security Alerts</p>
        </div>

        <button
          onClick={fetchAlerts}
          className="flex items-center gap-2 px-3 py-1.5 rounded-lg bg-cyber-card border border-cyber-border text-xs font-mono text-slate-300 hover:border-cyber-cyan"
        >
          <RefreshCw className={`h-3.5 w-3.5 ${loading ? 'animate-spin' : ''}`} />
          <span>Refresh Alerts</span>
        </button>
      </div>

      <div className="cyber-card rounded-xl overflow-hidden">
        <table className="w-full text-left text-xs font-mono">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">ID</th>
              <th className="p-3">Title & Description</th>
              <th className="p-3">Origin IP</th>
              <th className="p-3">Severity</th>
              <th className="p-3">Lifecycle Status</th>
              <th className="p-3 text-right">Lifecycle Actions</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {alerts.map((a) => (
              <tr key={a.id} className="hover:bg-cyber-bg/50">
                <td className="p-3 text-slate-400">#{a.id}</td>
                <td className="p-3">
                  <strong className="text-white block">{a.title}</strong>
                  <span className="text-slate-400 text-[11px]">{a.description}</span>
                </td>
                <td className="p-3 text-cyber-cyan font-bold">{a.sourceIp}</td>
                <td className="p-3">
                  <span
                    className={`px-2 py-0.5 rounded text-[10px] font-bold ${
                      a.threatLevel === 'CRITICAL' ? 'bg-rose-500/20 text-rose-400 border border-rose-500/30' : 'bg-amber-500/20 text-amber-400'
                    }`}
                  >
                    {a.threatLevel}
                  </span>
                </td>
                <td className="p-3">
                  <span className="px-2 py-0.5 rounded text-[10px] bg-slate-800 text-slate-300">
                    {a.status || (a.acknowledged ? 'ACKNOWLEDGED' : 'UNACKNOWLEDGED')}
                  </span>
                </td>
                <td className="p-3 text-right space-x-1">
                  {!a.acknowledged && (
                    <button
                      onClick={() => handleLifecycle(a.id, 'ACKNOWLEDGED')}
                      className="px-2 py-1 rounded bg-blue-500/20 text-blue-300 hover:bg-blue-500/30 text-[10px]"
                    >
                      Acknowledge
                    </button>
                  )}
                  <button
                    onClick={() => handleLifecycle(a.id, 'RESOLVED')}
                    className="px-2 py-1 rounded bg-emerald-500/20 text-emerald-300 hover:bg-emerald-500/30 text-[10px]"
                  >
                    Resolve
                  </button>
                  <button
                    onClick={() => handleLifecycle(a.id, 'DISMISSED')}
                    className="px-2 py-1 rounded bg-rose-500/20 text-rose-300 hover:bg-rose-500/30 text-[10px]"
                  >
                    Dismiss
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
