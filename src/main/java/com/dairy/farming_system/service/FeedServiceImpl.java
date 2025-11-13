package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.FeedInventory;
import com.dairy.farming_system.repository.FeedInventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FeedServiceImpl implements FeedService {

    @Autowired
    private FeedInventoryRepository feedInventoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getAllFeedInventory() {
        return feedInventoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FeedInventory> getFeedInventoryById(Long id) {
        return feedInventoryRepository.findById(id);
    }

    @Override
    public FeedInventory saveFeedInventory(FeedInventory feedInventory) {
        feedInventory.calculateTotalValue();
        return feedInventoryRepository.save(feedInventory);
    }

    @Override
    public FeedInventory updateFeedInventory(Long id, FeedInventory feedInventory) {
        FeedInventory existingFeed = feedInventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feed inventory not found with id: " + id));
        
        existingFeed.setFeedName(feedInventory.getFeedName());
        existingFeed.setFeedType(feedInventory.getFeedType());
        existingFeed.setQuantityAvailable(feedInventory.getQuantityAvailable());
        existingFeed.setUnit(feedInventory.getUnit());
        existingFeed.setPricePerUnit(feedInventory.getPricePerUnit());
        existingFeed.setMinimumStockLevel(feedInventory.getMinimumStockLevel());
        existingFeed.setSupplierName(feedInventory.getSupplierName());
        existingFeed.setPurchaseDate(feedInventory.getPurchaseDate());
        existingFeed.setExpiryDate(feedInventory.getExpiryDate());
        existingFeed.setBatchNumber(feedInventory.getBatchNumber());
        existingFeed.setStorageLocation(feedInventory.getStorageLocation());
        existingFeed.setNotes(feedInventory.getNotes());
        
        existingFeed.calculateTotalValue();
        
        return feedInventoryRepository.save(existingFeed);
    }

    @Override
    public void deleteFeedInventory(Long id) {
        feedInventoryRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getFeedInventoryByType(String feedType) {
        return feedInventoryRepository.findByFeedType(feedType);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getFeedInventoryBySupplier(String supplierName) {
        return feedInventoryRepository.findBySupplierName(supplierName);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getFeedInventoryByLocation(String location) {
        return feedInventoryRepository.findByStorageLocation(location);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getLowStockFeeds() {
        return feedInventoryRepository.findLowStockFeeds();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getExpiredFeeds() {
        return feedInventoryRepository.findExpiredFeeds();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getFeedsExpiringSoon(int days) {
        LocalDate targetDate = LocalDate.now().plusDays(days);
        return feedInventoryRepository.findFeedsExpiringSoon(targetDate);
    }

    @Override
    public FeedInventory updateFeedQuantity(Long id, Double quantityChange) {
        FeedInventory feed = feedInventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feed inventory not found with id: " + id));
        
        feed.updateQuantity(quantityChange);
        return feedInventoryRepository.save(feed);
    }

    @Override
    @Transactional(readOnly = true)
    public Double getTotalInventoryValue() {
        List<FeedInventory> allFeeds = feedInventoryRepository.findAll();
        return allFeeds.stream()
                .mapToDouble(feed -> feed.getTotalValue() != null ? 
                    feed.getTotalValue().doubleValue() : 0.0)
                .sum();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Object[]> getInventoryValueByType() {
        // This would typically use a custom repository method with @Query
        // For now, return empty list - implement as needed
        return List.of();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> searchFeedsByName(String name) {
        List<FeedInventory> allFeeds = feedInventoryRepository.findAll();
        return allFeeds.stream()
                .filter(feed -> feed.getFeedName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedInventory> getFeedsPurchasedAfter(LocalDate date) {
        return feedInventoryRepository.findByPurchaseDateAfter(date);
    }
}