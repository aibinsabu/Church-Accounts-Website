package com.church.accounting.repository;

import com.church.accounting.model.LedgerAccount;
import com.church.accounting.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LedgerRepository extends JpaRepository<LedgerAccount, Long> {
    List<LedgerAccount> findByType(TransactionType type);

    LedgerAccount findByName(String name);

    LedgerAccount findByCode(String code);
}
