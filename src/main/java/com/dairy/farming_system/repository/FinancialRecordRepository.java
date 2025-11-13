package com.dairy.farming_system.repository;

import com.dairy.farming_system.entity.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
    
    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.transactionType = 'INCOME'")
    Double sumIncome();
    
    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.transactionType = 'EXPENSE'")
    Double sumExpenses();
}