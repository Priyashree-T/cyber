package com.cybersec.sentinel.dto;

import java.io.Serializable;
import java.util.List;

public class SocTimelineDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    public static class TimelineEvent implements Serializable {
        private static final long serialVersionUID = 1L;

        private String eventType; // e.g. THREAT_DETECTED, ALERT_GENERATED, CAMPAIGN_CREATED, INCIDENT_CREATED, ANALYST_ASSIGNED, INVESTIGATION_STARTED, THREAT_CONTAINED, INCIDENT_CLOSED
        private String title;
        private String description;
        private String actor;
        private String severity;
        private String timestamp;

        public TimelineEvent() {
        }

        public TimelineEvent(String eventType, String title, String description, String actor, String severity, String timestamp) {
            this.eventType = eventType;
            this.title = title;
            this.description = description;
            this.actor = actor;
            this.severity = severity;
            this.timestamp = timestamp;
        }

        public String getEventType() { return eventType; }
        public void setEventType(String eventType) { this.eventType = eventType; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getActor() { return actor; }
        public void setActor(String actor) { this.actor = actor; }

        public String getSeverity() { return severity; }
        public void setSeverity(String severity) { this.severity = severity; }

        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }

    public static class IncidentTimelineResponse implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long incidentId;
        private String incidentCode;
        private String currentStatus;
        private String severity;
        private List<TimelineEvent> timeline;

        public IncidentTimelineResponse() {
        }

        public IncidentTimelineResponse(Long incidentId, String incidentCode, String currentStatus, String severity, List<TimelineEvent> timeline) {
            this.incidentId = incidentId;
            this.incidentCode = incidentCode;
            this.currentStatus = currentStatus;
            this.severity = severity;
            this.timeline = timeline;
        }

        public Long getIncidentId() { return incidentId; }
        public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }

        public String getIncidentCode() { return incidentCode; }
        public void setIncidentCode(String incidentCode) { this.incidentCode = incidentCode; }

        public String getCurrentStatus() { return currentStatus; }
        public void setCurrentStatus(String currentStatus) { this.currentStatus = currentStatus; }

        public String getSeverity() { return severity; }
        public void setSeverity(String severity) { this.severity = severity; }

        public List<TimelineEvent> getTimeline() { return timeline; }
        public void setTimeline(List<TimelineEvent> timeline) { this.timeline = timeline; }
    }
}
