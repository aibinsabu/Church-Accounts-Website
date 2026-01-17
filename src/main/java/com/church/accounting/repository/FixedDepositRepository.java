package com.church.accounting.repository;

import com.church.accounting.model.FixedDeposit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FixedDepositRepository extends JpaRepository<FixedDeposit, Long> {
    List<FixedDeposit> findByStatus(FixedDeposit.Status status);
}
