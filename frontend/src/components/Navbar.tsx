import React from 'react';
import { useAuth } from '../context/AuthContext';
import { Shield, Bell, Zap, User as UserIcon, LogOut, Activity } from 'lucide-react';

interface NavbarProps {
  onOpenSimulator: () => void;
}

export const Navbar: React.FC<NavbarProps> = ({ onOpenSimulator }) => {
  const { user, logout } = useAuth();

  const getPrimaryRoleBadge = () => {
    if (!user) return null;
    if (user.roles.includes('ROLE_ADMIN')) {
      return <span className="bg-rose-500/20 text-rose-400 border border-rose-500/30 px-2 py-0.5 rounded text-xs font-mono font-semibold">CISO ADMIN</span>;
    }
    if (user.roles.includes('ROLE_ANALYST')) {
      return <span className="bg-cyan-500/20 text-cyan-400 border border-cyan-500/30 px-2 py-0.5 rounded text-xs font-mono font-semibold">SOC ANALYST</span>;
    }
    return <span className="bg-purple-500/20 text-purple-400 border border-purple-500/30 px-2 py-0.5 rounded text-xs font-mono font-semibold">AUDITOR</span>;
  };

  return (
    <header className="h-16 border-b border-cyber-border bg-cyber-dark/80 backdrop-blur sticky top-0 z-40 flex items-center justify-between px-6">
      {/* Brand */}
      <div className="flex items-center gap-3">
        <div className="h-10 w-10 rounded-lg bg-gradient-to-tr from-cyan-600 to-purple-600 p-0.5 shadow-glow-cyan">
          <div className="h-full w-full bg-cyber-bg rounded-[7px] flex items-center justify-center">
            <Shield className="h-5 w-5 text-cyber-cyan" />
          </div>
        </div>
        <div>
          <div className="flex items-center gap-2">
            <span className="font-extrabold text-lg tracking-wider text-white">SENTINEL<span className="text-cyber-cyan">SOC</span></span>
            <span className="flex h-2 w-2 relative">
              <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-emerald-400 opacity-75"></span>
              <span className="relative inline-flex rounded-full h-2 w-2 bg-emerald-500"></span>
            </span>
          </div>
          <span className="text-[10px] font-mono text-slate-400 tracking-widest block uppercase">AI Cyber Incident Command</span>
        </div>
      </div>

      {/* Quick Action & Controls */}
      <div className="flex items-center gap-4">
        <button
          onClick={onOpenSimulator}
          className="flex items-center gap-2 bg-gradient-to-r from-cyan-500 to-blue-600 hover:from-cyan-400 hover:to-blue-500 text-slate-950 font-semibold px-4 py-2 rounded-lg text-sm transition-all shadow-glow-cyan active:scale-95"
        >
          <Zap className="h-4 w-4 fill-current" />
          <span>Simulate Cyber Threat</span>
        </button>

        {/* Live Engine Status Pill */}
        <div className="hidden md:flex items-center gap-2 px-3 py-1.5 rounded-full bg-cyber-card border border-cyber-border text-xs font-mono text-slate-300">
          <Activity className="h-3.5 w-3.5 text-cyber-cyan animate-pulse" />
          <span>AI Engine: <strong className="text-emerald-400">ONLINE (98.4%)</strong></span>
        </div>

        {/* Notifications */}
        <div className="relative">
          <button className="p-2 rounded-lg bg-cyber-card border border-cyber-border text-slate-300 hover:text-cyber-cyan hover:border-cyber-cyan transition-colors">
            <Bell className="h-4 w-4" />
            <span className="absolute -top-1 -right-1 h-4 w-4 bg-rose-500 text-white rounded-full text-[10px] font-bold flex items-center justify-center animate-pulse">2</span>
          </button>
        </div>

        {/* User Info & Logout */}
        <div className="flex items-center gap-3 border-l border-cyber-border pl-4">
          <div className="text-right hidden sm:block">
            <div className="text-sm font-semibold text-white flex items-center justify-end gap-2">
              {user?.fullName || user?.username}
              {getPrimaryRoleBadge()}
            </div>
            <div className="text-xs text-slate-400 font-mono">{user?.department || 'SOC Operations'}</div>
          </div>

          <button
            onClick={logout}
            title="Logout System"
            className="p-2 rounded-lg bg-rose-500/10 border border-rose-500/30 text-rose-400 hover:bg-rose-500/20 transition-colors"
          >
            <LogOut className="h-4 w-4" />
          </button>
        </div>
      </div>
    </header>
  );
};
