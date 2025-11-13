package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "breeding_records")
public class BreedingRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cowId;
    private String cowName;
    private LocalDate breedingDate;
    private String method; // AI, Natural
    private String bullId;
    private String bullName;
    private LocalDate expectedCalvingDate;
    private Boolean pregnancyConfirmed = false;
    private LocalDate pregnancyConfirmationDate;
    private LocalDate calvingDate;
    private String calfGender;
    private String calfTagNumber;
    private String status; // BREEDING, PREGNANT, CALVED, FAILED

    // Constructors
    public BreedingRecord() {}

    public BreedingRecord(Long cowId, String cowName, LocalDate breedingDate, String method, 
                         String bullId, String bullName, LocalDate expectedCalvingDate, String status) {
        this.cowId = cowId;
        this.cowName = cowName;
        this.breedingDate = breedingDate;
        this.method = method;
        this.bullId = bullId;
        this.bullName = bullName;
        this.expectedCalvingDate = expectedCalvingDate;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCowId() { return cowId; }
    public void setCowId(Long cowId) { this.cowId = cowId; }
    public String getCowName() { return cowName; }
    public void setCowName(String cowName) { this.cowName = cowName; }
    public LocalDate getBreedingDate() { return breedingDate; }
    public void setBreedingDate(LocalDate breedingDate) { this.breedingDate = breedingDate; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public String getBullId() { return bullId; }
    public void setBullId(String bullId) { this.bullId = bullId; }
    public String getBullName() { return bullName; }
    public void setBullName(String bullName) { this.bullName = bullName; }
    public LocalDate getExpectedCalvingDate() { return expectedCalvingDate; }
    public void setExpectedCalvingDate(LocalDate expectedCalvingDate) { this.expectedCalvingDate = expectedCalvingDate; }
    public Boolean getPregnancyConfirmed() { return pregnancyConfirmed; }
    public void setPregnancyConfirmed(Boolean pregnancyConfirmed) { this.pregnancyConfirmed = pregnancyConfirmed; }
    public LocalDate getPregnancyConfirmationDate() { return pregnancyConfirmationDate; }
    public void setPregnancyConfirmationDate(LocalDate pregnancyConfirmationDate) { this.pregnancyConfirmationDate = pregnancyConfirmationDate; }
    public LocalDate getCalvingDate() { return calvingDate; }
    public void setCalvingDate(LocalDate calvingDate) { this.calvingDate = calvingDate; }
    public String getCalfGender() { return calfGender; }
    public void setCalfGender(String calfGender) { this.calfGender = calfGender; }
    public String getCalfTagNumber() { return calfTagNumber; }
    public void setCalfTagNumber(String calfTagNumber) { this.calfTagNumber = calfTagNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}