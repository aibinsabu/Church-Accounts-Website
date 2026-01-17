package com.church.accounting.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Fund {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    private FundType type;

    private BigDecimal balance = BigDecimal.ZERO;

    public enum FundType {
        THRIFT, MONTHLY_SUBSCRIPTION, BUILDING_FUND, OTHER
    }

    public Fund() {
    }

    public Fund(String name, FundType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundType getType() {
        return type;
    }

    public void setType(FundType type) {
        this.type = type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
