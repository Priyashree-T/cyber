import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { BlockedIP } from '../types';
import { Lock, ShieldCheck, Plus, Globe, Ban } from 'lucide-react';

export const ThreatIntel: React.FC = () => {
  const [blockedIPs, setBlockedIPs] = useState<BlockedIP[]>([]);
  const [newIp, setNewIp] = useState('');
  const [reason, setReason] = useState('');

  const fetchBlockedIPs = async () => {
    try {
      const res = await api.get('/security/blocked-ips');
      setBlockedIPs(res.data);
    } catch (err) {
      console.error('Error loading blocked IPs', err);
    }
  };

  useEffect(() => {
    fetchBlockedIPs();
  }, []);

  const handleBlockIp = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newIp) return;
    try {
      await api.post(`/security/blocked-ips?ipAddress=${newIp}&reason=${encodeURIComponent(reason || 'Manual Analyst Quarantine')}`);
      setNewIp('');
      setReason('');
      fetchBlockedIPs();
    } catch (err) {
      console.error('Failed to block IP', err);
    }
  };

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <Lock className="h-5 w-5 text-purple-400" />
          <span>Threat Intelligence & IP Blacklist</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">Perimeter Quarantine & Automated WAF Firewall Rules</p>
      </div>

      {/* Manual Quarantine Input Form */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="text-sm font-bold text-white flex items-center gap-2">
          <Ban className="h-4 w-4 text-rose-500" />
          <span>Quarantine Origin IP Address</span>
        </h3>

        <form onSubmit={handleBlockIp} className="grid grid-cols-1 sm:grid-cols-3 gap-3">
          <input
            type="text"
            placeholder="IP Address (e.g. 185.220.101.9)"
            value={newIp}
            onChange={(e) => setNewIp(e.target.value)}
            className="bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-xs font-mono text-white focus:border-cyber-cyan focus:outline-none"
          />
          <input
            type="text"
            placeholder="Quarantine Reason / Justification"
            value={reason}
            onChange={(e) => setReason(e.target.value)}
            className="bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-xs font-mono text-white focus:border-cyber-cyan focus:outline-none"
          />
          <button
            type="submit"
            className="bg-gradient-to-r from-rose-500 to-purple-600 text-white font-bold text-xs rounded px-4 py-2 hover:from-rose-600 hover:to-purple-700 transition-all flex items-center justify-center gap-2"
          >
            <Plus className="h-4 w-4" />
            <span>Apply Firewall Block</span>
          </button>
        </form>
      </div>

      {/* Active Blacklisted IPs Table */}
      <div className="cyber-card rounded-xl overflow-hidden">
        <div className="p-4 border-b border-cyber-border font-bold text-sm text-white">Active Firewall Blacklist Rules</div>
        <table className="w-full text-left text-xs font-mono">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">IP Address</th>
              <th className="p-3">Quarantine Justification</th>
              <th className="p-3">Issuer</th>
              <th className="p-3">Status</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {blockedIPs.map((ip) => (
              <tr key={ip.id} className="hover:bg-cyber-bg/50">
                <td className="p-3 text-rose-400 font-bold">{ip.ipAddress}</td>
                <td className="p-3 text-slate-300">{ip.reason}</td>
                <td className="p-3 text-slate-400">{ip.blockedBy || 'AI Engine'}</td>
                <td className="p-3">
                  <span className="px-2 py-0.5 rounded text-[10px] bg-rose-500/20 text-rose-400 border border-rose-500/30">
                    BLOCKED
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
