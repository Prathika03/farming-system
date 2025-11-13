package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.BreedingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BreedingRecordRepository extends JpaRepository<BreedingRecord, Long> {
    List<BreedingRecord> findByCowId(Long cowId);
    List<BreedingRecord> findByStatus(String status);
    List<BreedingRecord> findByMethod(String method);
    List<BreedingRecord> findByPregnancyConfirmedTrue();
    List<BreedingRecord> findByExpectedCalvingDateBeforeAndStatus(LocalDate date, String status);
    List<BreedingRecord> findByExpectedCalvingDateBetweenAndStatus(LocalDate start, LocalDate end, String status);
    List<BreedingRecord> findByBreedingDateBetween(LocalDate start, LocalDate end);
    BreedingRecord findTopByCowIdOrderByBreedingDateDesc(Long cowId);
}