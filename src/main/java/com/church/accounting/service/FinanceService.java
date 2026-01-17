package com.church.accounting.service;

import com.church.accounting.model.LedgerAccount;
import com.church.accounting.model.Transaction;
import com.church.accounting.model.TransactionType;
import com.church.accounting.repository.LedgerRepository;
import com.church.accounting.repository.TransactionRepository;
import com.church.accounting.repository.BankAccountRepository;
import com.church.accounting.model.BankAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class FinanceService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private LedgerRepository ledgerRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Autowired
    private BankAccountRepository bankAccountRepository;

    public Transaction saveTransaction(Transaction transaction) {
        // Auto-generate receipt number if missing
        if (transaction.getReceiptNumber() == null || transaction.getReceiptNumber().isEmpty()) {
            transaction.setReceiptNumber("REC-" + System.currentTimeMillis());
        }

        // Update Bank Balance if linked
        if (transaction.getBankAccount() != null) {
            BankAccount bank = transaction.getBankAccount();
            if (transaction.getType() == TransactionType.INCOME) {
                bank.setBalance(bank.getBalance().add(transaction.getAmount()));
            } else if (transaction.getType() == TransactionType.EXPENSE) {
                bank.setBalance(bank.getBalance().subtract(transaction.getAmount()));
            }
            bankAccountRepository.save(Objects.requireNonNull(bank));
        }

        return transactionRepository.save(transaction);
    }

    public List<LedgerAccount> getLedgerAccountsByType(TransactionType type) {
        return ledgerRepository.findByType(type);
    }

    public List<LedgerAccount> getAllLedgerAccounts() {
        return ledgerRepository.findAll();
    }

    public BigDecimal getTotalIncome() {
        BigDecimal total = transactionRepository.getTotalIncome();
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getTotalExpense() {
        BigDecimal total = transactionRepository.getTotalExpense();
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal getNetBalance() {
        return getTotalIncome().subtract(getTotalExpense());
    }

    public List<Object[]> getMonthlyIncomeStats() {
        return transactionRepository.findMonthlyStats(TransactionType.INCOME);
    }

    public List<Object[]> getMonthlyExpenseStats() {
        return transactionRepository.findMonthlyStats(TransactionType.EXPENSE);
    }

    public List<Object[]> getExpenseBreakdown() {
        return transactionRepository.findExpenseByLedger();
    }
}
