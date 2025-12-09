package com.upi.transaction.dto;

import com.upi.transaction.entity.Transaction;
import com.upi.transaction.enums.TransactionStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponse {
    
    private Long id;
    private String senderUpiId;
    private String receiverUpiId;
    private BigDecimal amount;
    private String description;
    private TransactionStatus status;
    private String transactionRef;
    private LocalDateTime createdAt;
    
    public TransactionResponse() {}
    
    public TransactionResponse(Transaction transaction) {
        this.id = transaction.id;
        this.senderUpiId = transaction.senderUpiId;
        this.receiverUpiId = transaction.receiverUpiId;
        this.amount = transaction.amount;
        this.description = transaction.description;
        this.status = transaction.status;
        this.transactionRef = transaction.transactionRef;
        this.createdAt = transaction.createdAt;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getSenderUpiId() { return senderUpiId; }
    public void setSenderUpiId(String senderUpiId) { this.senderUpiId = senderUpiId; }
    
    public String getReceiverUpiId() { return receiverUpiId; }
    public void setReceiverUpiId(String receiverUpiId) { this.receiverUpiId = receiverUpiId; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public TransactionStatus getStatus() { return status; }
    public void setStatus(TransactionStatus status) { this.status = status; }
    
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
