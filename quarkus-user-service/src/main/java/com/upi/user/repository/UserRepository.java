package com.upi.user.repository;

import com.upi.user.entity.User;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {
    
    public Optional<User> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }
    
    public Optional<User> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }
    
    public Optional<User> findByPhone(String phone) {
        return find("phone", phone).firstResultOptional();
    }
    
    public Optional<User> findByUsernameOrEmail(String identifier) {
        return find("username = ?1 or email = ?1", identifier).firstResultOptional();
    }
    
    public boolean existsByUsername(String username) {
        return count("username", username) > 0;
    }
    
    public boolean existsByEmail(String email) {
        return count("email", email) > 0;
    }
    
    public boolean existsByPhone(String phone) {
        return count("phone", phone) > 0;
    }
    
    public boolean existsByUsernameOrEmailOrPhone(String username, String email, String phone) {
        return count("username = ?1 or email = ?2 or phone = ?3", username, email, phone) > 0;
    }
}
