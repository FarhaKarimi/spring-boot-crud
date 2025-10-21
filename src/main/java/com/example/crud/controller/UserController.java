package com.example.crud.controller;

import com.example.crud.entity.User;
import com.example.crud.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * User REST Controller
 * 
 * @author MiniMax Agent
 */
@RestController
@RequestMapping("/users")
@Tag(name = "User Management", description = "APIs for managing users")
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserService userService;
    
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    /**
     * Get all users
     */
    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieve a list of all users")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved users",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class)))
    })
    public ResponseEntity<Map<String, Object>> getAllUsers(
            @Parameter(description = "Search term for name, email, or city")
            @RequestParam(required = false) String search,
            @Parameter(description = "Filter by active status")
            @RequestParam(required = false) Boolean active) {
        
        List<User> users;
        
        if (search != null || active != null) {
            users = userService.searchUsersWithFilters(search, active);
        } else {
            users = userService.getAllUsers();
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "فهرست کاربران با موفقیت دریافت شد");
        response.put("data", users);
        response.put("count", users.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get user by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a specific user by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User found",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<Map<String, Object>> getUserById(
            @Parameter(description = "User ID", required = true)
            @PathVariable Long id) {
        
        User user = userService.getUserById(id);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربر با موفقیت یافت شد");
        response.put("data", user);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Create new user
     */
    @PostMapping
    @Operation(summary = "Create new user", description = "Create a new user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "User created successfully",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Map<String, Object>> createUser(
            @Parameter(description = "User data", required = true)
            @Valid @RequestBody User user) {
        
        User savedUser = userService.createUser(user);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربر با موفقیت ایجاد شد");
        response.put("data", savedUser);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Update existing user
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update an existing user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User updated successfully",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))),
        @ApiResponse(responseCode = "404", description = "User not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Map<String, Object>> updateUser(
            @Parameter(description = "User ID", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated user data", required = true)
            @Valid @RequestBody User userDetails) {
        
        User updatedUser = userService.updateUser(id, userDetails);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربر با موفقیت به‌روزرسانی شد");
        response.put("data", updatedUser);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Delete user
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User deleted successfully"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<Map<String, Object>> deleteUser(
            @Parameter(description = "User ID", required = true)
            @PathVariable Long id) {
        
        userService.deleteUser(id);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربر با موفقیت حذف شد");
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Toggle user status (activate/deactivate)
     */
    @PatchMapping("/{id}/toggle-status")
    @Operation(summary = "Toggle user status", description = "Activate or deactivate a user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User status updated successfully"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<Map<String, Object>> toggleUserStatus(
            @Parameter(description = "User ID", required = true)
            @PathVariable Long id) {
        
        User updatedUser = userService.toggleUserStatus(id);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "وضعیت کاربر با موفقیت تغییر کرد");
        response.put("data", updatedUser);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Search users by name
     */
    @GetMapping("/search")
    @Operation(summary = "Search users by name", description = "Search users by first name or last name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Search completed successfully")
    })
    public ResponseEntity<Map<String, Object>> searchUsers(
            @Parameter(description = "Search term for name", required = true)
            @RequestParam String name) {
        
        List<User> users = userService.searchUsersByName(name);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "جستجو با موفقیت انجام شد");
        response.put("data", users);
        response.put("count", users.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get users by city
     */
    @GetMapping("/city/{city}")
    @Operation(summary = "Get users by city", description = "Retrieve users from a specific city")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Users retrieved successfully")
    })
    public ResponseEntity<Map<String, Object>> getUsersByCity(
            @Parameter(description = "City name", required = true)
            @PathVariable String city) {
        
        List<User> users = userService.getUsersByCity(city);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربران شهر " + city + " با موفقیت دریافت شد");
        response.put("data", users);
        response.put("count", users.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get users by age range
     */
    @GetMapping("/age-range")
    @Operation(summary = "Get users by age range", description = "Retrieve users within a specific age range")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Users retrieved successfully")
    })
    public ResponseEntity<Map<String, Object>> getUsersByAgeRange(
            @Parameter(description = "Minimum age", required = true)
            @RequestParam Integer minAge,
            @Parameter(description = "Maximum age", required = true)
            @RequestParam Integer maxAge) {
        
        List<User> users = userService.getUsersByAgeRange(minAge, maxAge);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربران با سن " + minAge + " تا " + maxAge + " با موفقیت دریافت شد");
        response.put("data", users);
        response.put("count", users.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get active users
     */
    @GetMapping("/active")
    @Operation(summary = "Get active users", description = "Retrieve all active users")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Active users retrieved successfully")
    })
    public ResponseEntity<Map<String, Object>> getActiveUsers() {
        List<User> users = userService.getActiveUsers();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "کاربران فعال با موفقیت دریافت شد");
        response.put("data", users);
        response.put("count", users.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get statistics
     */
    @GetMapping("/statistics")
    @Operation(summary = "Get user statistics", description = "Retrieve user statistics")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
    })
    public ResponseEntity<Map<String, Object>> getUserStatistics() {
        long totalUsers = userService.getUserCount();
        long activeUsers = userService.getActiveUsers().size();
        long inactiveUsers = userService.getInactiveUsers().size();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", totalUsers);
        stats.put("activeUsers", activeUsers);
        stats.put("inactiveUsers", inactiveUsers);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "آمار کاربران با موفقیت دریافت شد");
        response.put("data", stats);
        
        return ResponseEntity.ok(response);
    }
}