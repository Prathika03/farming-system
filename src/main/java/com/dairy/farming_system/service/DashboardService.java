package com.dairy.farming_system.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Arrays;

@Service
public class DashboardService {

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Mock data - replace with actual database queries
        stats.put("totalCows", 150);
        stats.put("totalFarmers", 25);
        stats.put("milkProduced", 1250.5);
        stats.put("healthAlerts", 3);
        stats.put("pregnantCows", 12);
        stats.put("activeCows", 135);
        
        return stats;
    }

    public List<Map<String, Object>> getRecentActivities() {
        // Mock recent activities
        return Arrays.asList(
            Map.of("activity", "New cow added: Bella", "time", "2 hours ago"),
            Map.of("activity", "Milk record updated", "time", "4 hours ago"),
            Map.of("activity", "Health check completed", "time", "1 day ago")
        );
    }

    public List<Map<String, Object>> getRecentMilkRecords() {
        // Mock milk records
        return Arrays.asList(
            Map.of("cowName", "Bella", "quantity", 25.5, "date", "2025-01-10", "status", "Normal"),
            Map.of("cowName", "Daisy", "quantity", 22.0, "date", "2025-01-10", "status", "Normal"),
            Map.of("cowName", "Molly", "quantity", 18.5, "date", "2025-01-10", "status", "Low")
        );
    }
}