package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.BreedingRecord;
import com.dairy.farming_system.repository.BreedingRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BreedingService {

    @Autowired
    private BreedingRecordRepository breedingRecordRepository;

    // Basic CRUD operations
    public List<BreedingRecord> getAllBreedingRecords() {
        return breedingRecordRepository.findAll();
    }

    public BreedingRecord createBreedingRecord(BreedingRecord breedingRecord) {
        return breedingRecordRepository.save(breedingRecord);
    }

    public Optional<BreedingRecord> getBreedingRecordById(Long id) {
        return breedingRecordRepository.findById(id);
    }

    public BreedingRecord updateBreedingRecord(Long id, BreedingRecord breedingRecord) {
        breedingRecord.setId(id);
        return breedingRecordRepository.save(breedingRecord);
    }

    public void deleteBreedingRecord(Long id) {
        breedingRecordRepository.deleteById(id);
    }

    // Advanced query methods
    public List<BreedingRecord> getBreedingRecordsByCowId(Long cowId) {
        return breedingRecordRepository.findByCowId(cowId);
    }

    public List<BreedingRecord> getBreedingRecordsByStatus(String status) {
        return breedingRecordRepository.findByStatus(status);
    }

    public List<BreedingRecord> getBreedingRecordsByMethod(String method) {
        return breedingRecordRepository.findByMethod(method);
    }

    public void confirmPregnancy(Long id, LocalDate confirmationDate) {
        Optional<BreedingRecord> record = breedingRecordRepository.findById(id);
        if (record.isPresent()) {
            BreedingRecord breedingRecord = record.get();
            breedingRecord.setPregnancyConfirmed(true);
            breedingRecord.setPregnancyConfirmationDate(confirmationDate);
            breedingRecordRepository.save(breedingRecord);
        }
    }

    public void recordCalving(Long id, LocalDate calvingDate, String calfGender, String calfTagNumber) {
        Optional<BreedingRecord> record = breedingRecordRepository.findById(id);
        if (record.isPresent()) {
            BreedingRecord breedingRecord = record.get();
            breedingRecord.setCalvingDate(calvingDate);
            breedingRecord.setCalfGender(calfGender);
            breedingRecord.setCalfTagNumber(calfTagNumber);
            breedingRecord.setStatus("CALVED");
            breedingRecordRepository.save(breedingRecord);
        }
    }

    public List<BreedingRecord> getPregnantCows() {
        return breedingRecordRepository.findByPregnancyConfirmedTrue();
    }

    public List<BreedingRecord> getDueForCalving() {
        LocalDate today = LocalDate.now();
        return breedingRecordRepository.findByExpectedCalvingDateBeforeAndStatus(today, "PREGNANT");
    }

    public List<BreedingRecord> getUpcomingCalvings() {
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusWeeks(1);
        return breedingRecordRepository.findByExpectedCalvingDateBetweenAndStatus(today, nextWeek, "PREGNANT");
    }

    public List<BreedingRecord> getUpcomingCalvings(LocalDate startDate, LocalDate endDate) {
        return breedingRecordRepository.findByExpectedCalvingDateBetweenAndStatus(startDate, endDate, "PREGNANT");
    }

    public List<BreedingRecord> getActivePregnancies() {
        return breedingRecordRepository.findByStatus("PREGNANT");
    }

    public List<BreedingRecord> getOverduePregnancies() {
        LocalDate today = LocalDate.now();
        return breedingRecordRepository.findByExpectedCalvingDateBeforeAndStatus(today, "PREGNANT");
    }

    public BreedingRecord getLatestBreedingRecordForCow(Long cowId) {
        return breedingRecordRepository.findTopByCowIdOrderByBreedingDateDesc(cowId);
    }

    public List<BreedingRecord> getBreedingRecordsByDateRange(LocalDate startDate, LocalDate endDate) {
        return breedingRecordRepository.findByBreedingDateBetween(startDate, endDate);
    }

    // Keep the old methods for compatibility with FarmController
    public List<Object> getBreedingReport() {
        return List.of("Breeding report data");
    }
    
    // For FarmController compatibility
    public List<BreedingRecord> getAllBreedingInfo() {
        return getAllBreedingRecords();
    }
    
    public BreedingRecord saveBreedingInfo(BreedingRecord breedingInfo) {
        return createBreedingRecord(breedingInfo);
    }
    
    public Optional<BreedingRecord> getBreedingInfoById(Long id) {
        return getBreedingRecordById(id);
    }
    
    public BreedingRecord updateBreedingInfo(Long id, BreedingRecord breedingInfoDetails) {
        return updateBreedingRecord(id, breedingInfoDetails);
    }
    
    public void deleteBreedingInfo(Long id) {
        deleteBreedingRecord(id);
    }
}