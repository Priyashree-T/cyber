package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findTop20ByOrderByGeneratedAtDesc();
}
