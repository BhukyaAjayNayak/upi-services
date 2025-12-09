package com.upi.account.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
public class Account extends PanacheEntity {
    
    @Column(name = "user_id", nullable = false)
    public Long userId;
    
    @Column(name = "upi_id", unique = true, nullable = false, length = 100)
    public String upiId;
    
    @Column(name = "account_number", unique = true, nullable = false, length = 20)
    public String accountNumber;
    
    @Column(precision = 15, scale = 2)
    public BigDecimal balance = BigDecimal.ZERO;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    public LocalDateTime updatedAt;
    
    public Account() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Account(Long userId, String upiId, String accountNumber, BigDecimal balance) {
        this();
        this.userId = userId;
        this.upiId = upiId;
        this.accountNumber = accountNumber;
        this.balance = balance != null ? balance : BigDecimal.ZERO;
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
