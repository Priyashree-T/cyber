package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    Optional<Campaign> findByCampaignCode(String campaignCode);

    List<Campaign> findByStatus(String status);

    List<Campaign> findTop10ByOrderByCreatedAtDesc();
}
