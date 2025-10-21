package com.example.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;

/**
 * Spring Boot CRUD Application Main Class
 * 
 * @author MiniMax Agent
 */
@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "User Management API",
        version = "1.0",
        description = "Complete CRUD Operations for User Management",
        contact = @Contact(
            name = "MiniMax Agent",
            email = "support@example.com"
        )
    )
)
public class CrudApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrudApplication.class, args);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🚀 Spring Boot CRUD Application Started!");
        System.out.println("📱 Server: http://localhost:8080/api");
        System.out.println("📚 Swagger UI: http://localhost:8080/api/swagger-ui.html");
        System.out.println("🐘 Database: PostgreSQL (localhost:5432/crud_db)");
        System.out.println("=".repeat(50) + "\n");
    }
}