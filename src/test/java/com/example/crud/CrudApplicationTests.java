package com.example.crud;

import com.example.crud.entity.User;
import com.example.crud.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

/**
 * Integration Tests for User Management API
 * 
 * @author MiniMax Agent
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
class CrudApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private User testUser;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        testUser = new User(
            "علی",
            "احمدی",
            "ali.ahmadi@example.com",
            "09123456789",
            25,
            "تهران"
        );
    }

    @Test
    void contextLoads() {
        // Test that the application context loads successfully
    }

    @Test
    void testCreateUser() throws Exception {
        String userJson = objectMapper.writeValueAsString(testUser);

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.firstName").value("علی"))
                .andExpect(jsonPath("$.data.email").value("ali.ahmadi@example.com"));
    }

    @Test
    void testGetAllUsers() throws Exception {
        // Save test user
        userRepository.save(testUser);

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].firstName").value("علی"));
    }

    @Test
    void testGetUserById() throws Exception {
        // Save test user
        User savedUser = userRepository.save(testUser);

        mockMvc.perform(get("/users/" + savedUser.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(savedUser.getId()))
                .andExpect(jsonPath("$.data.firstName").value("علی"));
    }

    @Test
    void testUpdateUser() throws Exception {
        // Save test user
        User savedUser = userRepository.save(testUser);
        
        // Update user data
        savedUser.setFirstName("محمد");
        savedUser.setAge(30);
        
        String updatedUserJson = objectMapper.writeValueAsString(savedUser);

        mockMvc.perform(put("/users/" + savedUser.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updatedUserJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.firstName").value("محمد"))
                .andExpect(jsonPath("$.data.age").value(30));
    }

    @Test
    void testDeleteUser() throws Exception {
        // Save test user
        User savedUser = userRepository.save(testUser);

        mockMvc.perform(delete("/users/" + savedUser.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    void testToggleUserStatus() throws Exception {
        // Save test user
        User savedUser = userRepository.save(testUser);
        boolean originalStatus = savedUser.getActive();

        mockMvc.perform(patch("/users/" + savedUser.getId() + "/toggle-status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.active").value(!originalStatus));
    }

    @Test
    void testSearchUsers() throws Exception {
        // Save test user
        userRepository.save(testUser);

        mockMvc.perform(get("/users/search?name=علی"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].firstName").value("علی"));
    }

    @Test
    void testGetUsersByCity() throws Exception {
        // Save test user
        userRepository.save(testUser);

        mockMvc.perform(get("/users/city/تهران"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data", hasSize(1)));
    }

    @Test
    void testGetUsersByAgeRange() throws Exception {
        // Save test user
        userRepository.save(testUser);

        mockMvc.perform(get("/users/age-range?minAge=20&maxAge=30"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data", hasSize(1)));
    }

    @Test
    void testGetStatistics() throws Exception {
        // Save test user
        userRepository.save(testUser);

        mockMvc.perform(get("/users/statistics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalUsers").value(1))
                .andExpect(jsonPath("$.data.activeUsers").value(1));
    }

    @Test
    void testCreateUserWithInvalidData() throws Exception {
        User invalidUser = new User();
        invalidUser.setFirstName(""); // Empty name should fail validation
        invalidUser.setEmail("invalid-email"); // Invalid email format

        String userJson = objectMapper.writeValueAsString(invalidUser);

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("VALIDATION_ERROR"));
    }

    @Test
    void testGetNonExistentUser() throws Exception {
        mockMvc.perform(get("/users/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("NOT_FOUND"));
    }
}