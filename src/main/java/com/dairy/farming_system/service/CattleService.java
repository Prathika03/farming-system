package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Cattle;
import com.dairy.farming_system.repository.CattleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CattleService {
    
    @Autowired
    private CattleRepository cattleRepository;
    
    public List<Cattle> getAllCattle() {
        return cattleRepository.findAll();
    }
    
    public Optional<Cattle> getCattleById(Long id) {
        return cattleRepository.findById(id);
    }
    
    public Cattle saveCattle(Cattle cattle) {
        return cattleRepository.save(cattle);
    }
    
    public void deleteCattle(Long id) {
        cattleRepository.deleteById(id);
    }
    
    public List<Cattle> getCattleByType(String type) {
        return cattleRepository.findByType(type);
    }
}