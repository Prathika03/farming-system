package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    
    // Find by email
    Optional<Farmer> findByEmail(String email);
    
    // Find by username
    Optional<Farmer> findByUsername(String username);
    
    // Find by email or username (for login)
    @Query("SELECT f FROM Farmer f WHERE f.email = :identifier OR f.username = :identifier")
    Optional<Farmer> findByEmailOrUsername(String identifier);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Search farmers by full name, username, or email
    @Query("SELECT f FROM Farmer f WHERE " +
           "LOWER(f.fullName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.username) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.farmName) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Farmer> searchFarmers(String search);
    
    // Count total farmers
    long count();
    
    // Find farmers by role
    List<Farmer> findByRole(String role);
}