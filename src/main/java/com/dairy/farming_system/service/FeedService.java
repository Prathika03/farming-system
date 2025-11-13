package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.FeedInventory;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FeedService {
    
    // Basic CRUD operations
    List<FeedInventory> getAllFeedInventory();
    Optional<FeedInventory> getFeedInventoryById(Long id);
    FeedInventory saveFeedInventory(FeedInventory feedInventory);
    FeedInventory updateFeedInventory(Long id, FeedInventory feedInventory);
    void deleteFeedInventory(Long id);
    
    // Filter methods
    List<FeedInventory> getFeedInventoryByType(String feedType);
    List<FeedInventory> getFeedInventoryBySupplier(String supplierName);
    List<FeedInventory> getFeedInventoryByLocation(String location);
    
    // Specialized queries
    List<FeedInventory> getLowStockFeeds();
    List<FeedInventory> getExpiredFeeds();
    List<FeedInventory> getFeedsExpiringSoon(int days);
    
    // Inventory management
    FeedInventory updateFeedQuantity(Long id, Double quantityChange);
    Double getTotalInventoryValue();
    List<Object[]> getInventoryValueByType();
    
    // Search methods
    List<FeedInventory> searchFeedsByName(String name);
    List<FeedInventory> getFeedsPurchasedAfter(LocalDate date);
}