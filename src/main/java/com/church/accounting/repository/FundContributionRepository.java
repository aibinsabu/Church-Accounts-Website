package com.church.accounting.repository;

import com.church.accounting.model.FundContribution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FundContributionRepository extends JpaRepository<FundContribution, Long> {
    List<FundContribution> findByMemberId(Long memberId);

    List<FundContribution> findByFundId(Long fundId);
}
