package com.church.accounting.service;

import com.church.accounting.model.Fund;
import com.church.accounting.model.FundContribution;
import com.church.accounting.repository.FundContributionRepository;
import com.church.accounting.repository.FundRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import java.util.Objects;

@Service
public class FundService {

    @Autowired
    private FundRepository fundRepository;

    @Autowired
    private FundContributionRepository contributionRepository;

    public List<Fund> getAllFunds() {
        return fundRepository.findAll();
    }

    public Fund saveFund(Fund fund) {
        return fundRepository.save(Objects.requireNonNull(fund));
    }

    public List<FundContribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    public FundContribution saveContribution(FundContribution contribution) {
        Objects.requireNonNull(contribution);
        if (contribution.getFund() != null) {
            Fund fund = contribution.getFund();
            fund.setBalance(fund.getBalance().add(contribution.getAmount()));
            fundRepository.save(fund);
        }
        return contributionRepository.save(contribution);
    }
}
