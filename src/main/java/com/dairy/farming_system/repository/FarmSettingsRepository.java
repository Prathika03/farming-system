package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.FarmSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmSettingsRepository extends JpaRepository<FarmSettings, Long> {
}