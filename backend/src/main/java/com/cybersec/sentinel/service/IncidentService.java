package com.cybersec.sentinel.service;

import com.cybersec.sentinel.dto.ThreatDTOs.IncidentRequest;
import com.cybersec.sentinel.entity.Incident;
import com.cybersec.sentinel.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {

    @Autowired
    private IncidentRepository incidentRepository;

    public List<Incident> getAllIncidents() {
        return incidentRepository.findTop20ByOrderByCreatedAtDesc();
    }

    public Incident createIncident(IncidentRequest req) {
        String code = "INC-" + (System.currentTimeMillis() % 100000);
        Incident incident = Incident.builder()
                .incidentCode(code)
                .title(req.getTitle())
                .description(req.getDescription())
                .severity(req.getSeverity())
                .status(req.getStatus() != null ? req.getStatus() : "OPEN")
                .assignedTo(req.getAssignedTo() != null ? req.getAssignedTo() : "Unassigned")
                .mitigationSteps(req.getMitigationSteps())
                .threatId(req.getThreatId())
                .build();
        return incidentRepository.save(incident);
    }

    public Incident updateIncidentStatus(Long id, String status, String assignedTo) {
        Incident incident = incidentRepository.findById(id).orElseThrow();
        if (status != null) incident.setStatus(status);
        if (assignedTo != null) incident.setAssignedTo(assignedTo);
        return incidentRepository.save(incident);
    }
}
