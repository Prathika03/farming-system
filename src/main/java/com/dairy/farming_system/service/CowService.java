package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Cow;
import com.dairy.farming_system.repository.CowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CowService {

    @Autowired
    private CowRepository cowRepository;

    public List<Cow> getAllCows() {
        return cowRepository.findAll();
    }

    public Optional<Cow> getCowById(Long id) {
        return cowRepository.findById(id);
    }

    public Cow saveCow(Cow cow) {
        return cowRepository.save(cow);
    }

    public Cow updateCow(Long id, Cow cowDetails) {
        Cow cow = cowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cow not found with id: " + id));
        
        cow.setName(cowDetails.getName());
        cow.setBreed(cowDetails.getBreed());
        cow.setAge(cowDetails.getAge());
        cow.setWeight(cowDetails.getWeight());
        cow.setHealthStatus(cowDetails.getHealthStatus());
        cow.setDateOfBirth(cowDetails.getDateOfBirth());
        cow.setDateOfPurchase(cowDetails.getDateOfPurchase());
        cow.setStatus(cowDetails.getStatus());
        cow.setFarmerId(cowDetails.getFarmerId());
        
        return cowRepository.save(cow);
    }

    public void deleteCow(Long id) {
        Cow cow = cowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cow not found with id: " + id));
        cowRepository.delete(cow);
    }

    // This method should now work
    public Page<Cow> getCowsByFarmerId(Long farmerId, Pageable pageable) {
        return cowRepository.findByFarmerId(farmerId, pageable);
    }
    
    // Additional methods
    public List<Cow> getCowsByFarmer(Long farmerId) {
        return cowRepository.findByFarmerId(farmerId);
    }
    
    public List<Cow> getActiveCowsByFarmer(Long farmerId) {
        return cowRepository.findActiveCowsByFarmerId(farmerId);
    }
    
    public List<Cow> searchCowsByFarmer(Long farmerId, String search) {
        return cowRepository.searchCowsByFarmer(farmerId, search);
    }
    
    public Long getCowCountByFarmer(Long farmerId) {
        return cowRepository.countByFarmerId(farmerId);
    }
    
    public Optional<Cow> getCowByIdAndFarmer(Long id, Long farmerId) {
        return cowRepository.findByIdAndFarmerId(id, farmerId);
    }
}