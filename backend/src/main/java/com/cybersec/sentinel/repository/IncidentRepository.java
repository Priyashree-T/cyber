package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
    Optional<Incident> findByIncidentCode(String incidentCode);
    List<Incident> findByStatus(String status);
    List<Incident> findTop20ByOrderByCreatedAtDesc();
    long countByStatus(String status);
}
