export interface User {
  id: number;
  username: string;
  email: string;
  fullName?: string;
  department?: string;
  roles: string[];
  token?: string;
}

export interface Threat {
  id: number;
  sourceIp: string;
  targetIp: string;
  attackType: string;
  severity: 'CRITICAL' | 'HIGH' | 'MEDIUM' | 'LOW';
  riskScore: number;
  confidenceScore: number;
  status: string;
  rawPayload?: string;
  aiExplanation?: string;
  originCountry?: string;
  timestamp: string;
}

export interface AlertItem {
  id: number;
  title: string;
  description: string;
  threatLevel: string;
  sourceIp: string;
  acknowledged: boolean;
  createdAt: string;
}

export interface Incident {
  id: number;
  incidentCode: string;
  title: string;
  description: string;
  severity: string;
  status: 'OPEN' | 'IN_PROGRESS' | 'RESOLVED' | 'CLOSED';
  assignedTo: string;
  mitigationSteps?: string;
  createdAt: string;
}

export interface BlockedIP {
  id: number;
  ipAddress: string;
  reason: string;
  blockedBy: string;
  createdAt: string;
  isActive: boolean;
}

export interface DashboardStats {
  totalThreats: number;
  todayThreats: number;
  criticalThreats: number;
  openIncidents: number;
  activeBlockedIPs: number;
  overallRiskGauge: number;
  attackCategories: Record<string, number>;
  severityBreakdown: Record<string, number>;
  recentAlerts: AlertItem[];
  threatTimeline: Array<{ time: string; attackType: string; riskScore: number; severity: string }>;
}
