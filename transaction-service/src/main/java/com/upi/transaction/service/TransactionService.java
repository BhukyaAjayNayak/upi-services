package com.upi.transaction.service;

import com.upi.transaction.entity.Transaction;
import com.upi.transaction.enums.TransactionStatus;
import com.upi.transaction.repository.TransactionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
@Transactional
public class TransactionService {
    
    private static final Logger logger = Logger.getLogger(TransactionService.class);
    
    @Inject
    TransactionRepository transactionRepository;
    
    public Transaction createTransaction(String senderUpiId, String receiverUpiId, 
                                        BigDecimal amount, String description) {
        logger.infof("Creating transaction from %s to %s for amount %s", 
                    senderUpiId, receiverUpiId, amount);
        
        if (senderUpiId.equals(receiverUpiId)) {
            throw new IllegalArgumentException("Cannot transfer to same UPI ID");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        
        String transactionRef = generateTransactionRef();
        
        Transaction transaction = new Transaction(senderUpiId, receiverUpiId, amount, 
                                                 description, TransactionStatus.SUCCESS, transactionRef);
        
        transactionRepository.persist(transaction);
        logger.infof("Transaction created with ref: %s", transactionRef);
        
        return transaction;
    }
    
    public List<Transaction> getTransactionsByUpiId(String upiId) {
        return transactionRepository.findByUpiId(upiId);
    }
    
    public Optional<Transaction> getTransactionByRef(String transactionRef) {
        return transactionRepository.findByTransactionRef(transactionRef);
    }
    
    public List<Transaction> getAllTransactions() {
        return transactionRepository.listAll();
    }
    
    private String generateTransactionRef() {
        return "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}
