package com.church.accounting.repository;

import com.church.accounting.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.ledgerAccount.type = 'INCOME'")
    BigDecimal getTotalIncome();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.ledgerAccount.type = 'EXPENSE'")
    BigDecimal getTotalExpense();

    // Chart Data Queries
    @Query("SELECT YEAR(t.date), MONTH(t.date), SUM(t.amount) FROM Transaction t WHERE t.ledgerAccount.type = :type GROUP BY YEAR(t.date), MONTH(t.date) ORDER BY YEAR(t.date), MONTH(t.date)")
    List<Object[]> findMonthlyStats(com.church.accounting.model.TransactionType type);

    @Query("SELECT t.ledgerAccount.name, SUM(t.amount) FROM Transaction t WHERE t.ledgerAccount.type = 'EXPENSE' GROUP BY t.ledgerAccount.name")
    List<Object[]> findExpenseByLedger();
}
