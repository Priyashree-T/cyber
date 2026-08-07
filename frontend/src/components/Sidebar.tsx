import React from 'react';
import { NavLink } from 'react-router-dom';
import {
  LayoutDashboard,
  Cpu,
  Network,
  Layers,
  Clock,
  Radio,
  AlertTriangle,
  Lock,
  FileText,
  UserCheck,
  Settings,
  ShieldCheck,
  Terminal
} from 'lucide-react';
import { useAuth } from '../context/AuthContext';

export const Sidebar: React.FC = () => {
  const { hasRole } = useAuth();

  const navItems = [
    { label: 'SOC Dashboard', path: '/', icon: LayoutDashboard, role: 'ROLE_VIEWER' },
    { label: 'AI Intelligence Engine', path: '/ai-intelligence', icon: Cpu, role: 'ROLE_VIEWER' },
    { label: 'AI Attack Campaigns', path: '/campaigns', icon: Network, role: 'ROLE_VIEWER' },
    { label: 'AI Threat Correlation', path: '/correlations', icon: Layers, role: 'ROLE_VIEWER' },
    { label: 'SOC Event Timeline', path: '/timeline', icon: Clock, role: 'ROLE_VIEWER' },
    { label: 'Future Prediction Engine', path: '/predictions', icon: Terminal, role: 'ROLE_VIEWER' },
    { label: 'Extended Analytics', path: '/analytics-ext', icon: Radio, role: 'ROLE_VIEWER' },
    { label: 'Threat Monitor', path: '/threats', icon: Radio, role: 'ROLE_VIEWER' },
    { label: 'Incident Response', path: '/incidents', icon: AlertTriangle, role: 'ROLE_VIEWER' },
    { label: 'Alert Management', path: '/alerts-mgmt', icon: Radio, role: 'ROLE_ANALYST' },
    { label: 'Threat Intel & IPs', path: '/intel', icon: Lock, role: 'ROLE_VIEWER' },
    { label: 'Compliance & AI Logs', path: '/logs', icon: ShieldCheck, role: 'ROLE_ADMIN' },
    { label: 'Reports & Export', path: '/reports', icon: FileText, role: 'ROLE_ANALYST' },
    { label: 'Admin & Audit Trail', path: '/admin', icon: ShieldCheck, role: 'ROLE_ADMIN' },
    { label: 'User Profile', path: '/profile', icon: UserCheck, role: 'ROLE_VIEWER' },
    { label: 'Settings', path: '/settings', icon: Settings, role: 'ROLE_VIEWER' },
  ];

  return (
    <aside className="w-64 bg-cyber-dark/95 border-r border-cyber-border min-h-[calc(100vh-4rem)] p-4 flex flex-col justify-between">
      <div className="space-y-1">
        <div className="px-3 py-2 text-[10px] font-mono font-bold tracking-widest text-slate-500 uppercase">
          Command Center Navigation
        </div>

        {navItems.map((item) => {
          if (item.role && !hasRole(item.role)) return null;
          const Icon = item.icon;
          return (
            <NavLink
              key={item.path}
              to={item.path}
              className={({ isActive }) =>
                `flex items-center gap-3 px-3 py-2.5 rounded-lg text-sm font-medium transition-all ${
                  isActive
                    ? 'bg-gradient-to-r from-cyber-cyan/20 to-cyber-purple/20 text-cyber-cyan border border-cyber-cyan/40 shadow-glow-cyan'
                    : 'text-slate-400 hover:text-slate-200 hover:bg-cyber-card'
                }`
              }
            >
              <Icon className="h-4 w-4" />
              <span>{item.label}</span>
            </NavLink>
          );
        })}
      </div>

      {/* Cyber SOC System Specs Info Box */}
      <div className="p-3 rounded-lg bg-cyber-bg border border-cyber-border space-y-2">
        <div className="flex items-center gap-2 text-xs font-mono text-slate-400">
          <Terminal className="h-3.5 w-3.5 text-cyber-cyan" />
          <span>SOC Kernel v3.4.1</span>
        </div>
        <div className="text-[11px] text-slate-400">
          Scikit-Learn ML Model: <span className="text-emerald-400">RandomForest v1.3</span>
        </div>
        <div className="w-full bg-slate-800 h-1.5 rounded-full overflow-hidden">
          <div className="bg-gradient-to-r from-cyan-500 to-purple-500 h-full w-[84%] animate-pulse"></div>
        </div>
        <div className="text-[10px] font-mono text-slate-400 text-right">System Load: 24.8%</div>
      </div>
    </aside>
  );
};
