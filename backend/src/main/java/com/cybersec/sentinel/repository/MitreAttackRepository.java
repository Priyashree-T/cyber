package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.MitreAttackMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface MitreAttackRepository extends JpaRepository<MitreAttackMapping, Long> {
    Optional<MitreAttackMapping> findByAttackType(String attackType);
    List<MitreAttackMapping> findByTacticId(String tacticId);
}
