package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.FeedInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FeedInventoryRepository extends JpaRepository<FeedInventory, Long> {
    
    // Find feeds by type
    List<FeedInventory> findByFeedType(String feedType);
    
    // Find feeds by supplier
    List<FeedInventory> findBySupplierName(String supplierName);
    
    // Find low stock feeds
    @Query("SELECT fi FROM FeedInventory fi WHERE fi.quantityAvailable <= fi.minimumStockLevel")
    List<FeedInventory> findLowStockFeeds();
    
    // Find expired feeds
    @Query("SELECT fi FROM FeedInventory fi WHERE fi.expiryDate < CURRENT_DATE")
    List<FeedInventory> findExpiredFeeds();
    
    // Find feeds expiring soon
    @Query("SELECT fi FROM FeedInventory fi WHERE fi.expiryDate BETWEEN CURRENT_DATE AND :targetDate")
    List<FeedInventory> findFeedsExpiringSoon(@Param("targetDate") LocalDate targetDate);
    
    // Find feeds by storage location
    List<FeedInventory> findByStorageLocation(String storageLocation);
    
    // Find feeds with quantity less than specified amount
    List<FeedInventory> findByQuantityAvailableLessThan(Double quantity);
    
    // Find feeds purchased after certain date
    List<FeedInventory> findByPurchaseDateAfter(LocalDate date);
}