package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.Cattle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CattleRepository extends JpaRepository<Cattle, Long> {
    List<Cattle> findByType(String type);
    Cattle findByTagNumber(String tagNumber);
    List<Cattle> findByHealthStatus(String healthStatus);
}