package com.upi.account.service;

import com.upi.account.entity.Account;
import com.upi.account.repository.AccountRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.Random;

@ApplicationScoped
@Transactional
public class AccountService {
    
    private static final Logger logger = Logger.getLogger(AccountService.class);
    
    @Inject
    AccountRepository accountRepository;
    
    private final Random random = new Random();
    
    public Account createAccount(Long userId, BigDecimal initialBalance) {
        logger.infof("Creating account for user ID: %d", userId);
        
        if (accountRepository.existsByUserId(userId)) {
            throw new IllegalArgumentException("User already has an account");
        }
        
        if (initialBalance != null && initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        
        String upiId = generateUniqueUpiId(userId);
        String accountNumber = generateUniqueAccountNumber();
        
        Account account = new Account(userId, upiId, accountNumber, 
                                    initialBalance != null ? initialBalance : BigDecimal.ZERO);
        
        accountRepository.persist(account);
        logger.infof("Successfully created account with ID: %d for user ID: %d", account.id, userId);
        
        return account;
    }
    
    public Optional<Account> getAccountByUserId(Long userId) {
        return accountRepository.findByUserId(userId);
    }
    
    public Optional<Account> getAccountByUpiId(String upiId) {
        return accountRepository.findByUpiId(upiId);
    }
    
    public Optional<BigDecimal> getBalanceByUpiId(String upiId) {
        return accountRepository.findByUpiId(upiId).map(account -> account.balance);
    }
    
    public Optional<BigDecimal> getBalanceByAccountId(Long accountId) {
        return accountRepository.findByIdOptional(accountId).map(account -> account.balance);
    }
    
    public boolean updateBalanceByUpiId(String upiId, BigDecimal amount) {
        Optional<Account> accountOpt = accountRepository.findByUpiId(upiId);
        if (accountOpt.isEmpty()) {
            throw new IllegalArgumentException("Account not found for UPI ID: " + upiId);
        }
        
        Account account = accountOpt.get();
        BigDecimal newBalance = account.balance.add(amount);
        
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Insufficient balance. Current balance: " + 
                                             account.balance + ", Requested amount: " + amount);
        }
        
        account.balance = newBalance;
        return true;
    }
    
    public boolean validateUpiId(String upiId) {
        if (upiId == null || upiId.trim().isEmpty()) {
            return false;
        }
        
        if (!upiId.matches("^[0-9]{10}[0-9]*@upi$")) {
            return false;
        }
        
        return accountRepository.existsByUpiId(upiId);
    }
    
    private String generateUniqueUpiId(Long userId) {
        String baseUpiId = String.format("%010d", userId);
        String upiId = baseUpiId + "@upi";
        int attempts = 0;
        
        while (accountRepository.existsByUpiId(upiId)) {
            if (attempts > 10) {
                throw new RuntimeException("Unable to generate unique UPI ID");
            }
            upiId = baseUpiId + (attempts + 1) + "@upi";
            attempts++;
        }
        
        logger.infof("Generated UPI ID: %s for user ID: %d", upiId, userId);
        return upiId;
    }
    
    private String generateUniqueAccountNumber() {
        String accountNumber;
        int attempts = 0;
        
        do {
            if (attempts > 10) {
                throw new RuntimeException("Unable to generate unique account number");
            }
            
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                sb.append(random.nextInt(10));
            }
            accountNumber = sb.toString();
            attempts++;
            
        } while (accountRepository.existsByAccountNumber(accountNumber));
        
        return accountNumber;
    }
}
