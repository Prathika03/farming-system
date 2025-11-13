package com.dairy.farming_system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "farm_settings")
public class FarmSettings {
    @Id
    private Long id = 1L; // Always use ID 1 for settings
    
    private String farmName;
    private String farmLocation;
    private String milkUnit;
    private Boolean notificationsEnabled;
    
    // Constructors
    public FarmSettings() {}
    
    public FarmSettings(String farmName, String farmLocation, String milkUnit, Boolean notificationsEnabled) {
        this.farmName = farmName;
        this.farmLocation = farmLocation;
        this.milkUnit = milkUnit;
        this.notificationsEnabled = notificationsEnabled;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFarmName() { return farmName; }
    public void setFarmName(String farmName) { this.farmName = farmName; }
    
    public String getFarmLocation() { return farmLocation; }
    public void setFarmLocation(String farmLocation) { this.farmLocation = farmLocation; }
    
    public String getMilkUnit() { return milkUnit; }
    public void setMilkUnit(String milkUnit) { this.milkUnit = milkUnit; }
    
    public Boolean getNotificationsEnabled() { return notificationsEnabled; }
    public void setNotificationsEnabled(Boolean notificationsEnabled) { this.notificationsEnabled = notificationsEnabled; }
}