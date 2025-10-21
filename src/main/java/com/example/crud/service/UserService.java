package com.example.crud.service;

import com.example.crud.entity.User;
import com.example.crud.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * User Service Class
 * 
 * @author MiniMax Agent
 */
@Service
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    /**
     * Get all users
     */
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    /**
     * Get user by ID
     */
    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("کاربر با شناسه " + id + " یافت نشد"));
    }
    
    /**
     * Get user by email
     */
    @Transactional(readOnly = true)
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    /**
     * Create new user
     */
    public User createUser(User user) {
        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("کاربری با این ایمیل قبلاً ثبت شده است");
        }
        
        return userRepository.save(user);
    }
    
    /**
     * Update existing user
     */
    public User updateUser(Long id, User userDetails) {
        User existingUser = getUserById(id);
        
        // Check if email is being changed and if it already exists
        if (!existingUser.getEmail().equals(userDetails.getEmail()) && 
            userRepository.existsByEmailAndIdNot(userDetails.getEmail(), id)) {
            throw new IllegalArgumentException("کاربری با این ایمیل قبلاً ثبت شده است");
        }
        
        // Update fields
        existingUser.setFirstName(userDetails.getFirstName());
        existingUser.setLastName(userDetails.getLastName());
        existingUser.setEmail(userDetails.getEmail());
        existingUser.setPhone(userDetails.getPhone());
        existingUser.setAge(userDetails.getAge());
        existingUser.setCity(userDetails.getCity());
        existingUser.setActive(userDetails.getActive());
        
        return userRepository.save(existingUser);
    }
    
    /**
     * Delete user by ID
     */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("کاربر با شناسه " + id + " یافت نشد");
        }
        userRepository.deleteById(id);
    }
    
    /**
     * Activate/Deactivate user
     */
    public User toggleUserStatus(Long id) {
        User user = getUserById(id);
        user.setActive(!user.getActive());
        return userRepository.save(user);
    }
    
    /**
     * Search users by name
     */
    @Transactional(readOnly = true)
    public List<User> searchUsersByName(String name) {
        return userRepository.findByFirstNameOrLastNameContainingIgnoreCase(name);
    }
    
    /**
     * Get users by city
     */
    @Transactional(readOnly = true)
    public List<User> getUsersByCity(String city) {
        return userRepository.findByCityIgnoreCase(city);
    }
    
    /**
     * Get users by age range
     */
    @Transactional(readOnly = true)
    public List<User> getUsersByAgeRange(Integer minAge, Integer maxAge) {
        return userRepository.findByAgeBetween(minAge, maxAge);
    }
    
    /**
     * Get active users
     */
    @Transactional(readOnly = true)
    public List<User> getActiveUsers() {
        return userRepository.findByActiveTrue();
    }
    
    /**
     * Get inactive users
     */
    @Transactional(readOnly = true)
    public List<User> getInactiveUsers() {
        return userRepository.findByActiveFalse();
    }
    
    /**
     * Search users with filters
     */
    @Transactional(readOnly = true)
    public List<User> searchUsersWithFilters(String search, Boolean active) {
        return userRepository.findUsersWithFilters(search, active);
    }
    
    /**
     * Get user count
     */
    @Transactional(readOnly = true)
    public long getUserCount() {
        return userRepository.count();
    }
    
    /**
     * Get user count by city
     */
    @Transactional(readOnly = true)
    public long getUserCountByCity(String city) {
        return userRepository.countByCity(city);
    }
    
    /**
     * Check if user exists
     */
    @Transactional(readOnly = true)
    public boolean userExists(Long id) {
        return userRepository.existsById(id);
    }
}