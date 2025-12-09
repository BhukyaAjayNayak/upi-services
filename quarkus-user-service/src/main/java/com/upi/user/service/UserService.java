package com.upi.user.service;

import com.upi.user.dto.UserRegistrationRequest;
import com.upi.user.dto.UserUpdateRequest;
import com.upi.user.entity.User;
import com.upi.user.exception.UserAlreadyExistsException;
import com.upi.user.exception.UserNotFoundException;
import com.upi.user.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class UserService {
    
    private static final Logger logger = Logger.getLogger(UserService.class);
    
    @Inject
    UserRepository userRepository;
    
    /**
     * Register a new user
     */
    public User registerUser(UserRegistrationRequest request) {
        logger.infof("Registering new user with username: %s", request.getUsername());
        
        // Check if user already exists
        if (userRepository.existsByUsernameOrEmailOrPhone(
                request.getUsername(), request.getEmail(), request.getPhone())) {
            
            String conflictField = getConflictField(request);
            throw new UserAlreadyExistsException("User already exists with " + conflictField);
        }
        
        // Create new user
        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getPhone(),
                request.getFullName()
        );
        
        userRepository.persist(user);
        logger.infof("Successfully registered user with ID: %d", user.id);
        
        return user;
    }
    
    /**
     * Login user (basic validation without password)
     */
    public User loginUser(String identifier) {
        logger.infof("User login attempt with identifier: %s", identifier);
        
        Optional<User> userOpt = userRepository.findByUsernameOrEmail(identifier);
        if (userOpt.isEmpty()) {
            throw new UserNotFoundException("User not found with identifier: " + identifier);
        }
        
        User user = userOpt.get();
        logger.infof("User login successful for user ID: %d", user.id);
        
        return user;
    }
    
    /**
     * Get user by ID
     */
    public User getUserById(Long id) {
        logger.debugf("Fetching user with ID: %d", id);
        
        return userRepository.findByIdOptional(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
    }
    
    /**
     * Get user by username
     */
    public User getUserByUsername(String username) {
        logger.debugf("Fetching user with username: %s", username);
        
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found with username: " + username));
    }
    
    /**
     * Get user by email
     */
    public User getUserByEmail(String email) {
        logger.debugf("Fetching user with email: %s", email);
        
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }
    
    /**
     * Update user profile
     */
    public User updateUser(Long id, UserUpdateRequest request) {
        logger.infof("Updating user with ID: %d", id);
        
        User user = getUserById(id);
        
        // Update fields if provided
        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            // Check if email is already taken by another user
            Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
            if (existingUser.isPresent() && !existingUser.get().id.equals(id)) {
                throw new UserAlreadyExistsException("Email already exists: " + request.getEmail());
            }
            user.email = request.getEmail();
        }
        
        if (request.getPhone() != null && !request.getPhone().trim().isEmpty()) {
            // Check if phone is already taken by another user
            Optional<User> existingUser = userRepository.findByPhone(request.getPhone());
            if (existingUser.isPresent() && !existingUser.get().id.equals(id)) {
                throw new UserAlreadyExistsException("Phone number already exists: " + request.getPhone());
            }
            user.phone = request.getPhone();
        }
        
        if (request.getFullName() != null && !request.getFullName().trim().isEmpty()) {
            user.fullName = request.getFullName();
        }
        
        logger.infof("Successfully updated user with ID: %d", user.id);
        
        return user;
    }
    
    /**
     * Validate if user exists by ID
     */
    public boolean validateUserExists(Long id) {
        logger.debugf("Validating user existence with ID: %d", id);
        return userRepository.findByIdOptional(id).isPresent();
    }
    
    /**
     * Get all users (for admin purposes)
     */
    public List<User> getAllUsers() {
        logger.debug("Fetching all users");
        return userRepository.listAll();
    }
    
    /**
     * Delete user by ID
     */
    public void deleteUser(Long id) {
        logger.infof("Deleting user with ID: %d", id);
        
        User user = getUserById(id);
        userRepository.delete(user);
        
        logger.infof("Successfully deleted user with ID: %d", id);
    }
    
    /**
     * Helper method to identify which field conflicts during registration
     */
    private String getConflictField(UserRegistrationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return "username: " + request.getUsername();
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            return "email: " + request.getEmail();
        }
        if (userRepository.existsByPhone(request.getPhone())) {
            return "phone: " + request.getPhone();
        }
        return "provided details";
    }
}