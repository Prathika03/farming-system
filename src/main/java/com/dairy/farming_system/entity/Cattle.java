package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cattle")
public class Cattle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String tagNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CattleType type;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CattleBreed breed;
    
    private LocalDate dateOfBirth;
    private Double weight;
    private String healthStatus;
    private String notes;
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTagNumber() { return tagNumber; }
    public void setTagNumber(String tagNumber) { this.tagNumber = tagNumber; }
    public CattleType getType() { return type; }
    public void setType(CattleType type) { this.type = type; }
    public CattleBreed getBreed() { return breed; }
    public void setBreed(CattleBreed breed) { this.breed = breed; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

enum CattleType {
    COW, BULL, CALF, HEIFER
}

enum CattleBreed {
    HOLSTEIN, JERSEY, GUERNSEY, AYRSHIRE, BROWN_SWISS
}