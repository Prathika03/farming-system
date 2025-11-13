package com.dairy.farming_system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "milk_production")
public class MilkProductionService {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "production_date")
    private LocalDate productionDate;
    
    private Double quantity;
    private String quality;
    
    @Column(name = "animal_id")
    private String animalId;
    
    @Column(name = "fat_percentage")
    private Double fatPercentage;
    
    @Column(name = "somatic_cell_count")
    private Integer somaticCellCount;
    
    private Double temperature;
    
    @Column(name = "cow_name")
    private String cowName;
    
    // constructors, getters, setters...
    public MilkProductionService() {}
    
    public MilkProductionService(LocalDate productionDate, Double quantity, String quality, String animalId) {
        this.productionDate = productionDate;
        this.quantity = quantity;
        this.quality = quality;
        this.animalId = animalId;
    }
    
    // Getters and setters for all fields...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDate getProductionDate() { return productionDate; }
    public void setProductionDate(LocalDate productionDate) { this.productionDate = productionDate; }
    
    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
    
    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }
    
    public String getAnimalId() { return animalId; }
    public void setAnimalId(String animalId) { this.animalId = animalId; }
    
    public Double getFatPercentage() { return fatPercentage; }
    public void setFatPercentage(Double fatPercentage) { this.fatPercentage = fatPercentage; }
    
    public Integer getSomaticCellCount() { return somaticCellCount; }
    public void setSomaticCellCount(Integer somaticCellCount) { this.somaticCellCount = somaticCellCount; }
    
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    
    public String getCowName() { return cowName; }
    public void setCowName(String cowName) { this.cowName = cowName; }
}