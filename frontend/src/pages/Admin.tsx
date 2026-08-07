import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { ShieldCheck, Terminal, UserCheck, Activity } from 'lucide-react';

export const Admin: React.FC = () => {
  const [auditLogs, setAuditLogs] = useState<any[]>([]);

  useEffect(() => {
    const fetchAuditLogs = async () => {
      try {
        const res = await api.get('/audit-logs');
        setAuditLogs(res.data);
      } catch (err) {
        console.error('Error fetching audit logs', err);
      }
    };
    fetchAuditLogs();
  }, []);

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <ShieldCheck className="h-5 w-5 text-rose-500" />
          <span>Admin & Compliance Audit Trail</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">System Integrity Monitoring & Analyst Operation Audit</p>
      </div>

      <div className="cyber-card rounded-xl overflow-hidden">
        <div className="p-4 border-b border-cyber-border font-bold text-sm text-white flex items-center justify-between">
          <span>System Operation Audit Log</span>
          <span className="text-xs font-mono text-emerald-400">SOC Integrity: SECURE</span>
        </div>
        <table className="w-full text-left text-xs font-mono">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">ID</th>
              <th className="p-3">User</th>
              <th className="p-3">Action</th>
              <th className="p-3">Target Resource</th>
              <th className="p-3">Client IP</th>
              <th className="p-3">Status</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {auditLogs.map((log) => (
              <tr key={log.id} className="hover:bg-cyber-bg/50">
                <td className="p-3 text-slate-400">#{log.id}</td>
                <td className="p-3 text-cyber-cyan font-bold">{log.username}</td>
                <td className="p-3 text-white">{log.action}</td>
                <td className="p-3 text-slate-300">{log.resource}</td>
                <td className="p-3 text-slate-400">{log.clientIp}</td>
                <td className="p-3">
                  <span className="px-2 py-0.5 rounded text-[10px] bg-emerald-500/20 text-emerald-400 border border-emerald-500/30">
                    {log.status}
                  </span>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
