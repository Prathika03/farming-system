package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.Cow;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CowRepository extends JpaRepository<Cow, Long> {
    
    // This should now work since we added farmerId to Cow entity
    Page<Cow> findByFarmerId(Long farmerId, Pageable pageable);
    
    // Additional useful methods
    List<Cow> findByFarmerId(Long farmerId);
    
    List<Cow> findByStatus(String status);
    
    List<Cow> findByBreed(String breed);
    
    List<Cow> findByHealthStatus(String healthStatus);
    
    @Query("SELECT c FROM Cow c WHERE c.farmerId = :farmerId AND c.status = 'ACTIVE'")
    List<Cow> findActiveCowsByFarmerId(@Param("farmerId") Long farmerId);
    
    @Query("SELECT COUNT(c) FROM Cow c WHERE c.farmerId = :farmerId")
    Long countByFarmerId(@Param("farmerId") Long farmerId);
    
    @Query("SELECT c FROM Cow c WHERE c.farmerId = :farmerId AND " +
           "(LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(c.breed) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(c.healthStatus) LIKE LOWER(CONCAT('%', :search, '%')))")
    List<Cow> searchCowsByFarmer(@Param("farmerId") Long farmerId, @Param("search") String search);
    
    Optional<Cow> findByIdAndFarmerId(Long id, Long farmerId);
}