package com.example.chatbot.controller;

import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.entity.ChatMessage;
import com.example.chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * ChatController.
 * 
 * REST Controller providing HTTP API endpoints for the chatbot:
 * 1. POST   /api/chat         -> Sends a message to the bot and receives a response
 * 2. GET    /api/chat/history -> Fetches saved chat messages from the database
 * 3. DELETE /api/chat/history -> Clears all chat history
 * 
 * College Viva Explanation:
 * - @RestController: Marks this class as a Spring REST Controller where methods
 *   return domain objects serialized directly into JSON response bodies (combines @Controller + @ResponseBody).
 * - @RequestMapping("/api/chat"): Base path for all endpoints in this controller.
 * - @CrossOrigin: Allows frontend web clients to communicate without CORS issues.
 * - @Autowired: Injects the ChatService bean automatically (Dependency Injection / Inversion of Control).
 */
@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    @Autowired
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    /**
     * Endpoint to send a customer message and get the bot response.
     * Maps to: POST /api/chat
     * 
     * Request Body:
     * {
     *   "message": "Where is my order?"
     * }
     * 
     * Response:
     * {
     *   "id": 1,
     *   "userMessage": "Where is my order?",
     *   "botResponse": "Please provide your Order ID so I can help you check...",
     *   "timestamp": "2026-09-09T18:50:00"
     * }
     */
    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody(required = false) ChatRequest request) {
        if (request == null || request.getMessage() == null || request.getMessage().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Message cannot be empty. Please type a valid customer support question."));
        }

        try {
            ChatMessage savedMessage = chatService.processAndSaveMessage(request.getMessage());
            return ResponseEntity.ok(savedMessage);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "An error occurred while processing your message: " + e.getMessage()));
        }
    }

    /**
     * Endpoint to retrieve all chat history.
     * Maps to: GET /api/chat/history
     * 
     * Response: Array of ChatMessage objects sorted chronologically.
     */
    @GetMapping("/history")
    public ResponseEntity<List<ChatMessage>> getChatHistory() {
        List<ChatMessage> history = chatService.getAllMessages();
        return ResponseEntity.ok(history != null ? history : Collections.emptyList());
    }

    /**
     * Endpoint to clear conversation history.
     * Maps to: DELETE /api/chat/history
     */
    @DeleteMapping("/history")
    public ResponseEntity<Map<String, String>> clearHistory() {
        chatService.clearHistory();
        return ResponseEntity.ok(Map.of("message", "Chat history successfully cleared."));
    }
}
