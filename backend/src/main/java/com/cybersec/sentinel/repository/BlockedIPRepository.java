package com.cybersec.sentinel.repository;

import com.cybersec.sentinel.entity.BlockedIP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface BlockedIPRepository extends JpaRepository<BlockedIP, Long> {
    Optional<BlockedIP> findByIpAddress(String ipAddress);
    Boolean existsByIpAddressAndIsActiveTrue(String ipAddress);
    List<BlockedIP> findByIsActiveTrue();
}
