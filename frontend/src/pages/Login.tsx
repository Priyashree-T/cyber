import React, { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import { Shield, Lock, User, Key, Cpu, ArrowRight } from 'lucide-react';

export const Login: React.FC = () => {
  const { login, quickLoginAsRole } = useAuth();
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    const success = await login(username, password);
    if (!success) {
      setError('Invalid username or password. Please try again.');
    }
    setLoading(false);
  };

  const handleQuickLogin = async (role: 'admin' | 'analyst' | 'viewer') => {
    setLoading(true);
    await quickLoginAsRole(role);
    setLoading(false);
  };

  return (
    <div className="min-h-screen bg-cyber-bg flex items-center justify-center p-4 relative overflow-hidden">
      {/* Background Decorative Grids */}
      <div className="absolute inset-0 bg-[linear-gradient(to_right,#1e293b15_1px,transparent_1px),linear-gradient(to_bottom,#1e293b15_1px,transparent_1px)] bg-[size:4rem_4rem]"></div>
      
      <div className="max-w-md w-full relative z-10 space-y-6">
        {/* Brand Header */}
        <div className="text-center space-y-2">
          <div className="inline-flex h-16 w-16 items-center justify-center rounded-2xl bg-gradient-to-tr from-cyan-500 to-purple-600 p-0.5 shadow-glow-cyan">
            <div className="h-full w-full bg-cyber-bg rounded-[14px] flex items-center justify-center">
              <Shield className="h-8 w-8 text-cyber-cyan" />
            </div>
          </div>
          <h1 className="text-2xl font-extrabold text-white tracking-wider">
            SENTINEL<span className="text-cyber-cyan">SOC</span>
          </h1>
          <p className="text-xs font-mono text-slate-400">AI-Powered Cyber Threat Detection & Incident Response Platform</p>
        </div>

        {/* Login Card */}
        <div className="bg-cyber-dark/90 border border-cyber-border rounded-xl p-6 shadow-2xl space-y-6 backdrop-blur">
          <div className="flex items-center justify-between border-b border-cyber-border pb-3">
            <span className="text-xs font-mono text-slate-400 uppercase tracking-wider">Authentication Portal</span>
            <div className="flex items-center gap-1.5 text-[11px] font-mono text-emerald-400">
              <Cpu className="h-3.5 w-3.5" />
              <span>JWT RBAC Enforced</span>
            </div>
          </div>

          {error && (
            <div className="p-3 rounded bg-rose-500/10 border border-rose-500/30 text-rose-300 text-xs font-mono">
              {error}
            </div>
          )}

          <form onSubmit={handleSubmit} className="space-y-4">
            <div>
              <label className="text-xs font-mono text-slate-400 block mb-1">Username / Access ID</label>
              <div className="relative">
                <User className="h-4 w-4 absolute left-3 top-3 text-slate-500" />
                <input
                  type="text"
                  required
                  value={username}
                  onChange={(e) => setUsername(e.target.value)}
                  placeholder="e.g. admin"
                  className="w-full bg-cyber-bg border border-cyber-border rounded-lg pl-9 pr-3 py-2 text-sm text-slate-200 focus:border-cyber-cyan focus:outline-none"
                />
              </div>
            </div>

            <div>
              <label className="text-xs font-mono text-slate-400 block mb-1">Password Credentials</label>
              <div className="relative">
                <Key className="h-4 w-4 absolute left-3 top-3 text-slate-500" />
                <input
                  type="password"
                  required
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  placeholder="••••••••••••"
                  className="w-full bg-cyber-bg border border-cyber-border rounded-lg pl-9 pr-3 py-2 text-sm text-slate-200 focus:border-cyber-cyan focus:outline-none"
                />
              </div>
            </div>

            <button
              type="submit"
              disabled={loading}
              className="w-full py-2.5 rounded-lg bg-gradient-to-r from-cyan-500 to-blue-600 text-slate-950 font-bold text-sm shadow-glow-cyan hover:from-cyan-400 hover:to-blue-500 transition-all flex items-center justify-center gap-2"
            >
              {loading ? 'Authenticating...' : (
                <>
                  <span>Authenticate Session</span>
                  <ArrowRight className="h-4 w-4" />
                </>
              )}
            </button>
          </form>

          {/* Quick Demo Access Roles */}
          <div className="pt-4 border-t border-cyber-border space-y-3">
            <span className="text-[11px] font-mono text-slate-400 block text-center uppercase tracking-wider">
              Placement Demo - Quick Role Selector
            </span>
            <div className="grid grid-cols-3 gap-2">
              <button
                onClick={() => handleQuickLogin('admin')}
                className="px-2 py-2 rounded bg-rose-500/10 border border-rose-500/30 text-rose-300 text-xs font-mono font-semibold hover:bg-rose-500/20 transition-all text-center"
              >
                CISO Admin
              </button>
              <button
                onClick={() => handleQuickLogin('analyst')}
                className="px-2 py-2 rounded bg-cyan-500/10 border border-cyan-500/30 text-cyan-300 text-xs font-mono font-semibold hover:bg-cyan-500/20 transition-all text-center"
              >
                SOC Analyst
              </button>
              <button
                onClick={() => handleQuickLogin('viewer')}
                className="px-2 py-2 rounded bg-purple-500/10 border border-purple-500/30 text-purple-300 text-xs font-mono font-semibold hover:bg-purple-500/20 transition-all text-center"
              >
                Auditor
              </button>
            </div>
          </div>
        </div>

        <div className="text-center text-xs font-mono text-slate-500">
          Powered by Spring Boot 3 + FastAPI Scikit-Learn + React 19
        </div>
      </div>
    </div>
  );
};
