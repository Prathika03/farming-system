package com.dairy.farming_system.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DashboardStats {
    private Long totalCows;
    private Long milkingCows;
    private Long pregnantCows;
    private Long dryCows;
    private Long sickCows;
    private Long totalFarmers;
    private BigDecimal todayMilkProduction;
    private BigDecimal weeklyMilkProduction;
    private BigDecimal monthlyMilkProduction;
    private BigDecimal todayRevenue;
    private BigDecimal monthlyRevenue;
    private Long upcomingCalvings;
    private Long healthIssues;
    private BigDecimal feedStockLevel;
    private BigDecimal feedConsumptionRate;

    // Constructors
    public DashboardStats() {
    }

    public DashboardStats(Long totalCows, Long milkingCows, Long pregnantCows, Long dryCows, 
                         Long sickCows, Long totalFarmers, BigDecimal todayMilkProduction, 
                         BigDecimal weeklyMilkProduction, BigDecimal monthlyMilkProduction, 
                         BigDecimal todayRevenue, BigDecimal monthlyRevenue, Long upcomingCalvings, 
                         Long healthIssues, BigDecimal feedStockLevel, BigDecimal feedConsumptionRate) {
        this.totalCows = totalCows;
        this.milkingCows = milkingCows;
        this.pregnantCows = pregnantCows;
        this.dryCows = dryCows;
        this.sickCows = sickCows;
        this.totalFarmers = totalFarmers;
        this.todayMilkProduction = todayMilkProduction;
        this.weeklyMilkProduction = weeklyMilkProduction;
        this.monthlyMilkProduction = monthlyMilkProduction;
        this.todayRevenue = todayRevenue;
        this.monthlyRevenue = monthlyRevenue;
        this.upcomingCalvings = upcomingCalvings;
        this.healthIssues = healthIssues;
        this.feedStockLevel = feedStockLevel;
        this.feedConsumptionRate = feedConsumptionRate;
    }

    // Getters and Setters
    public Long getTotalCows() {
        return totalCows;
    }

    public void setTotalCows(Long totalCows) {
        this.totalCows = totalCows;
    }

    public Long getMilkingCows() {
        return milkingCows;
    }

    public void setMilkingCows(Long milkingCows) {
        this.milkingCows = milkingCows;
    }

    public Long getPregnantCows() {
        return pregnantCows;
    }

    public void setPregnantCows(Long pregnantCows) {
        this.pregnantCows = pregnantCows;
    }

    public Long getDryCows() {
        return dryCows;
    }

    public void setDryCows(Long dryCows) {
        this.dryCows = dryCows;
    }

    public Long getSickCows() {
        return sickCows;
    }

    public void setSickCows(Long sickCows) {
        this.sickCows = sickCows;
    }

    public Long getTotalFarmers() {
        return totalFarmers;
    }

    public void setTotalFarmers(Long totalFarmers) {
        this.totalFarmers = totalFarmers;
    }

    public BigDecimal getTodayMilkProduction() {
        return todayMilkProduction;
    }

    public void setTodayMilkProduction(BigDecimal todayMilkProduction) {
        this.todayMilkProduction = todayMilkProduction;
    }

    public BigDecimal getWeeklyMilkProduction() {
        return weeklyMilkProduction;
    }

    public void setWeeklyMilkProduction(BigDecimal weeklyMilkProduction) {
        this.weeklyMilkProduction = weeklyMilkProduction;
    }

    public BigDecimal getMonthlyMilkProduction() {
        return monthlyMilkProduction;
    }

    public void setMonthlyMilkProduction(BigDecimal monthlyMilkProduction) {
        this.monthlyMilkProduction = monthlyMilkProduction;
    }

    public BigDecimal getTodayRevenue() {
        return todayRevenue;
    }

    public void setTodayRevenue(BigDecimal todayRevenue) {
        this.todayRevenue = todayRevenue;
    }

    public BigDecimal getMonthlyRevenue() {
        return monthlyRevenue;
    }

    public void setMonthlyRevenue(BigDecimal monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }

    public Long getUpcomingCalvings() {
        return upcomingCalvings;
    }

    public void setUpcomingCalvings(Long upcomingCalvings) {
        this.upcomingCalvings = upcomingCalvings;
    }

    public Long getHealthIssues() {
        return healthIssues;
    }

    public void setHealthIssues(Long healthIssues) {
        this.healthIssues = healthIssues;
    }

    public BigDecimal getFeedStockLevel() {
        return feedStockLevel;
    }

    public void setFeedStockLevel(BigDecimal feedStockLevel) {
        this.feedStockLevel = feedStockLevel;
    }

    public BigDecimal getFeedConsumptionRate() {
        return feedConsumptionRate;
    }

    public void setFeedConsumptionRate(BigDecimal feedConsumptionRate) {
        this.feedConsumptionRate = feedConsumptionRate;
    }

    // Utility methods with modern BigDecimal API
    public BigDecimal getMilkProductionGrowth() {
        if (weeklyMilkProduction != null && monthlyMilkProduction != null) {
            if (weeklyMilkProduction.compareTo(BigDecimal.ZERO) > 0) {
                return monthlyMilkProduction.divide(weeklyMilkProduction, 2, RoundingMode.HALF_UP)
                       .subtract(BigDecimal.ONE).multiply(BigDecimal.valueOf(100));
            }
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getRevenueGrowth() {
        if (todayRevenue != null && monthlyRevenue != null) {
            BigDecimal dailyAvgRevenue = monthlyRevenue.divide(BigDecimal.valueOf(30), 2, RoundingMode.HALF_UP);
            if (dailyAvgRevenue.compareTo(BigDecimal.ZERO) > 0) {
                return todayRevenue.divide(dailyAvgRevenue, 2, RoundingMode.HALF_UP)
                       .subtract(BigDecimal.ONE).multiply(BigDecimal.valueOf(100));
            }
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getHealthRate() {
        if (totalCows != null && totalCows > 0 && sickCows != null) {
            return BigDecimal.valueOf((totalCows - sickCows) * 100.0 / totalCows)
                   .setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    // Additional utility methods
    public BigDecimal getPregnancyRate() {
        if (totalCows != null && totalCows > 0 && pregnantCows != null) {
            return BigDecimal.valueOf(pregnantCows * 100.0 / totalCows)
                   .setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getMilkingRate() {
        if (totalCows != null && totalCows > 0 && milkingCows != null) {
            return BigDecimal.valueOf(milkingCows * 100.0 / totalCows)
                   .setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getAverageDailyMilkPerCow() {
        if (milkingCows != null && milkingCows > 0 && todayMilkProduction != null) {
            return todayMilkProduction.divide(BigDecimal.valueOf(milkingCows), 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getFeedStockStatus() {
        if (feedStockLevel != null && feedConsumptionRate != null) {
            if (feedConsumptionRate.compareTo(BigDecimal.ZERO) > 0) {
                return feedStockLevel.divide(feedConsumptionRate, 1, RoundingMode.HALF_UP);
            }
        }
        return BigDecimal.ZERO;
    }

    public String getFeedStockStatusText() {
        BigDecimal status = getFeedStockStatus();
        if (status.compareTo(BigDecimal.valueOf(7)) >= 0) {
            return "Good";
        } else if (status.compareTo(BigDecimal.valueOf(3)) >= 0) {
            return "Low";
        } else {
            return "Critical";
        }
    }

    public BigDecimal getCalvingRate() {
        if (pregnantCows != null && pregnantCows > 0 && upcomingCalvings != null) {
            return BigDecimal.valueOf(upcomingCalvings * 100.0 / pregnantCows)
                   .setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return "DashboardStats{" +
                "totalCows=" + totalCows +
                ", milkingCows=" + milkingCows +
                ", pregnantCows=" + pregnantCows +
                ", dryCows=" + dryCows +
                ", sickCows=" + sickCows +
                ", totalFarmers=" + totalFarmers +
                ", todayMilkProduction=" + todayMilkProduction +
                ", weeklyMilkProduction=" + weeklyMilkProduction +
                ", monthlyMilkProduction=" + monthlyMilkProduction +
                ", todayRevenue=" + todayRevenue +
                ", monthlyRevenue=" + monthlyRevenue +
                ", upcomingCalvings=" + upcomingCalvings +
                ", healthIssues=" + healthIssues +
                ", feedStockLevel=" + feedStockLevel +
                ", feedConsumptionRate=" + feedConsumptionRate +
                '}';
    }

    // Builder pattern for easier object creation
    public static class Builder {
        private Long totalCows;
        private Long milkingCows;
        private Long pregnantCows;
        private Long dryCows;
        private Long sickCows;
        private Long totalFarmers;
        private BigDecimal todayMilkProduction;
        private BigDecimal weeklyMilkProduction;
        private BigDecimal monthlyMilkProduction;
        private BigDecimal todayRevenue;
        private BigDecimal monthlyRevenue;
        private Long upcomingCalvings;
        private Long healthIssues;
        private BigDecimal feedStockLevel;
        private BigDecimal feedConsumptionRate;

        public Builder totalCows(Long totalCows) {
            this.totalCows = totalCows;
            return this;
        }

        public Builder milkingCows(Long milkingCows) {
            this.milkingCows = milkingCows;
            return this;
        }

        public Builder pregnantCows(Long pregnantCows) {
            this.pregnantCows = pregnantCows;
            return this;
        }

        public Builder dryCows(Long dryCows) {
            this.dryCows = dryCows;
            return this;
        }

        public Builder sickCows(Long sickCows) {
            this.sickCows = sickCows;
            return this;
        }

        public Builder totalFarmers(Long totalFarmers) {
            this.totalFarmers = totalFarmers;
            return this;
        }

        public Builder todayMilkProduction(BigDecimal todayMilkProduction) {
            this.todayMilkProduction = todayMilkProduction;
            return this;
        }

        public Builder weeklyMilkProduction(BigDecimal weeklyMilkProduction) {
            this.weeklyMilkProduction = weeklyMilkProduction;
            return this;
        }

        public Builder monthlyMilkProduction(BigDecimal monthlyMilkProduction) {
            this.monthlyMilkProduction = monthlyMilkProduction;
            return this;
        }

        public Builder todayRevenue(BigDecimal todayRevenue) {
            this.todayRevenue = todayRevenue;
            return this;
        }

        public Builder monthlyRevenue(BigDecimal monthlyRevenue) {
            this.monthlyRevenue = monthlyRevenue;
            return this;
        }

        public Builder upcomingCalvings(Long upcomingCalvings) {
            this.upcomingCalvings = upcomingCalvings;
            return this;
        }

        public Builder healthIssues(Long healthIssues) {
            this.healthIssues = healthIssues;
            return this;
        }

        public Builder feedStockLevel(BigDecimal feedStockLevel) {
            this.feedStockLevel = feedStockLevel;
            return this;
        }

        public Builder feedConsumptionRate(BigDecimal feedConsumptionRate) {
            this.feedConsumptionRate = feedConsumptionRate;
            return this;
        }

        public DashboardStats build() {
            return new DashboardStats(
                totalCows, milkingCows, pregnantCows, dryCows, sickCows,
                totalFarmers, todayMilkProduction, weeklyMilkProduction, monthlyMilkProduction,
                todayRevenue, monthlyRevenue, upcomingCalvings, healthIssues,
                feedStockLevel, feedConsumptionRate
            );
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}