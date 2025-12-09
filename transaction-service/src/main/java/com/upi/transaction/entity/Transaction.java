package com.upi.transaction.entity;

import com.upi.transaction.enums.TransactionStatus;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction extends PanacheEntity {
    
    @Column(name = "sender_upi_id", nullable = false, length = 100)
    public String senderUpiId;
    
    @Column(name = "receiver_upi_id", nullable = false, length = 100)
    public String receiverUpiId;
    
    @Column(precision = 15, scale = 2, nullable = false)
    public BigDecimal amount;
    
    @Column(length = 255)
    public String description;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    public TransactionStatus status;
    
    @Column(name = "transaction_ref", unique = true, nullable = false, length = 50)
    public String transactionRef;
    
    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;
    
    public Transaction() {
        this.createdAt = LocalDateTime.now();
    }
    
    public Transaction(String senderUpiId, String receiverUpiId, BigDecimal amount, 
                      String description, TransactionStatus status, String transactionRef) {
        this();
        this.senderUpiId = senderUpiId;
        this.receiverUpiId = receiverUpiId;
        this.amount = amount;
        this.description = description;
        this.status = status;
        this.transactionRef = transactionRef;
    }
}
