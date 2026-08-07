package com.cybersec.sentinel.dto;

import java.io.Serializable;

public class ExecutiveDashboardDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private long totalThreats;
    private long criticalThreats;
    private long mediumThreats;
    private long lowThreats;
    private long todaysThreats;
    private long weeklyThreats;
    private long monthlyThreats;
    private long openAlerts;
    private long resolvedAlerts;
    private long openIncidents;
    private long resolvedIncidents;
    private double averageRiskScore;
    private double averageConfidenceScore;
    private double predictionAccuracy;
    private String topAttackType;
    private String topSourceIp;
    private String topTarget;
    private String topMitreTechnique;
    private Object highestRiskThreat;
    private long currentCampaigns;
    private String campaignRiskLevel;
    private String systemHealth;
    private String lastThreatTimestamp;
    private double socHealthScore;

    public ExecutiveDashboardDTO() {
    }

    public ExecutiveDashboardDTO(long totalThreats, long criticalThreats, long mediumThreats, long lowThreats,
                                long todaysThreats, long weeklyThreats, long monthlyThreats, long openAlerts,
                                long resolvedAlerts, long openIncidents, long resolvedIncidents,
                                double averageRiskScore, double averageConfidenceScore, double predictionAccuracy,
                                String topAttackType, String topSourceIp, String topTarget, String topMitreTechnique,
                                Object highestRiskThreat, long currentCampaigns, String campaignRiskLevel,
                                String systemHealth, String lastThreatTimestamp, double socHealthScore) {
        this.totalThreats = totalThreats;
        this.criticalThreats = criticalThreats;
        this.mediumThreats = mediumThreats;
        this.lowThreats = lowThreats;
        this.todaysThreats = todaysThreats;
        this.weeklyThreats = weeklyThreats;
        this.monthlyThreats = monthlyThreats;
        this.openAlerts = openAlerts;
        this.resolvedAlerts = resolvedAlerts;
        this.openIncidents = openIncidents;
        this.resolvedIncidents = resolvedIncidents;
        this.averageRiskScore = averageRiskScore;
        this.averageConfidenceScore = averageConfidenceScore;
        this.predictionAccuracy = predictionAccuracy;
        this.topAttackType = topAttackType;
        this.topSourceIp = topSourceIp;
        this.topTarget = topTarget;
        this.topMitreTechnique = topMitreTechnique;
        this.highestRiskThreat = highestRiskThreat;
        this.currentCampaigns = currentCampaigns;
        this.campaignRiskLevel = campaignRiskLevel;
        this.systemHealth = systemHealth;
        this.lastThreatTimestamp = lastThreatTimestamp;
        this.socHealthScore = socHealthScore;
    }

    public long getTotalThreats() { return totalThreats; }
    public void setTotalThreats(long totalThreats) { this.totalThreats = totalThreats; }

    public long getCriticalThreats() { return criticalThreats; }
    public void setCriticalThreats(long criticalThreats) { this.criticalThreats = criticalThreats; }

    public long getMediumThreats() { return mediumThreats; }
    public void setMediumThreats(long mediumThreats) { this.mediumThreats = mediumThreats; }

    public long getLowThreats() { return lowThreats; }
    public void setLowThreats(long lowThreats) { this.lowThreats = lowThreats; }

    public long getTodaysThreats() { return todaysThreats; }
    public void setTodaysThreats(long todaysThreats) { this.todaysThreats = todaysThreats; }

    public long getWeeklyThreats() { return weeklyThreats; }
    public void setWeeklyThreats(long weeklyThreats) { this.weeklyThreats = weeklyThreats; }

    public long getMonthlyThreats() { return monthlyThreats; }
    public void setMonthlyThreats(long monthlyThreats) { this.monthlyThreats = monthlyThreats; }

    public long getOpenAlerts() { return openAlerts; }
    public void setOpenAlerts(long openAlerts) { this.openAlerts = openAlerts; }

    public long getResolvedAlerts() { return resolvedAlerts; }
    public void setResolvedAlerts(long resolvedAlerts) { this.resolvedAlerts = resolvedAlerts; }

    public long getOpenIncidents() { return openIncidents; }
    public void setOpenIncidents(long openIncidents) { this.openIncidents = openIncidents; }

    public long getResolvedIncidents() { return resolvedIncidents; }
    public void setResolvedIncidents(long resolvedIncidents) { this.resolvedIncidents = resolvedIncidents; }

    public double getAverageRiskScore() { return averageRiskScore; }
    public void setAverageRiskScore(double averageRiskScore) { this.averageRiskScore = averageRiskScore; }

    public double getAverageConfidenceScore() { return averageConfidenceScore; }
    public void setAverageConfidenceScore(double averageConfidenceScore) { this.averageConfidenceScore = averageConfidenceScore; }

    public double getPredictionAccuracy() { return predictionAccuracy; }
    public void setPredictionAccuracy(double predictionAccuracy) { this.predictionAccuracy = predictionAccuracy; }

    public String getTopAttackType() { return topAttackType; }
    public void setTopAttackType(String topAttackType) { this.topAttackType = topAttackType; }

    public String getTopSourceIp() { return topSourceIp; }
    public void setTopSourceIp(String topSourceIp) { this.topSourceIp = topSourceIp; }

    public String getTopTarget() { return topTarget; }
    public void setTopTarget(String topTarget) { this.topTarget = topTarget; }

    public String getTopMitreTechnique() { return topMitreTechnique; }
    public void setTopMitreTechnique(String topMitreTechnique) { this.topMitreTechnique = topMitreTechnique; }

    public Object getHighestRiskThreat() { return highestRiskThreat; }
    public void setHighestRiskThreat(Object highestRiskThreat) { this.highestRiskThreat = highestRiskThreat; }

    public long getCurrentCampaigns() { return currentCampaigns; }
    public void setCurrentCampaigns(long currentCampaigns) { this.currentCampaigns = currentCampaigns; }

    public String getCampaignRiskLevel() { return campaignRiskLevel; }
    public void setCampaignRiskLevel(String campaignRiskLevel) { this.campaignRiskLevel = campaignRiskLevel; }

    public String getSystemHealth() { return systemHealth; }
    public void setSystemHealth(String systemHealth) { this.systemHealth = systemHealth; }

    public String getLastThreatTimestamp() { return lastThreatTimestamp; }
    public void setLastThreatTimestamp(String lastThreatTimestamp) { this.lastThreatTimestamp = lastThreatTimestamp; }

    public double getSocHealthScore() { return socHealthScore; }
    public void setSocHealthScore(double socHealthScore) { this.socHealthScore = socHealthScore; }
}
