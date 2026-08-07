package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.ThreatLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ThreatLogRepository extends JpaRepository<ThreatLog, Long> {
    List<ThreatLog> findByThreatId(Long threatId);
    List<ThreatLog> findTop50ByOrderByTimestampDesc();
}
