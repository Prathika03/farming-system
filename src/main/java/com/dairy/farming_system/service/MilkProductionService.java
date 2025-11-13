package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Milk;
import com.dairy.farming_system.repository.MilkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class MilkProductionService {
    
    @Autowired
    private MilkRepository milkRepository;
    
    public List<Milk> getAllProductionRecords() {
        return milkRepository.findAll();
    }
    
    public Milk saveProductionRecord(Milk production) {
        return milkRepository.save(production);
    }
    
    public void deleteProductionRecord(Long id) {
        milkRepository.deleteById(id);
    }
    
    public List<Milk> getProductionByDate(LocalDate date) {
        return milkRepository.findByProductionDate(date);
    }
    
    public Milk getProductionRecordById(Long id) {
        return milkRepository.findById(id).orElse(null);
    }
    
    public List<Milk> getProductionByAnimalId(String animalId) {
        return milkRepository.findByAnimalId(animalId);
    }
    
    public List<Milk> getProductionBetweenDates(LocalDate startDate, LocalDate endDate) {
        return milkRepository.findByProductionDateBetween(startDate, endDate);
    }
}