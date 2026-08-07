package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.Threat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ThreatRepository extends JpaRepository<Threat, Long> {
    List<Threat> findBySeverity(String severity);
    List<Threat> findByStatus(String status);
    List<Threat> findTop20ByOrderByTimestampDesc();
    
    long countBySeverity(String severity);
    long countByTimestampAfter(LocalDateTime timestamp);

    @Query("SELECT t.attackType, COUNT(t) FROM Threat t GROUP BY t.attackType")
    List<Object[]> countByAttackTypeGroup();

    @Query("SELECT t.severity, COUNT(t) FROM Threat t GROUP BY t.severity")
    List<Object[]> countBySeverityGroup();
}
