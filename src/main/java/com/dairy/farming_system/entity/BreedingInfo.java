package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "breeding_info")
public class BreedingInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String cowId;
    private String cowName;
    private LocalDate breedingDate;
    private String bullId;
    private String bullName;
    private LocalDate expectedCalvingDate;
    private String status; // Pregnant, Not Pregnant, Calved
    
    // Constructors
    public BreedingInfo() {}
    
    public BreedingInfo(String cowId, String cowName, LocalDate breedingDate, String bullId, 
                       String bullName, LocalDate expectedCalvingDate, String status) {
        this.cowId = cowId;
        this.cowName = cowName;
        this.breedingDate = breedingDate;
        this.bullId = bullId;
        this.bullName = bullName;
        this.expectedCalvingDate = expectedCalvingDate;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCowId() { return cowId; }
    public void setCowId(String cowId) { this.cowId = cowId; }
    
    public String getCowName() { return cowName; }
    public void setCowName(String cowName) { this.cowName = cowName; }
    
    public LocalDate getBreedingDate() { return breedingDate; }
    public void setBreedingDate(LocalDate breedingDate) { this.breedingDate = breedingDate; }
    
    public String getBullId() { return bullId; }
    public void setBullId(String bullId) { this.bullId = bullId; }
    
    public String getBullName() { return bullName; }
    public void setBullName(String bullName) { this.bullName = bullName; }
    
    public LocalDate getExpectedCalvingDate() { return expectedCalvingDate; }
    public void setExpectedCalvingDate(LocalDate expectedCalvingDate) { this.expectedCalvingDate = expectedCalvingDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}