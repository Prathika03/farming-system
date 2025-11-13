package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.FinancialRecord;
import com.dairy.farming_system.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FinancialService {

    @Autowired
    private FinancialRecordRepository financialRecordRepository;

    public Page<FinancialRecord> getAllFinancialRecords(Pageable pageable) {
        return financialRecordRepository.findAll(pageable);
    }

    public List<FinancialRecord> getAllFinancialRecords() {
        return financialRecordRepository.findAll();
    }

    public Optional<FinancialRecord> getFinancialRecordById(Long id) {
        return financialRecordRepository.findById(id);
    }

    public FinancialRecord saveFinancialRecord(FinancialRecord financialRecord) {
        return financialRecordRepository.save(financialRecord);
    }

    public void deleteFinancialRecord(Long id) {
        financialRecordRepository.deleteById(id);
    }

    public Double getTotalIncome() {
        return financialRecordRepository.sumIncome();
    }

    public Double getTotalExpenses() {
        return financialRecordRepository.sumExpenses();
    }

    public Double getNetProfit() {
        Double income = getTotalIncome() != null ? getTotalIncome() : 0.0;
        Double expenses = getTotalExpenses() != null ? getTotalExpenses() : 0.0;
        return income - expenses;
    }
}
