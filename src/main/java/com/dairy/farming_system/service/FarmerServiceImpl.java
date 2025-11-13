package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Farmer;

import java.util.List;
import java.util.Optional;

public interface FarmerServiceImpl {
    
    List<Farmer> getAllFarmers();
    
    Optional<Farmer> getFarmerById(Long id);
    
    Farmer saveFarmer(Farmer farmer);
    
    void deleteFarmer(Long id);
    
    List<Farmer> searchFarmers(String search);
    
    boolean emailExists(String email);
    
    Object getFarmerStats(Long farmerId);
}