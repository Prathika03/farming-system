package com.dairy.farming_system.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class ReportDTO {
    private String reportType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String period;
    private Integer year;
    private Integer month;
    
    // Milk Production Report Fields
    private BigDecimal totalMilkProduction;
    private BigDecimal avgDailyProduction;
    private BigDecimal totalRevenue;
    private BigDecimal avgPricePerLiter;
    private Integer totalMilkingCows;
    private BigDecimal avgMilkPerCow;
    private Map<String, BigDecimal> productionBySession;
    private Map<String, BigDecimal> productionByBreed;
    private List<CowProductionSummary> topProducingCows;
    private List<DailyProduction> dailyProductionTrend;
    
    // Financial Report Fields
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netProfit;
    private BigDecimal profitMargin;
    private Map<String, BigDecimal> incomeByCategory;
    private Map<String, BigDecimal> expensesByCategory;
    private List<MonthlyFinancial> monthlyFinancials;
    
    // Health Report Fields
    private Integer totalHealthRecords;
    private Integer healthyCows;
    private Integer sickCows;
    private Integer underTreatment;
    private BigDecimal totalHealthCost;
    private Map<String, Integer> healthIssuesByType;
    private Map<String, BigDecimal> costByTreatment;
    private List<HealthSummary> monthlyHealthSummary;
    
    // Breeding Report Fields
    private Integer totalBreedings;
    private Integer successfulBreedings;
    private Integer failedBreedings;
    private Integer pregnantCows;
    private Integer calvedThisPeriod;
    private BigDecimal successRate;
    private Map<String, Integer> breedingByMethod;
    private List<BreedingSummary> monthlyBreedingSummary;

    // Constructors
    public ReportDTO() {
    }

    public ReportDTO(String reportType, LocalDate startDate, LocalDate endDate) {
        this.reportType = reportType;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Inner classes for nested data
    public static class CowProductionSummary {
        private String cowName;
        private String tagNumber;
        private BigDecimal totalProduction;
        private BigDecimal avgDailyProduction;
        private String efficiency;

        public CowProductionSummary() {
        }

        public CowProductionSummary(String cowName, String tagNumber, BigDecimal totalProduction, 
                                  BigDecimal avgDailyProduction, String efficiency) {
            this.cowName = cowName;
            this.tagNumber = tagNumber;
            this.totalProduction = totalProduction;
            this.avgDailyProduction = avgDailyProduction;
            this.efficiency = efficiency;
        }

        // Getters and Setters
        public String getCowName() { return cowName; }
        public void setCowName(String cowName) { this.cowName = cowName; }
        public String getTagNumber() { return tagNumber; }
        public void setTagNumber(String tagNumber) { this.tagNumber = tagNumber; }
        public BigDecimal getTotalProduction() { return totalProduction; }
        public void setTotalProduction(BigDecimal totalProduction) { this.totalProduction = totalProduction; }
        public BigDecimal getAvgDailyProduction() { return avgDailyProduction; }
        public void setAvgDailyProduction(BigDecimal avgDailyProduction) { this.avgDailyProduction = avgDailyProduction; }
        public String getEfficiency() { return efficiency; }
        public void setEfficiency(String efficiency) { this.efficiency = efficiency; }
    }

    public static class DailyProduction {
        private LocalDate date;
        private BigDecimal production;
        private Integer milkingCows;
        private BigDecimal avgPerCow;

        public DailyProduction() {
        }

        public DailyProduction(LocalDate date, BigDecimal production, Integer milkingCows, BigDecimal avgPerCow) {
            this.date = date;
            this.production = production;
            this.milkingCows = milkingCows;
            this.avgPerCow = avgPerCow;
        }

        // Getters and Setters
        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }
        public BigDecimal getProduction() { return production; }
        public void setProduction(BigDecimal production) { this.production = production; }
        public Integer getMilkingCows() { return milkingCows; }
        public void setMilkingCows(Integer milkingCows) { this.milkingCows = milkingCows; }
        public BigDecimal getAvgPerCow() { return avgPerCow; }
        public void setAvgPerCow(BigDecimal avgPerCow) { this.avgPerCow = avgPerCow; }
    }

    public static class MonthlyFinancial {
        private String month;
        private BigDecimal income;
        private BigDecimal expenses;
        private BigDecimal profit;
        private BigDecimal profitMargin;

        public MonthlyFinancial() {
        }

        public MonthlyFinancial(String month, BigDecimal income, BigDecimal expenses) {
            this.month = month;
            this.income = income;
            this.expenses = expenses;
            this.profit = income.subtract(expenses);
            if (income.compareTo(BigDecimal.ZERO) > 0) {
                this.profitMargin = this.profit.divide(income, 4, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100));
            } else {
                this.profitMargin = BigDecimal.ZERO;
            }
        }

        // Getters and Setters
        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }
        public BigDecimal getIncome() { return income; }
        public void setIncome(BigDecimal income) { this.income = income; }
        public BigDecimal getExpenses() { return expenses; }
        public void setExpenses(BigDecimal expenses) { this.expenses = expenses; }
        public BigDecimal getProfit() { return profit; }
        public void setProfit(BigDecimal profit) { this.profit = profit; }
        public BigDecimal getProfitMargin() { return profitMargin; }
        public void setProfitMargin(BigDecimal profitMargin) { this.profitMargin = profitMargin; }
    }

    public static class HealthSummary {
        private String month;
        private Integer totalCases;
        private Integer resolvedCases;
        private BigDecimal totalCost;
        private BigDecimal avgCostPerCase;

        public HealthSummary() {
        }

        public HealthSummary(String month, Integer totalCases, Integer resolvedCases, BigDecimal totalCost) {
            this.month = month;
            this.totalCases = totalCases;
            this.resolvedCases = resolvedCases;
            this.totalCost = totalCost;
            if (totalCases > 0) {
                this.avgCostPerCase = totalCost.divide(BigDecimal.valueOf(totalCases), 2, RoundingMode.HALF_UP);
            } else {
                this.avgCostPerCase = BigDecimal.ZERO;
            }
        }

        // Getters and Setters
        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }
        public Integer getTotalCases() { return totalCases; }
        public void setTotalCases(Integer totalCases) { this.totalCases = totalCases; }
        public Integer getResolvedCases() { return resolvedCases; }
        public void setResolvedCases(Integer resolvedCases) { this.resolvedCases = resolvedCases; }
        public BigDecimal getTotalCost() { return totalCost; }
        public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }
        public BigDecimal getAvgCostPerCase() { return avgCostPerCase; }
        public void setAvgCostPerCase(BigDecimal avgCostPerCase) { this.avgCostPerCase = avgCostPerCase; }
    }

    public static class BreedingSummary {
        private String month;
        private Integer totalBreedings;
        private Integer successful;
        private Integer failed;
        private BigDecimal successRate;

        public BreedingSummary() {
        }

        public BreedingSummary(String month, Integer totalBreedings, Integer successful, Integer failed) {
            this.month = month;
            this.totalBreedings = totalBreedings;
            this.successful = successful;
            this.failed = failed;
            if (totalBreedings > 0) {
                this.successRate = BigDecimal.valueOf(successful * 100.0 / totalBreedings)
                        .setScale(1, RoundingMode.HALF_UP);
            } else {
                this.successRate = BigDecimal.ZERO;
            }
        }

        // Getters and Setters
        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }
        public Integer getTotalBreedings() { return totalBreedings; }
        public void setTotalBreedings(Integer totalBreedings) { this.totalBreedings = totalBreedings; }
        public Integer getSuccessful() { return successful; }
        public void setSuccessful(Integer successful) { this.successful = successful; }
        public Integer getFailed() { return failed; }
        public void setFailed(Integer failed) { this.failed = failed; }
        public BigDecimal getSuccessRate() { return successRate; }
        public void setSuccessRate(BigDecimal successRate) { this.successRate = successRate; }
    }

    // Getters and Setters for main class
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
    public BigDecimal getTotalMilkProduction() { return totalMilkProduction; }
    public void setTotalMilkProduction(BigDecimal totalMilkProduction) { this.totalMilkProduction = totalMilkProduction; }
    public BigDecimal getAvgDailyProduction() { return avgDailyProduction; }
    public void setAvgDailyProduction(BigDecimal avgDailyProduction) { this.avgDailyProduction = avgDailyProduction; }
    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(BigDecimal totalRevenue) { this.totalRevenue = totalRevenue; }
    public BigDecimal getAvgPricePerLiter() { return avgPricePerLiter; }
    public void setAvgPricePerLiter(BigDecimal avgPricePerLiter) { this.avgPricePerLiter = avgPricePerLiter; }
    public Integer getTotalMilkingCows() { return totalMilkingCows; }
    public void setTotalMilkingCows(Integer totalMilkingCows) { this.totalMilkingCows = totalMilkingCows; }
    public BigDecimal getAvgMilkPerCow() { return avgMilkPerCow; }
    public void setAvgMilkPerCow(BigDecimal avgMilkPerCow) { this.avgMilkPerCow = avgMilkPerCow; }
    public Map<String, BigDecimal> getProductionBySession() { return productionBySession; }
    public void setProductionBySession(Map<String, BigDecimal> productionBySession) { this.productionBySession = productionBySession; }
    public Map<String, BigDecimal> getProductionByBreed() { return productionByBreed; }
    public void setProductionByBreed(Map<String, BigDecimal> productionByBreed) { this.productionByBreed = productionByBreed; }
    public List<CowProductionSummary> getTopProducingCows() { return topProducingCows; }
    public void setTopProducingCows(List<CowProductionSummary> topProducingCows) { this.topProducingCows = topProducingCows; }
    public List<DailyProduction> getDailyProductionTrend() { return dailyProductionTrend; }
    public void setDailyProductionTrend(List<DailyProduction> dailyProductionTrend) { this.dailyProductionTrend = dailyProductionTrend; }
    public BigDecimal getTotalIncome() { return totalIncome; }
    public void setTotalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; }
    public BigDecimal getTotalExpenses() { return totalExpenses; }
    public void setTotalExpenses(BigDecimal totalExpenses) { this.totalExpenses = totalExpenses; }
    public BigDecimal getNetProfit() { return netProfit; }
    public void setNetProfit(BigDecimal netProfit) { this.netProfit = netProfit; }
    public BigDecimal getProfitMargin() { return profitMargin; }
    public void setProfitMargin(BigDecimal profitMargin) { this.profitMargin = profitMargin; }
    public Map<String, BigDecimal> getIncomeByCategory() { return incomeByCategory; }
    public void setIncomeByCategory(Map<String, BigDecimal> incomeByCategory) { this.incomeByCategory = incomeByCategory; }
    public Map<String, BigDecimal> getExpensesByCategory() { return expensesByCategory; }
    public void setExpensesByCategory(Map<String, BigDecimal> expensesByCategory) { this.expensesByCategory = expensesByCategory; }
    public List<MonthlyFinancial> getMonthlyFinancials() { return monthlyFinancials; }
    public void setMonthlyFinancials(List<MonthlyFinancial> monthlyFinancials) { this.monthlyFinancials = monthlyFinancials; }
    public Integer getTotalHealthRecords() { return totalHealthRecords; }
    public void setTotalHealthRecords(Integer totalHealthRecords) { this.totalHealthRecords = totalHealthRecords; }
    public Integer getHealthyCows() { return healthyCows; }
    public void setHealthyCows(Integer healthyCows) { this.healthyCows = healthyCows; }
    public Integer getSickCows() { return sickCows; }
    public void setSickCows(Integer sickCows) { this.sickCows = sickCows; }
    public Integer getUnderTreatment() { return underTreatment; }
    public void setUnderTreatment(Integer underTreatment) { this.underTreatment = underTreatment; }
    public BigDecimal getTotalHealthCost() { return totalHealthCost; }
    public void setTotalHealthCost(BigDecimal totalHealthCost) { this.totalHealthCost = totalHealthCost; }
    public Map<String, Integer> getHealthIssuesByType() { return healthIssuesByType; }
    public void setHealthIssuesByType(Map<String, Integer> healthIssuesByType) { this.healthIssuesByType = healthIssuesByType; }
    public Map<String, BigDecimal> getCostByTreatment() { return costByTreatment; }
    public void setCostByTreatment(Map<String, BigDecimal> costByTreatment) { this.costByTreatment = costByTreatment; }
    public List<HealthSummary> getMonthlyHealthSummary() { return monthlyHealthSummary; }
    public void setMonthlyHealthSummary(List<HealthSummary> monthlyHealthSummary) { this.monthlyHealthSummary = monthlyHealthSummary; }
    public Integer getTotalBreedings() { return totalBreedings; }
    public void setTotalBreedings(Integer totalBreedings) { this.totalBreedings = totalBreedings; }
    public Integer getSuccessfulBreedings() { return successfulBreedings; }
    public void setSuccessfulBreedings(Integer successfulBreedings) { this.successfulBreedings = successfulBreedings; }
    public Integer getFailedBreedings() { return failedBreedings; }
    public void setFailedBreedings(Integer failedBreedings) { this.failedBreedings = failedBreedings; }
    public Integer getPregnantCows() { return pregnantCows; }
    public void setPregnantCows(Integer pregnantCows) { this.pregnantCows = pregnantCows; }
    public Integer getCalvedThisPeriod() { return calvedThisPeriod; }
    public void setCalvedThisPeriod(Integer calvedThisPeriod) { this.calvedThisPeriod = calvedThisPeriod; }
    public BigDecimal getSuccessRate() { return successRate; }
    public void setSuccessRate(BigDecimal successRate) { this.successRate = successRate; }
    public Map<String, Integer> getBreedingByMethod() { return breedingByMethod; }
    public void setBreedingByMethod(Map<String, Integer> breedingByMethod) { this.breedingByMethod = breedingByMethod; }
    public List<BreedingSummary> getMonthlyBreedingSummary() { return monthlyBreedingSummary; }
    public void setMonthlyBreedingSummary(List<BreedingSummary> monthlyBreedingSummary) { this.monthlyBreedingSummary = monthlyBreedingSummary; }

    // Utility methods for calculations
    public BigDecimal calculateProfitMargin() {
        if (totalIncome != null && totalIncome.compareTo(BigDecimal.ZERO) > 0) {
            return netProfit.divide(totalIncome, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal calculateAvgMilkPerCow() {
        if (totalMilkingCows != null && totalMilkingCows > 0 && totalMilkProduction != null) {
            return totalMilkProduction.divide(BigDecimal.valueOf(totalMilkingCows), 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal calculateAvgPricePerLiter() {
        if (totalMilkProduction != null && totalMilkProduction.compareTo(BigDecimal.ZERO) > 0 && totalRevenue != null) {
            return totalRevenue.divide(totalMilkProduction, 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal calculateHealthRate() {
        if (totalHealthRecords != null && totalHealthRecords > 0 && resolvedCases() != null) {
            return BigDecimal.valueOf(resolvedCases() * 100.0 / totalHealthRecords)
                    .setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    private Integer resolvedCases() {
        if (healthyCows != null && totalHealthRecords != null) {
            return totalHealthRecords - (sickCows != null ? sickCows : 0) - (underTreatment != null ? underTreatment : 0);
        }
        return 0;
    }

    // Builder pattern for easier object creation
    public static class Builder {
        private String reportType;
        private LocalDate startDate;
        private LocalDate endDate;
        private String period;
        private Integer year;
        private Integer month;
        
        // Milk Production
        private BigDecimal totalMilkProduction;
        private BigDecimal totalRevenue;
        private Integer totalMilkingCows;
        private Map<String, BigDecimal> productionBySession;
        private Map<String, BigDecimal> productionByBreed;
        private List<CowProductionSummary> topProducingCows;
        private List<DailyProduction> dailyProductionTrend;
        
        // Financial
        private BigDecimal totalIncome;
        private BigDecimal totalExpenses;
        private Map<String, BigDecimal> incomeByCategory;
        private Map<String, BigDecimal> expensesByCategory;
        private List<MonthlyFinancial> monthlyFinancials;
        
        // Health
        private Integer totalHealthRecords;
        private Integer healthyCows;
        private Integer sickCows;
        private Integer underTreatment;
        private BigDecimal totalHealthCost;
        private Map<String, Integer> healthIssuesByType;
        private Map<String, BigDecimal> costByTreatment;
        private List<HealthSummary> monthlyHealthSummary;
        
        // Breeding
        private Integer totalBreedings;
        private Integer successfulBreedings;
        private Integer pregnantCows;
        private Integer calvedThisPeriod;
        private Map<String, Integer> breedingByMethod;
        private List<BreedingSummary> monthlyBreedingSummary;

        public Builder reportType(String reportType) {
            this.reportType = reportType;
            return this;
        }

        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder period(String period) {
            this.period = period;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Builder month(Integer month) {
            this.month = month;
            return this;
        }

        // Milk production setters
        public Builder totalMilkProduction(BigDecimal totalMilkProduction) {
            this.totalMilkProduction = totalMilkProduction;
            return this;
        }

        public Builder totalRevenue(BigDecimal totalRevenue) {
            this.totalRevenue = totalRevenue;
            return this;
        }

        public Builder totalMilkingCows(Integer totalMilkingCows) {
            this.totalMilkingCows = totalMilkingCows;
            return this;
        }

        public Builder productionBySession(Map<String, BigDecimal> productionBySession) {
            this.productionBySession = productionBySession;
            return this;
        }

        public Builder productionByBreed(Map<String, BigDecimal> productionByBreed) {
            this.productionByBreed = productionByBreed;
            return this;
        }

        public Builder topProducingCows(List<CowProductionSummary> topProducingCows) {
            this.topProducingCows = topProducingCows;
            return this;
        }

        public Builder dailyProductionTrend(List<DailyProduction> dailyProductionTrend) {
            this.dailyProductionTrend = dailyProductionTrend;
            return this;
        }

        // Financial setters
        public Builder totalIncome(BigDecimal totalIncome) {
            this.totalIncome = totalIncome;
            return this;
        }

        public Builder totalExpenses(BigDecimal totalExpenses) {
            this.totalExpenses = totalExpenses;
            return this;
        }

        public Builder incomeByCategory(Map<String, BigDecimal> incomeByCategory) {
            this.incomeByCategory = incomeByCategory;
            return this;
        }

        public Builder expensesByCategory(Map<String, BigDecimal> expensesByCategory) {
            this.expensesByCategory = expensesByCategory;
            return this;
        }

        public Builder monthlyFinancials(List<MonthlyFinancial> monthlyFinancials) {
            this.monthlyFinancials = monthlyFinancials;
            return this;
        }

        // Health setters
        public Builder totalHealthRecords(Integer totalHealthRecords) {
            this.totalHealthRecords = totalHealthRecords;
            return this;
        }

        public Builder healthyCows(Integer healthyCows) {
            this.healthyCows = healthyCows;
            return this;
        }

        public Builder sickCows(Integer sickCows) {
            this.sickCows = sickCows;
            return this;
        }

        public Builder underTreatment(Integer underTreatment) {
            this.underTreatment = underTreatment;
            return this;
        }

        public Builder totalHealthCost(BigDecimal totalHealthCost) {
            this.totalHealthCost = totalHealthCost;
            return this;
        }

        public Builder healthIssuesByType(Map<String, Integer> healthIssuesByType) {
            this.healthIssuesByType = healthIssuesByType;
            return this;
        }

        public Builder costByTreatment(Map<String, BigDecimal> costByTreatment) {
            this.costByTreatment = costByTreatment;
            return this;
        }

        public Builder monthlyHealthSummary(List<HealthSummary> monthlyHealthSummary) {
            this.monthlyHealthSummary = monthlyHealthSummary;
            return this;
        }

        // Breeding setters
        public Builder totalBreedings(Integer totalBreedings) {
            this.totalBreedings = totalBreedings;
            return this;
        }

        public Builder successfulBreedings(Integer successfulBreedings) {
            this.successfulBreedings = successfulBreedings;
            return this;
        }

        public Builder pregnantCows(Integer pregnantCows) {
            this.pregnantCows = pregnantCows;
            return this;
        }

        public Builder calvedThisPeriod(Integer calvedThisPeriod) {
            this.calvedThisPeriod = calvedThisPeriod;
            return this;
        }

        public Builder breedingByMethod(Map<String, Integer> breedingByMethod) {
            this.breedingByMethod = breedingByMethod;
            return this;
        }

        public Builder monthlyBreedingSummary(List<BreedingSummary> monthlyBreedingSummary) {
            this.monthlyBreedingSummary = monthlyBreedingSummary;
            return this;
        }

        public ReportDTO build() {
            ReportDTO report = new ReportDTO();
            report.setReportType(this.reportType);
            report.setStartDate(this.startDate);
            report.setEndDate(this.endDate);
            report.setPeriod(this.period);
            report.setYear(this.year);
            report.setMonth(this.month);
            
            // Set milk production fields
            report.setTotalMilkProduction(this.totalMilkProduction);
            report.setTotalRevenue(this.totalRevenue);
            report.setTotalMilkingCows(this.totalMilkingCows);
            report.setProductionBySession(this.productionBySession);
            report.setProductionByBreed(this.productionByBreed);
            report.setTopProducingCows(this.topProducingCows);
            report.setDailyProductionTrend(this.dailyProductionTrend);
            
            // Set financial fields
            report.setTotalIncome(this.totalIncome);
            report.setTotalExpenses(this.totalExpenses);
            if (this.totalIncome != null && this.totalExpenses != null) {
                report.setNetProfit(this.totalIncome.subtract(this.totalExpenses));
                report.setProfitMargin(report.calculateProfitMargin());
            }
            report.setIncomeByCategory(this.incomeByCategory);
            report.setExpensesByCategory(this.expensesByCategory);
            report.setMonthlyFinancials(this.monthlyFinancials);
            
            // Set health fields
            report.setTotalHealthRecords(this.totalHealthRecords);
            report.setHealthyCows(this.healthyCows);
            report.setSickCows(this.sickCows);
            report.setUnderTreatment(this.underTreatment);
            report.setTotalHealthCost(this.totalHealthCost);
            report.setHealthIssuesByType(this.healthIssuesByType);
            report.setCostByTreatment(this.costByTreatment);
            report.setMonthlyHealthSummary(this.monthlyHealthSummary);
            
            // Set breeding fields
            report.setTotalBreedings(this.totalBreedings);
            report.setSuccessfulBreedings(this.successfulBreedings);
            if (this.totalBreedings != null && this.successfulBreedings != null) {
                report.setFailedBreedings(this.totalBreedings - this.successfulBreedings);
                if (this.totalBreedings > 0) {
                    report.setSuccessRate(BigDecimal.valueOf(this.successfulBreedings * 100.0 / this.totalBreedings)
                            .setScale(1, RoundingMode.HALF_UP));
                }
            }
            report.setPregnantCows(this.pregnantCows);
            report.setCalvedThisPeriod(this.calvedThisPeriod);
            report.setBreedingByMethod(this.breedingByMethod);
            report.setMonthlyBreedingSummary(this.monthlyBreedingSummary);
            
            // Calculate derived fields
            if (report.getTotalMilkProduction() != null && report.getTotalMilkingCows() != null) {
                report.setAvgMilkPerCow(report.calculateAvgMilkPerCow());
            }
            if (report.getTotalMilkProduction() != null && report.getTotalRevenue() != null) {
                report.setAvgPricePerLiter(report.calculateAvgPricePerLiter());
            }
            
            return report;
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}