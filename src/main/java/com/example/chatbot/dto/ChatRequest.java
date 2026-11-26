package com.example.chatbot.dto;

/**
 * ChatRequest Data Transfer Object (DTO).
 * 
 * Maps incoming JSON request payload from the frontend:
 * {
 *   "message": "Where is my order?"
 * }
 */
public class ChatRequest {

    private String message;

    public ChatRequest() {
    }

    public ChatRequest(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
