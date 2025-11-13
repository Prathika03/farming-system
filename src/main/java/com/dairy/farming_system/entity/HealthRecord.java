package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "health_records")
public class HealthRecord {
    
    public enum HealthStatus {
        HEALTHY, SICK, UNDER_TREATMENT, CRITICAL, QUARANTINED, RECOVERED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cow_id")
    private Cow cow;

    private LocalDate date;
    private String condition;
    private String treatment;
    private String medication;
    private String veterinarian;
    private String notes;

    @Enumerated(EnumType.STRING)
    private HealthStatus status;

    private LocalDate nextCheckupDate;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cow getCow() { return cow; }
    public void setCow(Cow cow) { this.cow = cow; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
    public String getMedication() { return medication; }
    public void setMedication(String medication) { this.medication = medication; }
    public String getVeterinarian() { return veterinarian; }
    public void setVeterinarian(String veterinarian) { this.veterinarian = veterinarian; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public HealthStatus getStatus() { return status; }
    public void setStatus(HealthStatus status) { this.status = status; }
    public LocalDate getNextCheckupDate() { return nextCheckupDate; }
    public void setNextCheckupDate(LocalDate nextCheckupDate) { this.nextCheckupDate = nextCheckupDate; }

    // Helper methods
    public void markAsRecovered() {
        this.status = HealthStatus.RECOVERED;
    }

    public boolean isCheckupDue() {
        return nextCheckupDate != null && LocalDate.now().isAfter(nextCheckupDate);
    }
}