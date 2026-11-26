package com.example.chatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Customer Support AI Chatbot application.
 * 
 * @SpringBootApplication enables:
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Automatically configures Spring Boot based on jar dependencies (e.g. H2, JPA, Web).
 * 3. @ComponentScan: Scans for @Component, @Service, @Repository, and @RestController in this package and subpackages.
 */
@SpringBootApplication
public class ChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatbotApplication.class, args);
        System.out.println("=========================================================");
        System.out.println("  AI Customer Support Chatbot is successfully running!   ");
        System.out.println("  Chatbot UI:    http://localhost:8081/                  ");
        System.out.println("  H2 Console:    http://localhost:8081/h2-console        ");
        System.out.println("  REST Endpoint: http://localhost:8081/api/chat          ");
        System.out.println("=========================================================");
    }
}
