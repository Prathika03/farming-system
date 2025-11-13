package com.dairy.farming_system.dto;

import java.time.LocalDate;
import java.time.Period;

public class CowDTO {
    private Long id;
    private String name;
    private String tagNumber;
    private String breed;
    private LocalDate dateOfBirth;
    private Integer age;
    private String status;
    private String farmerName;
    private Long farmerId;
    private Double lastMilkProduction;
    private LocalDate lastMilkingDate;
    private Double avgDailyMilk;
    private Double totalMilkThisMonth;
    private Integer lactationDays;
    private String healthStatus;
    private LocalDate lastHealthCheck;
    private String breedingStatus;
    private LocalDate expectedCalvingDate;
    private Integer daysUntilCalving;
    private String notes;

    // Constructors
    public CowDTO() {
    }

    public CowDTO(Long id, String name, String tagNumber, String breed, LocalDate dateOfBirth, 
                 String status, String farmerName, Long farmerId) {
        this.id = id;
        this.name = name;
        this.tagNumber = tagNumber;
        this.breed = breed;
        this.dateOfBirth = dateOfBirth;
        this.status = status;
        this.farmerName = farmerName;
        this.farmerId = farmerId;
        calculateAge();
    }

    // Utility method to calculate age
    private void calculateAge() {
        if (this.dateOfBirth != null) {
            this.age = Period.between(this.dateOfBirth, LocalDate.now()).getYears();
        }
    }

    // Utility method to calculate days until calving
    public void calculateDaysUntilCalving() {
        if (this.expectedCalvingDate != null) {
            this.daysUntilCalving = Period.between(LocalDate.now(), this.expectedCalvingDate).getDays();
            if (this.daysUntilCalving < 0) {
                this.daysUntilCalving = 0; // Already calved or overdue
            }
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTagNumber() {
        return tagNumber;
    }

    public void setTagNumber(String tagNumber) {
        this.tagNumber = tagNumber;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
        calculateAge();
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public Long getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(Long farmerId) {
        this.farmerId = farmerId;
    }

    public Double getLastMilkProduction() {
        return lastMilkProduction;
    }

    public void setLastMilkProduction(Double lastMilkProduction) {
        this.lastMilkProduction = lastMilkProduction;
    }

    public LocalDate getLastMilkingDate() {
        return lastMilkingDate;
    }

    public void setLastMilkingDate(LocalDate lastMilkingDate) {
        this.lastMilkingDate = lastMilkingDate;
    }

    public Double getAvgDailyMilk() {
        return avgDailyMilk;
    }

    public void setAvgDailyMilk(Double avgDailyMilk) {
        this.avgDailyMilk = avgDailyMilk;
    }

    public Double getTotalMilkThisMonth() {
        return totalMilkThisMonth;
    }

    public void setTotalMilkThisMonth(Double totalMilkThisMonth) {
        this.totalMilkThisMonth = totalMilkThisMonth;
    }

    public Integer getLactationDays() {
        return lactationDays;
    }

    public void setLactationDays(Integer lactationDays) {
        this.lactationDays = lactationDays;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public LocalDate getLastHealthCheck() {
        return lastHealthCheck;
    }

    public void setLastHealthCheck(LocalDate lastHealthCheck) {
        this.lastHealthCheck = lastHealthCheck;
    }

    public String getBreedingStatus() {
        return breedingStatus;
    }

    public void setBreedingStatus(String breedingStatus) {
        this.breedingStatus = breedingStatus;
    }

    public LocalDate getExpectedCalvingDate() {
        return expectedCalvingDate;
    }

    public void setExpectedCalvingDate(LocalDate expectedCalvingDate) {
        this.expectedCalvingDate = expectedCalvingDate;
        calculateDaysUntilCalving();
    }

    public Integer getDaysUntilCalving() {
        return daysUntilCalving;
    }

    public void setDaysUntilCalving(Integer daysUntilCalving) {
        this.daysUntilCalving = daysUntilCalving;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Business logic methods
    public boolean isMilking() {
        return "MILKING".equalsIgnoreCase(this.status);
    }

    public boolean isPregnant() {
        return "PREGNANT".equalsIgnoreCase(this.status) || 
               "PREGNANT".equalsIgnoreCase(this.breedingStatus);
    }

    public boolean needsHealthCheck() {
        if (this.lastHealthCheck == null) {
            return true;
        }
        return Period.between(this.lastHealthCheck, LocalDate.now()).getDays() > 30;
    }

    public String getProductionEfficiency() {
        if (this.avgDailyMilk == null) return "UNKNOWN";
        
        if (this.avgDailyMilk >= 25.0) return "EXCELLENT";
        else if (this.avgDailyMilk >= 20.0) return "GOOD";
        else if (this.avgDailyMilk >= 15.0) return "AVERAGE";
        else return "LOW";
    }

    @Override
    public String toString() {
        return "CowDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", tagNumber='" + tagNumber + '\'' +
                ", breed='" + breed + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", age=" + age +
                ", status='" + status + '\'' +
                ", farmerName='" + farmerName + '\'' +
                ", farmerId=" + farmerId +
                ", lastMilkProduction=" + lastMilkProduction +
                ", lastMilkingDate=" + lastMilkingDate +
                ", avgDailyMilk=" + avgDailyMilk +
                ", totalMilkThisMonth=" + totalMilkThisMonth +
                ", lactationDays=" + lactationDays +
                ", healthStatus='" + healthStatus + '\'' +
                ", lastHealthCheck=" + lastHealthCheck +
                ", breedingStatus='" + breedingStatus + '\'' +
                ", expectedCalvingDate=" + expectedCalvingDate +
                ", daysUntilCalving=" + daysUntilCalving +
                ", notes='" + notes + '\'' +
                '}';
    }
}