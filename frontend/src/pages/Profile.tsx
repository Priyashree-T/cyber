import React from 'react';
import { useAuth } from '../context/AuthContext';
import { UserCheck, Shield, Key, Building, Mail } from 'lucide-react';

export const Profile: React.FC = () => {
  const { user } = useAuth();

  return (
    <div className="space-y-6 pb-12 max-w-2xl">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <UserCheck className="h-5 w-5 text-cyber-cyan" />
          <span>Security Analyst Profile</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">Assigned Role & Security Credentials</p>
      </div>

      <div className="cyber-card p-6 rounded-xl space-y-6">
        <div className="flex items-center gap-4 border-b border-cyber-border pb-6">
          <div className="h-16 w-16 rounded-full bg-gradient-to-tr from-cyan-500 to-purple-600 p-0.5">
            <div className="h-full w-full bg-cyber-bg rounded-full flex items-center justify-center text-xl font-bold text-cyber-cyan font-mono">
              {user?.username.substring(0, 2).toUpperCase()}
            </div>
          </div>
          <div>
            <h2 className="text-lg font-bold text-white">{user?.fullName || user?.username}</h2>
            <p className="text-xs font-mono text-slate-400">{user?.department || 'SOC Threat Operations'}</p>
          </div>
        </div>

        <div className="space-y-4 text-xs font-mono">
          <div className="flex items-center justify-between p-3 rounded bg-cyber-bg border border-cyber-border">
            <span className="text-slate-400 flex items-center gap-2">
              <Mail className="h-4 w-4 text-cyber-cyan" /> Email Address:
            </span>
            <strong className="text-slate-200">{user?.email}</strong>
          </div>

          <div className="flex items-center justify-between p-3 rounded bg-cyber-bg border border-cyber-border">
            <span className="text-slate-400 flex items-center gap-2">
              <Shield className="h-4 w-4 text-rose-400" /> Assigned Roles:
            </span>
            <div className="flex gap-1">
              {user?.roles.map((r) => (
                <span key={r} className="px-2 py-0.5 rounded bg-cyber-cyan/20 text-cyber-cyan border border-cyber-cyan/30 text-[10px]">
                  {r}
                </span>
              ))}
            </div>
          </div>

          <div className="flex items-center justify-between p-3 rounded bg-cyber-bg border border-cyber-border">
            <span className="text-slate-400 flex items-center gap-2">
              <Key className="h-4 w-4 text-emerald-400" /> Token Authorization:
            </span>
            <strong className="text-emerald-400">JWT Signed Bearer Token (24h)</strong>
          </div>
        </div>
      </div>
    </div>
  );
};
