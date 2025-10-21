package com.example.crud.repository;

import com.example.crud.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * User Repository Interface
 * 
 * @author MiniMax Agent
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find users by first name or last name (case insensitive)
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> findByFirstNameOrLastNameContainingIgnoreCase(@Param("name") String name);
    
    /**
     * Find users by city
     */
    List<User> findByCityIgnoreCase(String city);
    
    /**
     * Find users by age range
     */
    List<User> findByAgeBetween(Integer minAge, Integer maxAge);
    
    /**
     * Find active users
     */
    List<User> findByActiveTrue();
    
    /**
     * Find inactive users
     */
    List<User> findByActiveFalse();
    
    /**
     * Check if email exists (excluding specific user)
     */
    boolean existsByEmailAndIdNot(String email, Long id);
    
    /**
     * Count users by city
     */
    @Query("SELECT COUNT(u) FROM User u WHERE LOWER(u.city) = LOWER(:city)")
    long countByCity(@Param("city") String city);
    
    /**
     * Find users with custom search
     */
    @Query("SELECT u FROM User u WHERE " +
           "(:search IS NULL OR :search = '' OR " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.city) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:active IS NULL OR u.active = :active)")
    List<User> findUsersWithFilters(@Param("search") String search, @Param("active") Boolean active);
}