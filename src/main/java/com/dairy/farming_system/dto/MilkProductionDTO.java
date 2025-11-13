package com.dairy.farming_system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MilkProductionDTO {
    private Long id;
    private Long cowId;
    private String cowName;
    private String cowTagNumber;
    private String breed;
    private BigDecimal quantity;
    private LocalDateTime milkingTime;
    private String session;
    private BigDecimal pricePerLiter;
    private BigDecimal totalValue;
    private String qualityNotes;
    private Long farmerId;
    private String farmerName;
    private LocalDateTime recordedAt;

    // Constructors
    public MilkProductionDTO() {
    }

    public MilkProductionDTO(Long id, Long cowId, String cowName, String cowTagNumber, 
                           BigDecimal quantity, LocalDateTime milkingTime, String session,
                           BigDecimal pricePerLiter, String farmerName) {
        this.id = id;
        this.cowId = cowId;
        this.cowName = cowName;
        this.cowTagNumber = cowTagNumber;
        this.quantity = quantity;
        this.milkingTime = milkingTime;
        this.session = session;
        this.pricePerLiter = pricePerLiter;
        this.farmerName = farmerName;
        calculateTotalValue();
    }

    // Utility method to calculate total value
    private void calculateTotalValue() {
        if (this.quantity != null && this.pricePerLiter != null) {
            this.totalValue = this.quantity.multiply(this.pricePerLiter);
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCowId() {
        return cowId;
    }

    public void setCowId(Long cowId) {
        this.cowId = cowId;
    }

    public String getCowName() {
        return cowName;
    }

    public void setCowName(String cowName) {
        this.cowName = cowName;
    }

    public String getCowTagNumber() {
        return cowTagNumber;
    }

    public void setCowTagNumber(String cowTagNumber) {
        this.cowTagNumber = cowTagNumber;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        calculateTotalValue();
    }

    public LocalDateTime getMilkingTime() {
        return milkingTime;
    }

    public void setMilkingTime(LocalDateTime milkingTime) {
        this.milkingTime = milkingTime;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public BigDecimal getPricePerLiter() {
        return pricePerLiter;
    }

    public void setPricePerLiter(BigDecimal pricePerLiter) {
        this.pricePerLiter = pricePerLiter;
        calculateTotalValue();
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public String getQualityNotes() {
        return qualityNotes;
    }

    public void setQualityNotes(String qualityNotes) {
        this.qualityNotes = qualityNotes;
    }

    public Long getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(Long farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    // Business logic methods
    public boolean isMorningSession() {
        return "MORNING".equalsIgnoreCase(this.session);
    }

    public boolean isEveningSession() {
        return "EVENING".equalsIgnoreCase(this.session);
    }

    public String getQualityRating() {
        if (this.qualityNotes == null || this.qualityNotes.isEmpty()) {
            return "UNRATED";
        }
        
        String notes = this.qualityNotes.toLowerCase();
        if (notes.contains("excellent") || notes.contains("premium")) {
            return "EXCELLENT";
        } else if (notes.contains("good") || notes.contains("normal")) {
            return "GOOD";
        } else if (notes.contains("average") || notes.contains("standard")) {
            return "AVERAGE";
        } else if (notes.contains("poor") || notes.contains("low")) {
            return "POOR";
        } else {
            return "UNRATED";
        }
    }

    public boolean isHighProduction() {
        return this.quantity != null && this.quantity.compareTo(BigDecimal.valueOf(25.0)) >= 0;
    }

    public boolean isLowProduction() {
        return this.quantity != null && this.quantity.compareTo(BigDecimal.valueOf(15.0)) <= 0;
    }

    public String getTimeOfDay() {
        if (this.milkingTime != null) {
            int hour = this.milkingTime.getHour();
            if (hour < 12) {
                return "Morning";
            } else if (hour < 17) {
                return "Afternoon";
            } else {
                return "Evening";
            }
        }
        return "Unknown";
    }

    @Override
    public String toString() {
        return "MilkProductionDTO{" +
                "id=" + id +
                ", cowId=" + cowId +
                ", cowName='" + cowName + '\'' +
                ", cowTagNumber='" + cowTagNumber + '\'' +
                ", breed='" + breed + '\'' +
                ", quantity=" + quantity +
                ", milkingTime=" + milkingTime +
                ", session='" + session + '\'' +
                ", pricePerLiter=" + pricePerLiter +
                ", totalValue=" + totalValue +
                ", qualityNotes='" + qualityNotes + '\'' +
                ", farmerId=" + farmerId +
                ", farmerName='" + farmerName + '\'' +
                ", recordedAt=" + recordedAt +
                '}';
    }
}