import React, { useState } from 'react';
import { Settings as SettingsIcon, Sliders, Cpu, Bell, Save } from 'lucide-react';

export const Settings: React.FC = () => {
  const [sensitivity, setSensitivity] = useState(85);
  const [autoQuarantine, setAutoQuarantine] = useState(true);
  const [savedMessage, setSavedMessage] = useState(false);

  const handleSave = () => {
    setSavedMessage(true);
    setTimeout(() => setSavedMessage(false), 3000);
  };

  return (
    <div className="space-y-6 pb-12 max-w-2xl">
      <div>
        <h1 className="text-xl font-bold text-white flex items-center gap-2">
          <SettingsIcon className="h-5 w-5 text-cyber-cyan" />
          <span>SOC Platform & AI Engine Configuration</span>
        </h1>
        <p className="text-xs text-slate-400 font-mono">Sensitivity Thresholds & Quarantine Automation Rules</p>
      </div>

      <div className="cyber-card p-6 rounded-xl space-y-6">
        {savedMessage && (
          <div className="p-3 rounded bg-emerald-500/10 border border-emerald-500/30 text-emerald-400 text-xs font-mono">
            Configuration parameters saved & synced with AI Engine.
          </div>
        )}

        <div className="space-y-4">
          <div>
            <div className="flex items-center justify-between mb-2">
              <label className="text-xs font-mono text-slate-300 flex items-center gap-2">
                <Sliders className="h-4 w-4 text-cyber-cyan" /> AI Anomaly Detection Sensitivity Threshold
              </label>
              <span className="text-xs font-mono font-bold text-cyber-cyan">{sensitivity}%</span>
            </div>
            <input
              type="range"
              min="50"
              max="99"
              value={sensitivity}
              onChange={(e) => setSensitivity(Number(e.target.value))}
              className="w-full h-2 bg-slate-800 rounded-lg appearance-none cursor-pointer accent-cyber-cyan"
            />
            <p className="text-[11px] text-slate-400 mt-1 font-mono">
              Higher values trigger alerts on minor statistical deviation. Lower values reduce false positives.
            </p>
          </div>

          <div className="flex items-center justify-between pt-4 border-t border-cyber-border">
            <div>
              <h4 className="text-xs font-bold text-white flex items-center gap-2">
                <Cpu className="h-4 w-4 text-purple-400" /> Automated Perimeter IP Quarantine
              </h4>
              <p className="text-[11px] text-slate-400 font-mono">Automatically block IPs on CRITICAL SQLi or Malware Beacon detection.</p>
            </div>
            <input
              type="checkbox"
              checked={autoQuarantine}
              onChange={(e) => setAutoQuarantine(e.target.checked)}
              className="h-4 w-4 accent-cyber-cyan cursor-pointer"
            />
          </div>
        </div>

        <div className="pt-4 border-t border-cyber-border flex justify-end">
          <button
            onClick={handleSave}
            className="px-5 py-2 rounded-lg bg-gradient-to-r from-cyan-500 to-blue-600 text-slate-950 font-bold text-xs shadow-glow-cyan hover:from-cyan-400 hover:to-blue-500 transition-all flex items-center gap-2"
          >
            <Save className="h-4 w-4" />
            <span>Save Configuration</span>
          </button>
        </div>
      </div>
    </div>
  );
};
