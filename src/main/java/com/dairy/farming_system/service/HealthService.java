package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.HealthRecord;
import com.dairy.farming_system.repository.HealthRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HealthService {

    @Autowired
    private HealthRecordRepository healthRecordRepository;

    public List<HealthRecord> getAllHealthRecords() {
        return healthRecordRepository.findAll();
    }

    public List<HealthRecord> getRecentHealthRecords() {
        return healthRecordRepository.findTop10ByOrderByDateDesc();
    }

    public List<HealthRecord> getHealthRecordsByCow(Long cowId) {
        return healthRecordRepository.findByCowId(cowId);
    }

    public List<HealthRecord> getHealthRecordsByStatus(String status) {
        return healthRecordRepository.findByStatus(status);
    }

    public List<HealthRecord> getHealthRecordsByDate(LocalDate date) {
        return healthRecordRepository.findByDate(date);
    }

    public Optional<HealthRecord> getHealthRecordById(Long id) {
        return healthRecordRepository.findById(id);
    }

    public HealthRecord saveHealthRecord(HealthRecord healthRecord) {
        return healthRecordRepository.save(healthRecord);
    }

    public void deleteHealthRecord(Long id) {
        healthRecordRepository.deleteById(id);
    }
}