package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.ThreatCorrelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ThreatCorrelationRepository extends JpaRepository<ThreatCorrelation, Long> {

    Optional<ThreatCorrelation> findByCorrelationCode(String correlationCode);

    List<ThreatCorrelation> findTop15ByOrderByCreatedAtDesc();
}
