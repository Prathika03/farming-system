package com.dairy.farming_system.controller;

import com.dairy.farming_system.entity.BreedingRecord;
import com.dairy.farming_system.service.BreedingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/breeding")
public class BreedingController {

    @Autowired
    private BreedingService breedingService;

    @GetMapping
    public ResponseEntity<List<BreedingRecord>> getAllBreedingRecords() {
        List<BreedingRecord> records = breedingService.getAllBreedingRecords();
        return ResponseEntity.ok(records);
    }

    @PostMapping
    public ResponseEntity<BreedingRecord> createBreedingRecord(@RequestBody BreedingRecord breedingRecord) {
        BreedingRecord savedRecord = breedingService.createBreedingRecord(breedingRecord);
        return ResponseEntity.ok(savedRecord);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BreedingRecord> getBreedingRecordById(@PathVariable Long id) {
        Optional<BreedingRecord> record = breedingService.getBreedingRecordById(id);
        return record.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BreedingRecord> updateBreedingRecord(@PathVariable Long id, @RequestBody BreedingRecord breedingRecord) {
        BreedingRecord updatedRecord = breedingService.updateBreedingRecord(id, breedingRecord);
        return ResponseEntity.ok(updatedRecord);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBreedingRecord(@PathVariable Long id) {
        breedingService.deleteBreedingRecord(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cow/{cowId}")
    public ResponseEntity<List<BreedingRecord>> getBreedingRecordsByCow(@PathVariable Long cowId) {
        List<BreedingRecord> records = breedingService.getBreedingRecordsByCowId(cowId);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BreedingRecord>> getBreedingRecordsByStatus(@PathVariable String status) {
        List<BreedingRecord> records = breedingService.getBreedingRecordsByStatus(status);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/method/{method}")
    public ResponseEntity<List<BreedingRecord>> getBreedingRecordsByMethod(@PathVariable String method) {
        List<BreedingRecord> records = breedingService.getBreedingRecordsByMethod(method);
        return ResponseEntity.ok(records);
    }

    @PutMapping("/{id}/confirm-pregnancy")
    public ResponseEntity<Void> confirmPregnancy(@PathVariable Long id, 
                                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate confirmationDate) {
        breedingService.confirmPregnancy(id, confirmationDate);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/record-calving")
    public ResponseEntity<Void> recordCalving(@PathVariable Long id,
                                             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate calvingDate,
                                             @RequestParam String calfGender,
                                             @RequestParam String calfTagNumber) {
        breedingService.recordCalving(id, calvingDate, calfGender, calfTagNumber);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/pregnant")
    public ResponseEntity<List<BreedingRecord>> getPregnantCows() {
        List<BreedingRecord> pregnantCows = breedingService.getPregnantCows();
        return ResponseEntity.ok(pregnantCows);
    }

    @GetMapping("/due-for-calving")
    public ResponseEntity<List<BreedingRecord>> getDueForCalving() {
        List<BreedingRecord> dueForCalving = breedingService.getDueForCalving();
        return ResponseEntity.ok(dueForCalving);
    }

    @GetMapping("/upcoming-calvings")
    public ResponseEntity<List<BreedingRecord>> getUpcomingCalvings() {
        List<BreedingRecord> upcomingCalvings = breedingService.getUpcomingCalvings();
        return ResponseEntity.ok(upcomingCalvings);
    }

    @GetMapping("/upcoming-calvings-range")
    public ResponseEntity<List<BreedingRecord>> getUpcomingCalvingsInRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<BreedingRecord> upcomingCalvings = breedingService.getUpcomingCalvings(startDate, endDate);
        return ResponseEntity.ok(upcomingCalvings);
    }

    @GetMapping("/active-pregnancies")
    public ResponseEntity<List<BreedingRecord>> getActivePregnancies() {
        List<BreedingRecord> activePregnancies = breedingService.getActivePregnancies();
        return ResponseEntity.ok(activePregnancies);
    }

    @GetMapping("/overdue-pregnancies")
    public ResponseEntity<List<BreedingRecord>> getOverduePregnancies() {
        List<BreedingRecord> overduePregnancies = breedingService.getOverduePregnancies();
        return ResponseEntity.ok(overduePregnancies);
    }

    @GetMapping("/cow/{cowId}/latest")
    public ResponseEntity<BreedingRecord> getLatestBreedingRecordForCow(@PathVariable Long cowId) {
        BreedingRecord latestRecord = breedingService.getLatestBreedingRecordForCow(cowId);
        return ResponseEntity.ok(latestRecord);
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<BreedingRecord>> getBreedingRecordsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<BreedingRecord> records = breedingService.getBreedingRecordsByDateRange(startDate, endDate);
        return ResponseEntity.ok(records);
    }
}