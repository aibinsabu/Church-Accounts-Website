package com.church.accounting.service;

import com.church.accounting.model.BankAccount;
import com.church.accounting.model.FixedDeposit;
import com.church.accounting.repository.BankAccountRepository;
import com.church.accounting.repository.FixedDepositRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import java.util.Objects;

@Service
public class BankingService {

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private FixedDepositRepository fixedDepositRepository;

    public List<BankAccount> getAllBankAccounts() {
        return bankAccountRepository.findAll();
    }

    public BankAccount saveBankAccount(BankAccount account) {
        return bankAccountRepository.save(Objects.requireNonNull(account));
    }

    public BankAccount getBankAccountById(Long id) {
        return bankAccountRepository.findById(Objects.requireNonNull(id)).orElse(null);
    }

    public List<FixedDeposit> getAllFixedDeposits() {
        return fixedDepositRepository.findAll();
    }

    public FixedDeposit saveFixedDeposit(FixedDeposit fd) {
        return fixedDepositRepository.save(Objects.requireNonNull(fd));
    }
}
