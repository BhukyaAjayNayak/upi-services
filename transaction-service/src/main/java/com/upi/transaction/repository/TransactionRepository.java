package com.upi.transaction.repository;

import com.upi.transaction.entity.Transaction;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TransactionRepository implements PanacheRepository<Transaction> {
    
    public List<Transaction> findBySenderUpiId(String senderUpiId) {
        return list("senderUpiId", senderUpiId);
    }
    
    public List<Transaction> findByReceiverUpiId(String receiverUpiId) {
        return list("receiverUpiId", receiverUpiId);
    }
    
    public Optional<Transaction> findByTransactionRef(String transactionRef) {
        return find("transactionRef", transactionRef).firstResultOptional();
    }
    
    public List<Transaction> findByUpiId(String upiId) {
        return list("senderUpiId = ?1 or receiverUpiId = ?1", upiId);
    }
}
