package com.upi.account.repository;

import com.upi.account.entity.Account;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.Optional;

@ApplicationScoped
public class AccountRepository implements PanacheRepository<Account> {
    
    public Optional<Account> findByUserId(Long userId) {
        return find("userId", userId).firstResultOptional();
    }
    
    public Optional<Account> findByUpiId(String upiId) {
        return find("upiId", upiId).firstResultOptional();
    }
    
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return find("accountNumber", accountNumber).firstResultOptional();
    }
    
    public boolean existsByUpiId(String upiId) {
        return count("upiId", upiId) > 0;
    }
    
    public boolean existsByAccountNumber(String accountNumber) {
        return count("accountNumber", accountNumber) > 0;
    }
    
    public boolean existsByUserId(Long userId) {
        return count("userId", userId) > 0;
    }
    
    public Optional<BigDecimal> getBalanceByUpiId(String upiId) {
        return find("upiId", upiId)
                .project(BigDecimal.class)
                .singleResultOptional();
    }
}
