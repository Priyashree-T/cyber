import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { DashboardStats } from '../types';
import {
  ShieldAlert,
  AlertOctagon,
  Flame,
  Activity,
  Lock,
  ArrowUpRight,
  RefreshCw,
  Zap,
  TrendingUp,
  Clock
} from 'lucide-react';
import { Doughnut, Line } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  ArcElement,
  Tooltip,
  Legend,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Filler
} from 'chart.js';

ChartJS.register(
  ArcElement,
  Tooltip,
  Legend,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  Title,
  Filler
);

export const Dashboard: React.FC = () => {
  const [stats, setStats] = useState<DashboardStats | null>(null);
  const [loading, setLoading] = useState(true);

  const fetchStats = async () => {
    setLoading(true);
    try {
      const res = await api.get('/analytics/dashboard');
      setStats(res.data);
    } catch (err) {
      console.error('Failed to fetch dashboard stats', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchStats();
    const interval = setInterval(fetchStats, 10000); // Auto refresh every 10s
    return () => clearInterval(interval);
  }, []);

  if (loading && !stats) {
    return (
      <div className="flex items-center justify-center h-96 text-cyber-cyan font-mono animate-pulse">
        Initializing SOC Radar Metrics...
      </div>
    );
  }

  // Attack Category Doughnut Chart Config
  const attackLabels = Object.keys(stats?.attackCategories || { 'SQLi': 4, 'BruteForce': 3, 'PortScan': 2 });
  const attackValues = Object.values(stats?.attackCategories || { 'SQLi': 4, 'BruteForce': 3, 'PortScan': 2 });

  const doughnutData = {
    labels: attackLabels,
    datasets: [
      {
        data: attackValues,
        backgroundColor: ['#f43f5e', '#f59e0b', '#3b82f6', '#9d4edd', '#10b981'],
        borderColor: '#0d1322',
        borderWidth: 2,
      },
    ],
  };

  // Timeline Line Chart Config
  const timelineTimes = stats?.threatTimeline?.map((t) => t.time) || ['12:00', '12:15', '12:30', '12:45', '13:00'];
  const timelineScores = stats?.threatTimeline?.map((t) => t.riskScore) || [45, 88, 62, 95, 76];

  const lineData = {
    labels: timelineTimes,
    datasets: [
      {
        fill: true,
        label: 'Threat Risk Score Variance',
        data: timelineScores,
        borderColor: '#00f0ff',
        backgroundColor: 'rgba(0, 240, 255, 0.1)',
        tension: 0.4,
        pointBackgroundColor: '#00f0ff',
      },
    ],
  };

  return (
    <div className="space-y-6 pb-12">
      {/* Header Bar */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-xl font-bold text-white flex items-center gap-2">
            <span>SOC Command Dashboard</span>
            <span className="text-xs font-mono px-2 py-0.5 rounded bg-cyber-cyan/10 border border-cyber-cyan/30 text-cyber-cyan">
              REAL-TIME
            </span>
          </h1>
          <p className="text-xs text-slate-400 font-mono">Live Network Activity Monitoring & AI Anomaly Detection Engine</p>
        </div>

        <button
          onClick={fetchStats}
          className="flex items-center gap-2 px-3 py-1.5 rounded-lg bg-cyber-card border border-cyber-border text-xs font-mono text-slate-300 hover:border-cyber-cyan transition-colors"
        >
          <RefreshCw className={`h-3.5 w-3.5 ${loading ? 'animate-spin' : ''}`} />
          <span>Refresh Radar</span>
        </button>
      </div>

      {/* Top 5 Stat Cards */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-5 gap-4">
        {/* Total Threats */}
        <div className="cyber-card p-4 rounded-xl relative overflow-hidden group">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-mono">Total Threats</span>
            <ShieldAlert className="h-4 w-4 text-cyber-cyan" />
          </div>
          <div className="text-2xl font-extrabold text-white font-mono">{stats?.totalThreats || 0}</div>
          <div className="text-[11px] text-emerald-400 font-mono flex items-center gap-1 mt-1">
            <TrendingUp className="h-3 w-3" />
            <span>+12.4% vs last 24h</span>
          </div>
        </div>

        {/* Today Threats */}
        <div className="cyber-card p-4 rounded-xl relative overflow-hidden group">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-mono">Today's Ingest</span>
            <Activity className="h-4 w-4 text-blue-400" />
          </div>
          <div className="text-2xl font-extrabold text-white font-mono">{stats?.todayThreats || 0}</div>
          <div className="text-[11px] text-slate-400 font-mono mt-1">Active stream</div>
        </div>

        {/* Critical Threats */}
        <div className="cyber-card p-4 rounded-xl border-rose-500/30 relative overflow-hidden group">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-mono text-rose-400">Critical Threats</span>
            <Flame className="h-4 w-4 text-rose-500 animate-pulse" />
          </div>
          <div className="text-2xl font-extrabold text-rose-400 font-mono">{stats?.criticalThreats || 0}</div>
          <div className="text-[11px] text-rose-300/80 font-mono mt-1">Requires Immediate Mitigation</div>
        </div>

        {/* Open Incidents */}
        <div className="cyber-card p-4 rounded-xl relative overflow-hidden group">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-mono">Open Incidents</span>
            <AlertOctagon className="h-4 w-4 text-amber-400" />
          </div>
          <div className="text-2xl font-extrabold text-amber-400 font-mono">{stats?.openIncidents || 0}</div>
          <div className="text-[11px] text-slate-400 font-mono mt-1">Analyst Triaging</div>
        </div>

        {/* Blocked IPs */}
        <div className="cyber-card p-4 rounded-xl relative overflow-hidden group">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-mono">Active Blocked IPs</span>
            <Lock className="h-4 w-4 text-purple-400" />
          </div>
          <div className="text-2xl font-extrabold text-purple-400 font-mono">{stats?.activeBlockedIPs || 0}</div>
          <div className="text-[11px] text-slate-400 font-mono mt-1">Perimeter Firewall</div>
        </div>
      </div>

      {/* Middle Row: Risk Gauge + Charts */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Risk Gauge Card */}
        <div className="cyber-card p-6 rounded-xl space-y-4 flex flex-col justify-between">
          <div>
            <div className="flex items-center justify-between">
              <h3 className="font-bold text-sm text-white">Overall Threat Level Gauge</h3>
              <span className="text-xs font-mono text-slate-400">AI Risk Index</span>
            </div>
            <p className="text-xs text-slate-400 mt-1">Calculated via composite anomaly scores & severity metrics.</p>
          </div>

          <div className="flex flex-col items-center justify-center my-4 relative">
            <div className="text-4xl font-extrabold font-mono text-cyber-cyan glow-text-cyan">
              {stats?.overallRiskGauge || 72.5}
            </div>
            <div className="text-xs font-mono text-rose-400 uppercase tracking-widest mt-1 font-bold">
              ELEVATED RISK LEVEL
            </div>
            {/* Meter Bar */}
            <div className="w-full bg-slate-800 h-3 rounded-full overflow-hidden mt-4">
              <div
                className="h-full bg-gradient-to-r from-emerald-500 via-amber-500 to-rose-500 transition-all duration-1000"
                style={{ width: `${stats?.overallRiskGauge || 72.5}%` }}
              ></div>
            </div>
          </div>

          <div className="grid grid-cols-3 gap-2 text-center text-xs font-mono pt-3 border-t border-cyber-border">
            <div>
              <span className="text-slate-400 block text-[10px]">Normal</span>
              <strong className="text-emerald-400">0 - 30</strong>
            </div>
            <div>
              <span className="text-slate-400 block text-[10px]">Suspicious</span>
              <strong className="text-amber-400">31 - 70</strong>
            </div>
            <div>
              <span className="text-slate-400 block text-[10px]">Critical</span>
              <strong className="text-rose-400">71 - 100</strong>
            </div>
          </div>
        </div>

        {/* Attack Category Doughnut */}
        <div className="cyber-card p-6 rounded-xl space-y-4">
          <div className="flex items-center justify-between">
            <h3 className="font-bold text-sm text-white">Attack Vector Distribution</h3>
            <span className="text-xs font-mono text-slate-400">ML Category Breakdown</span>
          </div>
          <div className="h-56 flex items-center justify-center">
            <Doughnut
              data={doughnutData}
              options={{
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                  legend: { position: 'bottom', labels: { color: '#94a3b8', font: { family: 'JetBrains Mono', size: 11 } } }
                }
              }}
            />
          </div>
        </div>

        {/* Timeline Line Chart */}
        <div className="cyber-card p-6 rounded-xl space-y-4">
          <div className="flex items-center justify-between">
            <h3 className="font-bold text-sm text-white">Threat Severity Timeline</h3>
            <span className="text-xs font-mono text-slate-400">Temporal Risk Variance</span>
          </div>
          <div className="h-56 flex items-center justify-center">
            <Line
              data={lineData}
              options={{
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                  x: { ticks: { color: '#64748b', font: { family: 'JetBrains Mono', size: 10 } }, grid: { color: '#1e2942' } },
                  y: { ticks: { color: '#64748b', font: { family: 'JetBrains Mono', size: 10 } }, grid: { color: '#1e2942' } }
                },
                plugins: { legend: { display: false } }
              }}
            />
          </div>
        </div>
      </div>

      {/* Bottom Section: Live Alerts Stream Ticker */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <div className="flex items-center justify-between border-b border-cyber-border pb-3">
          <div className="flex items-center gap-2">
            <Zap className="h-4 w-4 text-cyber-cyan" />
            <h3 className="font-bold text-sm text-white">Live Threat Stream & Real-Time Alerts</h3>
          </div>
          <span className="text-xs font-mono text-slate-400">Auto-Refreshed Stream</span>
        </div>

        <div className="space-y-3 max-h-64 overflow-y-auto pr-2">
          {stats?.recentAlerts?.map((alert) => (
            <div
              key={alert.id}
              className="p-3 rounded-lg bg-cyber-bg border border-cyber-border flex items-center justify-between hover:border-cyber-cyan/40 transition-colors"
            >
              <div className="flex items-center gap-3">
                <span
                  className={`px-2 py-0.5 rounded text-[10px] font-mono font-bold ${
                    alert.threatLevel === 'CRITICAL'
                      ? 'bg-rose-500/20 text-rose-400 border border-rose-500/30'
                      : 'bg-amber-500/20 text-amber-400 border border-amber-500/30'
                  }`}
                >
                  {alert.threatLevel}
                </span>
                <div>
                  <h4 className="text-xs font-semibold text-white">{alert.title}</h4>
                  <p className="text-[11px] text-slate-400 font-mono">{alert.description}</p>
                </div>
              </div>

              <div className="text-right font-mono text-xs">
                <span className="text-cyber-cyan block">{alert.sourceIp}</span>
                <span className="text-[10px] text-slate-400 flex items-center justify-end gap-1">
                  <Clock className="h-3 w-3" />
                  {alert.createdAt?.split('T')[1]?.substring(0, 5) || '12:00'}
                </span>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};
