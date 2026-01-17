package com.church.accounting.model;

import jakarta.persistence.*;

@Entity
public class LedgerAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(unique = true)
    private String code;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type; // e.g., INCOME or EXPENSE

    public LedgerAccount() {
    }

    public LedgerAccount(String name, TransactionType type) {
        this.name = name;
        this.type = type;
        this.code = generateCode(name);
    }

    private String generateCode(String name) {
        return name.toUpperCase().substring(0, Math.min(3, name.length())) + "-" + System.currentTimeMillis() % 1000;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }
}
