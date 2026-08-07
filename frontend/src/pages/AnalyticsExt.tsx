import React, { useEffect, useState } from 'react';
import api from '../services/api';
import { BarChart2, Globe, Server, Activity, Flame } from 'lucide-react';
import { Bar } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  BarElement,
  Title,
  Tooltip,
  Legend
} from 'chart.js';

ChartJS.register(CategoryScale, LinearScale, BarElement, Title, Tooltip, Legend);

export const AnalyticsExt: React.FC = () => {
  const [data, setData] = useState<any | null>(null);

  useEffect(() => {
    const fetchAnalytics = async () => {
      try {
        const res = await api.get('/analytics-ext');
        setData(res.data);
      } catch (err) {
        console.error('Failed to load extended analytics', err);
      }
    };
    fetchAnalytics();
  }, []);

  const barLabels = data?.monthlyAttacks?.map((m: any) => m.month) || ['Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul'];
  const barValues = data?.monthlyAttacks?.map((m: any) => m.totalAttacks) || [320, 410, 380, 490, 560, 620];

  const barData = {
    labels: barLabels,
    datasets: [
      {
        label: 'Monthly Ingested Threats',
        data: barValues,
        backgroundColor: '#00f0ff',
        borderRadius: 4,
      },
    ],
  };

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <BarChart2 className="h-5 w-5 text-cyber-cyan" />
          <span>Extended Analytics & Threat Heatmaps</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">Monthly Trends, 24x7 Temporal Heatmap & Protocol Distribution</p>
      </div>

      {/* Monthly Bar Chart */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="font-bold text-sm text-white">Monthly Attack Progression Trend</h3>
        <div className="h-64">
          <Bar
            data={barData}
            options={{
              responsive: true,
              maintainAspectRatio: false,
              scales: {
                x: { ticks: { color: '#94a3b8', font: { family: 'JetBrains Mono' } } },
                y: { ticks: { color: '#94a3b8', font: { family: 'JetBrains Mono' } } },
              },
              plugins: { legend: { display: false } }
            }}
          />
        </div>
      </div>

      {/* 24x7 Heatmap Grid */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="font-bold text-sm text-white flex items-center gap-2">
          <Flame className="h-4 w-4 text-rose-500" />
          <span>24x7 Threat Intensity Heatmap (Day vs Hour)</span>
        </h3>

        <div className="grid grid-cols-8 gap-2 font-mono text-xs text-center">
          <div className="text-slate-500 font-bold">Hour</div>
          {['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'].map((d) => (
            <div key={d} className="text-slate-400 font-bold">{d}</div>
          ))}

          {[0, 3, 6, 9, 12, 15, 18, 21].map((hr) => (
            <React.Fragment key={hr}>
              <div className="text-slate-500 py-1.5">{hr}:00</div>
              {['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'].map((day) => {
                const cell = data?.threatHeatmap?.find((c: any) => c.dayOfWeek === day && c.hourOfDay === hr);
                const val = cell ? cell.intensity : 20;
                return (
                  <div
                    key={`${day}-${hr}`}
                    className={`py-1.5 rounded text-[10px] font-bold transition-all ${
                      val > 50
                        ? 'bg-rose-500/40 text-rose-300 border border-rose-500/50 shadow-glow-rose'
                        : val > 35
                        ? 'bg-amber-500/30 text-amber-300 border border-amber-500/40'
                        : 'bg-cyber-bg border border-cyber-border text-slate-400'
                    }`}
                  >
                    {val}
                  </div>
                );
              })}
            </React.Fragment>
          ))}
        </div>
      </div>

      {/* Distribution Splits */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6 font-mono text-xs">
        <div className="cyber-card p-6 rounded-xl space-y-3">
          <h3 className="font-bold text-sm text-white flex items-center gap-2">
            <Globe className="h-4 w-4 text-cyber-cyan" />
            <span>Threat Distribution by Country</span>
          </h3>
          <div className="space-y-2">
            {data?.threatDistributionByCountry &&
              Object.entries(data.threatDistributionByCountry).map(([country, cnt]: [string, any]) => (
                <div key={country} className="flex items-center justify-between p-2 rounded bg-cyber-bg border border-cyber-border">
                  <span className="text-slate-300">{country}</span>
                  <strong className="text-cyber-cyan">{cnt} incidents</strong>
                </div>
              ))}
          </div>
        </div>

        <div className="cyber-card p-6 rounded-xl space-y-3">
          <h3 className="font-bold text-sm text-white flex items-center gap-2">
            <Server className="h-4 w-4 text-purple-400" />
            <span>Attack Distribution by Protocol</span>
          </h3>
          <div className="space-y-2">
            {data?.attackTrendsByProtocol &&
              Object.entries(data.attackTrendsByProtocol).map(([proto, cnt]: [string, any]) => (
                <div key={proto} className="flex items-center justify-between p-2 rounded bg-cyber-bg border border-cyber-border">
                  <span className="text-slate-300">{proto}</span>
                  <strong className="text-purple-400">{cnt} packets</strong>
                </div>
              ))}
          </div>
        </div>
      </div>
    </div>
  );
};
