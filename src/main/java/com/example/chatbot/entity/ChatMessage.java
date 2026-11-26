package com.example.chatbot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * ChatMessage Entity.
 * 
 * Represents a single message exchange between the user and the chatbot.
 * 
 * JPA / Hibernate Annotations explained for College Viva:
 * - @Entity: Specifies that this Java class maps to a relational database table.
 * - @Table: Specifies the name of the database table ("chat_messages").
 * - @Id: Marks the primary key field.
 * - @GeneratedValue(strategy = GenerationType.IDENTITY): Instructs the database
 *   to auto-increment the ID column (e.g. 1, 2, 3...).
 * - @Column: Defines column attributes like length, nullability, etc.
 */
@Entity
@Table(name = "chat_messages")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_message", length = 1000, nullable = false)
    private String userMessage;

    @Column(name = "bot_response", length = 2000, nullable = false)
    private String botResponse;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime timestamp;

    // Default no-arg constructor required by JPA/Hibernate specification
    public ChatMessage() {
    }

    // Parameterized constructor for easy object creation
    public ChatMessage(String userMessage, String botResponse, LocalDateTime timestamp) {
        this.userMessage = userMessage;
        this.botResponse = botResponse;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }

    public String getBotResponse() {
        return botResponse;
    }

    public void setBotResponse(String botResponse) {
        this.botResponse = botResponse;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "ChatMessage{" +
                "id=" + id +
                ", userMessage='" + userMessage + '\'' +
                ", botResponse='" + botResponse + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
