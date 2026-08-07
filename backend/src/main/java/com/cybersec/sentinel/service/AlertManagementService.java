package com.cybersec.sentinel.service;

import com.cybersec.sentinel.entity.Alert;
import com.cybersec.sentinel.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertManagementService {

    private final AlertRepository alertRepository;

    public AlertManagementService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public List<Alert> getAllAlerts() {
        return alertRepository.findTop15ByOrderByCreatedAtDesc();
    }

    public Alert updateAlertLifecycle(Long alertId, String newStatus, String username) {
        Alert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alert not found with ID: " + alertId));

        alert.setStatus(newStatus);
        if ("ACKNOWLEDGED".equalsIgnoreCase(newStatus)) {
            alert.setAcknowledged(true);
            alert.setAcknowledgedBy(username != null ? username : "SOC Analyst");
            alert.setAcknowledgedAt(LocalDateTime.now());
        } else if ("RESOLVED".equalsIgnoreCase(newStatus) || "DISMISSED".equalsIgnoreCase(newStatus)) {
            alert.setActionTaken("Marked as " + newStatus + " by " + (username != null ? username : "Analyst"));
        }

        return alertRepository.save(alert);
    }
}
