package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.Milk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface MilkRepository extends JpaRepository<Milk, Long> {
    
    // Spring Data JPA will automatically implement these methods based on method names
    List<Milk> findByProductionDate(LocalDate date);
    
    List<Milk> findByAnimalId(String animalId);
    
    List<Milk> findByProductionDateBetween(LocalDate startDate, LocalDate endDate);
}