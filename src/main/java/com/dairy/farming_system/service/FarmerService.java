package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Farmer;
import com.dairy.farming_system.entity.UserRole;
import com.dairy.farming_system.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class FarmerService {

    @Autowired
    private FarmerRepository farmerRepository;

    // Get all farmers
    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }

    // Get farmer by ID
    public Optional<Farmer> getFarmerById(Long id) {
        return farmerRepository.findById(id);
    }

    // Save farmer
    public Farmer saveFarmer(Farmer farmer) {
        return farmerRepository.save(farmer);
    }

    // Delete farmer
    public void deleteFarmer(Long id) {
        farmerRepository.deleteById(id);
    }

    // Check if email exists
    public boolean emailExists(String email) {
        return farmerRepository.existsByEmail(email);
    }

    // Check if username exists
    public boolean usernameExists(String username) {
        return farmerRepository.existsByUsername(username);
    }

    // Search farmers
    public List<Farmer> searchFarmers(String search) {
        return farmerRepository.searchFarmers(search);
    }

    // Get farmer statistics
    public Map<String, Object> getFarmerStats(Long id) {
        Map<String, Object> stats = new HashMap<>();
        Optional<Farmer> farmer = farmerRepository.findById(id);
        
        if (farmer.isPresent()) {
            Farmer f = farmer.get();
            stats.put("farmer", f);
            stats.put("totalAnimals", 0); // You can implement animal count logic
            stats.put("totalMilkProduction", 0); // You can implement milk production logic
            stats.put("activeTasks", 0); // You can implement task count logic
        }
        
        return stats;
    }

    // Get overall system statistics
    public Map<String, Object> getSystemStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalFarmers", farmerRepository.count());
        stats.put("activeFarmers", farmerRepository.count()); // You can add active status later
        return stats;
    }

    // Get farmers by role
    public List<Farmer> getFarmersByRole(UserRole role) {
        return farmerRepository.findByRole(role.name());
    }

    // Update farmer profile
    public Farmer updateFarmer(Long id, Farmer farmerDetails) {
        Optional<Farmer> optionalFarmer = farmerRepository.findById(id);
        if (optionalFarmer.isPresent()) {
            Farmer farmer = optionalFarmer.get();
            farmer.setFullName(farmerDetails.getFullName());
            farmer.setPhoneNumber(farmerDetails.getPhoneNumber());
            farmer.setFarmName(farmerDetails.getFarmName());
            farmer.setFarmAddress(farmerDetails.getFarmAddress());
            return farmerRepository.save(farmer);
        }
        return null;
    }

    // Change password
    public boolean changePassword(Long id, String currentPassword, String newPassword) {
        Optional<Farmer> optionalFarmer = farmerRepository.findById(id);
        if (optionalFarmer.isPresent()) {
            Farmer farmer = optionalFarmer.get();
            // You'll need to inject PasswordEncoder and check current password
            // For now, just update the password
            farmer.setPassword(newPassword);
            farmerRepository.save(farmer);
            return true;
        }
        return false;
    }
}