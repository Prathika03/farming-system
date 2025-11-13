package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Cow;
import com.dairy.farming_system.entity.Milk;  // Changed from MilkProduction to Milk
import com.dairy.farming_system.repository.CowRepository;
import com.dairy.farming_system.repository.MilkRepository;  // Changed from MilkProductionRepository to MilkRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private CowRepository cowRepository;

    @Autowired
    private MilkRepository milkRepository;  // Changed to MilkRepository

    public Map<String, Object> generateFarmReport() {
        Map<String, Object> report = new HashMap<>();
        
        // Basic farm statistics
        long totalCows = cowRepository.count();
        long activeCows = cowRepository.findByStatus("ACTIVE").size();
        
        report.put("totalCows", totalCows);
        report.put("activeCows", activeCows);
        report.put("inactiveCows", totalCows - activeCows);
        
        // Production statistics
        List<Milk> allProductions = milkRepository.findAll();  // Changed to Milk
        double totalMilkProduction = allProductions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() : 0.0)
                .sum();
        double averageDailyProduction = allProductions.isEmpty() ? 0.0 : totalMilkProduction / allProductions.size();
        
        report.put("totalMilkProduction", totalMilkProduction);
        report.put("averageDailyProduction", averageDailyProduction);
        report.put("productionRecordsCount", allProductions.size());
        
        // Health statistics
        List<Cow> allCows = cowRepository.findAll();
        long healthyCows = allCows.stream()
                .filter(cow -> "HEALTHY".equalsIgnoreCase(cow.getHealthStatus()) || "GOOD".equalsIgnoreCase(cow.getHealthStatus()))
                .count();
        
        report.put("healthyCows", healthyCows);
        report.put("cowsNeedingAttention", totalCows - healthyCows);
        
        // Breed distribution
        Map<String, Long> breedDistribution = new HashMap<>();
        allCows.forEach(cow -> {
            String breed = cow.getBreed() != null ? cow.getBreed() : "Unknown";
            breedDistribution.merge(breed, 1L, Long::sum);
        });
        report.put("breedDistribution", breedDistribution);
        
        return report;
    }

    public Map<String, Object> generateProductionReport(LocalDate startDate, LocalDate endDate) {
        Map<String, Object> report = new HashMap<>();
        
        List<Milk> productions = milkRepository.findByProductionDateBetween(startDate, endDate);  // Changed to Milk
        
        double totalProduction = productions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() : 0.0)
                .sum();
        
        double averageProduction = productions.isEmpty() ? 0.0 : totalProduction / productions.size();
        
        report.put("period", startDate + " to " + endDate);
        report.put("totalProduction", totalProduction);
        report.put("averageDailyProduction", averageProduction);
        report.put("numberOfRecords", productions.size());
        report.put("productions", productions);
        
        return report;
    }

    public Map<String, Object> generateCowHealthReport() {
        Map<String, Object> report = new HashMap<>();
        
        List<Cow> allCows = cowRepository.findAll();
        
        Map<String, Long> healthStatusCount = new HashMap<>();
        Map<String, Long> statusCount = new HashMap<>();
        
        allCows.forEach(cow -> {
            // Health status count
            String healthStatus = cow.getHealthStatus() != null ? cow.getHealthStatus() : "UNKNOWN";
            healthStatusCount.merge(healthStatus, 1L, Long::sum);
            
            // General status count
            String status = cow.getStatus() != null ? cow.getStatus() : "UNKNOWN";
            statusCount.merge(status, 1L, Long::sum);
        });
        
        report.put("totalCows", allCows.size());
        report.put("healthStatusDistribution", healthStatusCount);
        report.put("statusDistribution", statusCount);
        
        // Cows needing attention (health status not "HEALTHY" or "GOOD")
        long cowsNeedingAttention = allCows.stream()
                .filter(cow -> {
                    String health = cow.getHealthStatus();
                    return health == null || 
                           (!"HEALTHY".equalsIgnoreCase(health) && !"GOOD".equalsIgnoreCase(health));
                })
                .count();
        
        report.put("cowsNeedingAttention", cowsNeedingAttention);
        
        return report;
    }

    public Map<String, Object> generateFinancialReport() {
        Map<String, Object> report = new HashMap<>();
        
        // This is a simplified financial report
        List<Cow> allCows = cowRepository.findAll();
        List<Milk> allProductions = milkRepository.findAll();  // Changed to Milk
        
        // Estimate costs and revenue
        double estimatedFeedCost = allCows.size() * 50.0; // $50 per cow per period
        double estimatedVetCost = allCows.size() * 20.0;  // $20 per cow per period
        double totalMilkRevenue = allProductions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() * 0.5 : 0.0) // $0.5 per liter
                .sum();
        
        double totalCost = estimatedFeedCost + estimatedVetCost;
        double netProfit = totalMilkRevenue - totalCost;
        
        report.put("totalRevenue", totalMilkRevenue);
        report.put("totalCost", totalCost);
        report.put("netProfit", netProfit);
        report.put("estimatedFeedCost", estimatedFeedCost);
        report.put("estimatedVetCost", estimatedVetCost);
        report.put("milkPricePerLiter", 0.5);
        
        return report;
    }

    public Map<String, Object> generateMonthlyReport(int year, int month) {
        Map<String, Object> report = new HashMap<>();
        
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        
        // Get productions for the month using date range
        List<Milk> monthlyProductions = milkRepository.findByProductionDateBetween(startDate, endDate);  // Changed to Milk
        
        double monthlyProduction = monthlyProductions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() : 0.0)
                .sum();
        
        // Cow statistics for the month
        long totalCows = cowRepository.count();
        long activeCows = cowRepository.findByStatus("ACTIVE").size();
        
        report.put("year", year);
        report.put("month", month);
        report.put("monthlyProduction", monthlyProduction);
        report.put("averageDailyProduction", monthlyProduction / monthlyProductions.size());
        report.put("totalCows", totalCows);
        report.put("activeCows", activeCows);
        report.put("productionRecords", monthlyProductions.size());
        
        return report;
    }

    public Map<String, Object> generateQuickStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalCows = cowRepository.count();
        long activeCows = cowRepository.findByStatus("ACTIVE").size();
        
        // Get today's production using findByProductionDate
        List<Milk> todayProductions = milkRepository.findByProductionDate(LocalDate.now());  // Changed to Milk
        double todayProduction = todayProductions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() : 0.0)
                .sum();
        
        stats.put("totalCows", totalCows);
        stats.put("activeCows", activeCows);
        stats.put("todayProduction", todayProduction);
        stats.put("cowsNeedingAttention", totalCows - activeCows);
        stats.put("todayRecords", todayProductions.size());
        
        return stats;
    }

    // Additional method for weekly report
    public Map<String, Object> generateWeeklyReport() {
        Map<String, Object> report = new HashMap<>();
        
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(7);
        
        List<Milk> weeklyProductions = milkRepository.findByProductionDateBetween(startDate, endDate);  // Changed to Milk
        
        double weeklyProduction = weeklyProductions.stream()
                .mapToDouble(prod -> prod.getQuantity() != null ? prod.getQuantity() : 0.0)
                .sum();
        
        report.put("period", startDate + " to " + endDate);
        report.put("weeklyProduction", weeklyProduction);
        report.put("averageDailyProduction", weeklyProduction / 7);
        report.put("productionRecords", weeklyProductions.size());
        
        return report;
    }
}