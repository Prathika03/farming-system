package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "feed_inventory")
public class FeedInventory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "feed_name", nullable = false)
    private String feedName;
    
    @Column(name = "feed_type")
    private String feedType; // CONCENTRATE, ROUGHAGE, MINERAL, SUPPLEMENT
    
    @Column(name = "quantity_available", nullable = false)
    private Double quantityAvailable;
    
    @Column(name = "unit")
    private String unit; // KG, TON, BALE
    
    @Column(name = "price_per_unit", precision = 10, scale = 2)
    private BigDecimal pricePerUnit;
    
    @Column(name = "total_value", precision = 10, scale = 2)
    private BigDecimal totalValue;
    
    @Column(name = "minimum_stock_level")
    private Double minimumStockLevel;
    
    @Column(name = "supplier_name")
    private String supplierName;
    
    @Column(name = "purchase_date")
    private LocalDate purchaseDate;
    
    @Column(name = "expiry_date")
    private LocalDate expiryDate;
    
    @Column(name = "batch_number")
    private String batchNumber;
    
    @Column(name = "storage_location")
    private String storageLocation;
    
    @Column(name = "notes")
    private String notes;
    
    // Constructors
    public FeedInventory() {}
    
    public FeedInventory(String feedName, String feedType, Double quantityAvailable, String unit) {
        this.feedName = feedName;
        this.feedType = feedType;
        this.quantityAvailable = quantityAvailable;
        this.unit = unit;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFeedName() { return feedName; }
    public void setFeedName(String feedName) { this.feedName = feedName; }
    
    public String getFeedType() { return feedType; }
    public void setFeedType(String feedType) { this.feedType = feedType; }
    
    public Double getQuantityAvailable() { return quantityAvailable; }
    public void setQuantityAvailable(Double quantityAvailable) { this.quantityAvailable = quantityAvailable; }
    
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    
    public BigDecimal getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(BigDecimal pricePerUnit) { this.pricePerUnit = pricePerUnit; }
    
    public BigDecimal getTotalValue() { return totalValue; }
    public void setTotalValue(BigDecimal totalValue) { this.totalValue = totalValue; }
    
    public Double getMinimumStockLevel() { return minimumStockLevel; }
    public void setMinimumStockLevel(Double minimumStockLevel) { this.minimumStockLevel = minimumStockLevel; }
    
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
    
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    
    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }
    
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    // Business logic methods
    public boolean isLowStock() {
        return minimumStockLevel != null && quantityAvailable <= minimumStockLevel;
    }
    
    public boolean isExpired() {
        return expiryDate != null && expiryDate.isBefore(LocalDate.now());
    }
    
    public boolean isExpiringSoon(int days) {
        return expiryDate != null && 
               expiryDate.isAfter(LocalDate.now()) && 
               expiryDate.isBefore(LocalDate.now().plusDays(days));
    }
    
    public void calculateTotalValue() {
        if (pricePerUnit != null && quantityAvailable != null) {
            this.totalValue = pricePerUnit.multiply(BigDecimal.valueOf(quantityAvailable));
        }
    }
    
    public void updateQuantity(Double quantityChange) {
        if (this.quantityAvailable != null) {
            this.quantityAvailable += quantityChange;
            if (this.quantityAvailable < 0) {
                this.quantityAvailable = 0.0;
            }
            calculateTotalValue();
        }
    }
    
    @Override
    public String toString() {
        return "FeedInventory{" +
                "id=" + id +
                ", feedName='" + feedName + '\'' +
                ", quantityAvailable=" + quantityAvailable +
                ", unit='" + unit + '\'' +
                ", lowStock=" + isLowStock() +
                '}';
    }
}