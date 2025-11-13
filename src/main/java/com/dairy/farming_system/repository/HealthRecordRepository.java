package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HealthRecordRepository extends JpaRepository<HealthRecord, Long> {
    List<HealthRecord> findByCowId(Long cowId);
    List<HealthRecord> findByStatus(String status);
    List<HealthRecord> findByDate(LocalDate date);
    List<HealthRecord> findTop10ByOrderByDateDesc();
}