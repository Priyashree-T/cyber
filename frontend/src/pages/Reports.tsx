import React, { useEffect, useState } from 'react';
import { FileText, Download, Clock, Calendar, FileSpreadsheet, Plus, CheckCircle2 } from 'lucide-react';
import api from '../services/api';

export const Reports: React.FC = () => {
  const [history, setHistory] = useState<any[]>([]);
  const [scheduleFormat, setScheduleFormat] = useState<'PDF' | 'CSV'>('PDF');
  const [scheduleFreq, setScheduleFreq] = useState<'DAILY' | 'WEEKLY' | 'MONTHLY'>('DAILY');
  const [scheduleMsg, setScheduleMsg] = useState(false);

  const fetchHistory = async () => {
    try {
      const res = await api.get('/reports/history');
      setHistory(res.data);
    } catch (err) {
      console.error('Failed to fetch report history', err);
    }
  };

  useEffect(() => {
    fetchHistory();
  }, []);

  const downloadReport = async (type: 'pdf' | 'csv') => {
    try {
      const response = await api.get(`/reports/export/${type}`, {
        responseType: 'blob',
      });
      const url = window.URL.createObjectURL(new Blob([response.data]));
      const link = document.createElement('a');
      link.href = url;
      link.setAttribute('download', `sentinel_threat_report.${type}`);
      document.body.appendChild(link);
      link.click();
      link.remove();
    } catch (err) {
      console.error(`Failed to download ${type} report`, err);
    }
  };

  const handleSchedule = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.post(`/reports/schedule?fileFormat=${scheduleFormat}&frequency=${scheduleFreq}&reportType=EXECUTIVE`);
      setScheduleMsg(true);
      fetchHistory();
      setTimeout(() => setScheduleMsg(false), 3000);
    } catch (err) {
      console.error('Failed to schedule report', err);
    }
  };

  return (
    <div className="space-y-6 pb-12">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <FileText className="h-5 w-5 text-cyber-cyan" />
          <span>Executive Security Reports & Automation Hub</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">PDF Executive Summaries, Excel Data Dumps & Scheduled Report Automation</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {/* PDF Executive Report Card */}
        <div className="cyber-card p-6 rounded-xl space-y-4 border-cyber-cyan/30">
          <div className="flex items-center gap-3">
            <div className="p-3 rounded-lg bg-cyber-cyan/10 text-cyber-cyan border border-cyber-cyan/30">
              <FileText className="h-6 w-6" />
            </div>
            <div>
              <h3 className="font-bold text-base text-white">Executive PDF Audit Report</h3>
              <p className="text-xs text-slate-400 font-mono">Formal CISO audit summary containing threat vectors & risk scores.</p>
            </div>
          </div>

          <p className="text-xs text-slate-300 bg-cyber-bg p-3 rounded border border-cyber-border font-mono">
            Generates a formatted PDF document containing top 20 recent threats, risk score variance, and AI mitigation steps.
          </p>

          <button
            onClick={() => downloadReport('pdf')}
            className="w-full py-2.5 rounded-lg bg-gradient-to-r from-cyan-500 to-blue-600 text-slate-950 font-bold text-xs shadow-glow-cyan hover:from-cyan-400 hover:to-blue-500 transition-all flex items-center justify-center gap-2"
          >
            <Download className="h-4 w-4" />
            <span>Download PDF Report</span>
          </button>
        </div>

        {/* CSV Data Dump Card */}
        <div className="cyber-card p-6 rounded-xl space-y-4 border-purple-500/30">
          <div className="flex items-center gap-3">
            <div className="p-3 rounded-lg bg-purple-500/10 text-purple-400 border border-purple-500/30">
              <FileSpreadsheet className="h-6 w-6" />
            </div>
            <div>
              <h3 className="font-bold text-base text-white">Raw Threat Data CSV / Excel Export</h3>
              <p className="text-xs text-slate-400 font-mono">Spreadsheet compatible raw threat telemetry dataset.</p>
            </div>
          </div>

          <p className="text-xs text-slate-300 bg-cyber-bg p-3 rounded border border-cyber-border font-mono">
            Exports raw threat logs including source IP, attack vector, timestamps, and severity classifications.
          </p>

          <button
            onClick={() => downloadReport('csv')}
            className="w-full py-2.5 rounded-lg bg-gradient-to-r from-purple-500 to-indigo-600 text-white font-bold text-xs shadow-glow-purple hover:from-purple-400 hover:to-indigo-500 transition-all flex items-center justify-center gap-2"
          >
            <Download className="h-4 w-4" />
            <span>Download CSV / Excel Spreadsheet</span>
          </button>
        </div>
      </div>

      {/* Schedule Automation Section */}
      <div className="cyber-card p-6 rounded-xl space-y-4">
        <h3 className="text-sm font-bold text-white flex items-center gap-2">
          <Calendar className="h-4 w-4 text-cyber-cyan" />
          <span>Schedule Automated Compliance Reports</span>
        </h3>

        {scheduleMsg && (
          <div className="p-3 rounded bg-emerald-500/10 border border-emerald-500/30 text-emerald-400 text-xs font-mono flex items-center gap-2">
            <CheckCircle2 className="h-4 w-4" />
            <span>Report schedule rule created and saved to audit registry.</span>
          </div>
        )}

        <form onSubmit={handleSchedule} className="grid grid-cols-1 sm:grid-cols-3 gap-3">
          <div>
            <label className="text-xs font-mono text-slate-400 block mb-1">Format</label>
            <select
              value={scheduleFormat}
              onChange={(e) => setScheduleFormat(e.target.value as any)}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-xs font-mono text-white focus:outline-none"
            >
              <option value="PDF">PDF Audit Report</option>
              <option value="CSV">CSV / Excel Telemetry Data</option>
            </select>
          </div>

          <div>
            <label className="text-xs font-mono text-slate-400 block mb-1">Frequency</label>
            <select
              value={scheduleFreq}
              onChange={(e) => setScheduleFreq(e.target.value as any)}
              className="w-full bg-cyber-bg border border-cyber-border rounded px-3 py-2 text-xs font-mono text-white focus:outline-none"
            >
              <option value="DAILY">Daily at 00:00 UTC</option>
              <option value="WEEKLY">Weekly (Mondays)</option>
              <option value="MONTHLY">Monthly (1st of Month)</option>
            </select>
          </div>

          <div className="flex items-end">
            <button
              type="submit"
              className="w-full bg-gradient-to-r from-emerald-500 to-teal-600 text-white font-bold text-xs rounded px-4 py-2.5 hover:from-emerald-400 hover:to-teal-500 transition-all flex items-center justify-center gap-2"
            >
              <Plus className="h-4 w-4" />
              <span>Create Schedule Rule</span>
            </button>
          </div>
        </form>
      </div>

      {/* Generated Report History Table */}
      <div className="cyber-card rounded-xl overflow-hidden font-mono text-xs">
        <div className="p-4 border-b border-cyber-border font-bold text-sm text-white flex items-center justify-between">
          <span>Report Archive & Audit History</span>
          <span className="text-slate-400 text-xs">{history.length} reports generated</span>
        </div>
        <table className="w-full text-left">
          <thead>
            <tr className="bg-cyber-bg border-b border-cyber-border text-slate-400">
              <th className="p-3">Report Title</th>
              <th className="p-3">Type</th>
              <th className="p-3">Format</th>
              <th className="p-3">Issuer</th>
              <th className="p-3">Generated At</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-cyber-border">
            {history.map((rep) => (
              <tr key={rep.id} className="hover:bg-cyber-bg/50">
                <td className="p-3 text-white font-bold">{rep.title}</td>
                <td className="p-3 text-cyber-cyan">{rep.reportType}</td>
                <td className="p-3 font-bold text-purple-400">{rep.fileFormat}</td>
                <td className="p-3 text-slate-400">{rep.generatedBy}</td>
                <td className="p-3 text-slate-400">{rep.generatedAt?.split('T')[0]}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
