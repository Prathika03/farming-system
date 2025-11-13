package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Milk;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {
    
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);
    
    // Quality thresholds
    private static final Double MIN_FAT_CONTENT = 3.5;
    private static final Double MAX_TEMPERATURE = 6.0;
    private static final Double MIN_TEMPERATURE = 4.0;
    private static final Integer MAX_SOMATIC_CELL_COUNT = 400000;
    private static final Double LOW_PRODUCTION_THRESHOLD = 15.0;

    public void notifyMilkQualityIssue(Milk milkRecord) {
        try {
            log.warn("Milk quality issue detected for animal: {}", milkRecord.getAnimalId());
            
            StringBuilder message = new StringBuilder();
            message.append("ALERT: Milk Quality Issue Detected\n");
            message.append("Animal ID: ").append(milkRecord.getAnimalId()).append("\n");
            message.append("Cow Name: ").append(milkRecord.getCowName() != null ? milkRecord.getCowName() : "Unknown").append("\n");
            message.append("Date: ").append(milkRecord.getProductionDate()).append("\n");
            message.append("Quantity: ").append(milkRecord.getQuantity()).append("L\n");
            
            if (milkRecord.getFatPercentage() != null && milkRecord.getFatPercentage() < MIN_FAT_CONTENT) {
                message.append("⚠️ Low Fat Content: ").append(milkRecord.getFatPercentage())
                       .append("% (Min: ").append(MIN_FAT_CONTENT).append("%)\n");
            }
            
            if (milkRecord.getSomaticCellCount() != null && milkRecord.getSomaticCellCount() > MAX_SOMATIC_CELL_COUNT) {
                message.append("⚠️ High Somatic Cell Count: ").append(milkRecord.getSomaticCellCount())
                       .append(" (Max: ").append(MAX_SOMATIC_CELL_COUNT).append(")\n");
            }
            
            if (milkRecord.getTemperature() != null && 
                (milkRecord.getTemperature() < MIN_TEMPERATURE || milkRecord.getTemperature() > MAX_TEMPERATURE)) {
                message.append("⚠️ Abnormal Temperature: ").append(milkRecord.getTemperature())
                       .append("°C (Normal: ").append(MIN_TEMPERATURE).append("-").append(MAX_TEMPERATURE).append("°C)\n");
            }
            
            String quality = milkRecord.getQuality();
            if (quality != null && !quality.isEmpty()) {
                message.append("Quality Note: ").append(quality).append("\n");
            }
            
            System.out.println(message.toString());
            
        } catch (Exception e) {
            log.error("Error sending milk quality notification", e);
        }
    }

    public void notifyLowProduction(Milk milkRecord, Double expectedQuantity) {
        try {
            Double quantity = milkRecord.getQuantity();
            if (quantity != null && quantity < expectedQuantity) {
                String message = String.format(
                    "ALERT: Low Milk Production\n" +
                    "Animal ID: %s\n" +
                    "Cow Name: %s\n" +
                    "Date: %s\n" +
                    "Expected: %.2fL, Actual: %.2fL\n" +
                    "Deficit: %.2fL (%.1f%%)",
                    milkRecord.getAnimalId(), 
                    milkRecord.getCowName() != null ? milkRecord.getCowName() : "Unknown",
                    milkRecord.getProductionDate(),
                    expectedQuantity, quantity,
                    expectedQuantity - quantity,
                    ((expectedQuantity - quantity) / expectedQuantity) * 100
                );
                
                log.warn("Low milk production detected: {}", message);
                System.out.println(message);
            }
        } catch (Exception e) {
            log.error("Error sending low production notification", e);
        }
    }

    public void sendDailyQualityReport(List<Milk> todaysRecords) {
        try {
            int qualityIssues = 0;
            int lowProductionIssues = 0;
            int healthAlerts = 0;
            double totalProduction = 0.0;
            
            for (Milk record : todaysRecords) {
                if (record != null) {
                    if (record.getQuantity() != null) {
                        totalProduction += record.getQuantity();
                    }
                    
                    boolean hasQualityIssue = (record.getFatPercentage() != null && record.getFatPercentage() < MIN_FAT_CONTENT) ||
                                            (record.getSomaticCellCount() != null && record.getSomaticCellCount() > MAX_SOMATIC_CELL_COUNT) ||
                                            (record.getTemperature() != null && 
                                             (record.getTemperature() < MIN_TEMPERATURE || record.getTemperature() > MAX_TEMPERATURE)) ||
                                            (record.getQuality() != null && !record.getQuality().isEmpty());
                    
                    if (hasQualityIssue) {
                        qualityIssues++;
                    }
                    
                    if (record.getQuantity() != null && record.getQuantity() < LOW_PRODUCTION_THRESHOLD) {
                        lowProductionIssues++;
                    }
                    
                    if (record.getSomaticCellCount() != null && record.getSomaticCellCount() > MAX_SOMATIC_CELL_COUNT) {
                        healthAlerts++;
                    }
                }
            }
            
            String report = String.format(
                "DAILY QUALITY REPORT\n" +
                "====================\n" +
                "Total Records: %d\n" +
                "Total Production: %.2fL\n" +
                "Quality Issues: %d\n" +
                "Low Production Alerts: %d\n" +
                "Health Alerts: %d\n" +
                "Average Production: %.2fL\n" +
                "====================",
                todaysRecords.size(),
                totalProduction,
                qualityIssues,
                lowProductionIssues,
                healthAlerts,
                todaysRecords.isEmpty() ? 0.0 : totalProduction / todaysRecords.size()
            );
            
            if (qualityIssues > 0 || lowProductionIssues > 0 || healthAlerts > 0) {
                log.warn("Daily quality report generated with issues");
            } else {
                log.info("Daily quality report: All records passed quality checks");
            }
            
            System.out.println(report);
            
        } catch (Exception e) {
            log.error("Error sending daily quality report", e);
        }
    }

    public void notifyHealthCheckRequired(String animalId, String reason) {
        try {
            String message = String.format(
                "HEALTH CHECK REQUIRED\n" +
                "=====================\n" +
                "Animal ID: %s\n" +
                "Reason: %s\n" +
                "Action: Please schedule veterinary checkup\n" +
                "Priority: HIGH\n" +
                "=====================",
                animalId, reason
            );
            
            log.warn("Health check required for animal {}: {}", animalId, reason);
            System.out.println(message);
        } catch (Exception e) {
            log.error("Error sending health check notification", e);
        }
    }

    public void performQualityCheck(Milk milkRecord) {
        notifyMilkQualityIssue(milkRecord);
        notifyLowProduction(milkRecord, 20.0);
    }
}