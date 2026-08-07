import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext';
import { Navbar } from './components/Navbar';
import { Sidebar } from './components/Sidebar';
import { ThreatSimulatorModal } from './components/ThreatSimulatorModal';
import { Login } from './pages/Login';
import { Dashboard } from './pages/Dashboard';
import { AiIntelligence } from './pages/AiIntelligence';
import { Campaigns } from './pages/Campaigns';
import { Correlations } from './pages/Correlations';
import { Timeline } from './pages/Timeline';
import { Predictions } from './pages/Predictions';
import { AnalyticsExt } from './pages/AnalyticsExt';
import { ThreatMonitor } from './pages/ThreatMonitor';
import { Incidents } from './pages/Incidents';
import { AlertsMgmt } from './pages/AlertsMgmt';
import { Logs } from './pages/Logs';
import { ThreatIntel } from './pages/ThreatIntel';
import { Reports } from './pages/Reports';
import { Admin } from './pages/Admin';
import { Profile } from './pages/Profile';
import { Settings } from './pages/Settings';

const ProtectedLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const { isAuthenticated } = useAuth();
  const [isSimulatorOpen, setIsSimulatorOpen] = useState(false);

  if (!isAuthenticated) {
    return <Navigate to="/login" replace />;
  }

  return (
    <div className="min-h-screen bg-cyber-bg text-slate-100 flex flex-col">
      <Navbar onOpenSimulator={() => setIsSimulatorOpen(true)} />
      <div className="flex flex-1">
        <Sidebar />
        <main className="flex-1 p-6 overflow-y-auto max-w-7xl mx-auto w-full">
          {children}
        </main>
      </div>

      <ThreatSimulatorModal
        isOpen={isSimulatorOpen}
        onClose={() => setIsSimulatorOpen(false)}
      />
    </div>
  );
};

export const App: React.FC = () => {
  return (
    <AuthProvider>
      <Router>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route
            path="/"
            element={
              <ProtectedLayout>
                <Dashboard />
              </ProtectedLayout>
            }
          />
          <Route
            path="/ai-intelligence"
            element={
              <ProtectedLayout>
                <AiIntelligence />
              </ProtectedLayout>
            }
          />
          <Route
            path="/campaigns"
            element={
              <ProtectedLayout>
                <Campaigns />
              </ProtectedLayout>
            }
          />
          <Route
            path="/correlations"
            element={
              <ProtectedLayout>
                <Correlations />
              </ProtectedLayout>
            }
          />
          <Route
            path="/timeline"
            element={
              <ProtectedLayout>
                <Timeline />
              </ProtectedLayout>
            }
          />
          <Route
            path="/predictions"
            element={
              <ProtectedLayout>
                <Predictions />
              </ProtectedLayout>
            }
          />
          <Route
            path="/analytics-ext"
            element={
              <ProtectedLayout>
                <AnalyticsExt />
              </ProtectedLayout>
            }
          />
          <Route
            path="/alerts-mgmt"
            element={
              <ProtectedLayout>
                <AlertsMgmt />
              </ProtectedLayout>
            }
          />
          <Route
            path="/logs"
            element={
              <ProtectedLayout>
                <Logs />
              </ProtectedLayout>
            }
          />
          <Route
            path="/threats"
            element={
              <ProtectedLayout>
                <ThreatMonitor />
              </ProtectedLayout>
            }
          />
          <Route
            path="/incidents"
            element={
              <ProtectedLayout>
                <Incidents />
              </ProtectedLayout>
            }
          />
          <Route
            path="/intel"
            element={
              <ProtectedLayout>
                <ThreatIntel />
              </ProtectedLayout>
            }
          />
          <Route
            path="/reports"
            element={
              <ProtectedLayout>
                <Reports />
              </ProtectedLayout>
            }
          />
          <Route
            path="/admin"
            element={
              <ProtectedLayout>
                <Admin />
              </ProtectedLayout>
            }
          />
          <Route
            path="/profile"
            element={
              <ProtectedLayout>
                <Profile />
              </ProtectedLayout>
            }
          />
          <Route
            path="/settings"
            element={
              <ProtectedLayout>
                <Settings />
              </ProtectedLayout>
            }
          />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </Router>
    </AuthProvider>
  );
};

export default App;
