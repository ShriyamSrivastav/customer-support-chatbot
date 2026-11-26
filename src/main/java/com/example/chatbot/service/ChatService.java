package com.example.chatbot.service;

import com.example.chatbot.entity.ChatMessage;
import com.example.chatbot.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ChatService.
 * 
 * Contains business logic for the AI Customer Support Chatbot:
 * 1. Analyzes user message using keyword and intent matching.
 * 2. Generates an appropriate customer support response.
 * 3. Persists conversation records into H2 database via JPA Repository.
 * 
 * College Viva Note:
 * This service implements a rule-based AI prototype. It inspects normalized
 * tokens/keywords to classify user intent into customer support categories
 * (Order Status, Return, Refund, Payment, etc.) without requiring external
 * paid APIs or heavy ML libraries.
 */
@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;

    @Autowired
    public ChatService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    /**
     * Processes a user question: generates bot response, saves the exchange in the database,
     * and returns the persisted entity.
     */
    public ChatMessage processAndSaveMessage(String rawUserMessage) {
        String trimmedMessage = (rawUserMessage != null) ? rawUserMessage.trim() : "";
        if (trimmedMessage.isEmpty()) {
            throw new IllegalArgumentException("User message cannot be empty.");
        }

        // 1. Generate chatbot response based on customer support intents
        String botResponse = generateBotResponse(trimmedMessage);

        // 2. Map data to JPA Entity
        ChatMessage chatMessage = new ChatMessage(
                trimmedMessage,
                botResponse,
                LocalDateTime.now()
        );

        // 3. Save to database using JPA repository (calls INSERT SQL behind the scenes)
        return chatMessageRepository.save(chatMessage);
    }

    /**
     * Determines the chatbot response using clean keyword and intent classification.
     */
    public String generateBotResponse(String userMessage) {
        if (userMessage == null || userMessage.trim().isEmpty()) {
            return "Please provide a valid question so I can assist you.";
        }

        // Normalize text to lowercase and remove common punctuation for reliable matching
        String query = userMessage.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ").trim();

        // 1. Greeting Intent
        if (containsAny(query, "hello", "hi", "hey", "good morning", "good afternoon", "good evening", "greetings")) {
            return "Hello! Welcome to Customer Support. How can I help you today?";
        }

        // 2. Order Status / Tracking Intent
        if (containsAny(query, "order status", "track order", "where is my order", "order id", "track my package", "order tracking", "track")) {
            return "Please provide your Order ID so I can help you check the current status and tracking details of your shipment.";
        }

        // 3. Order Cancellation Intent
        if (containsAny(query, "cancel order", "cancel my order", "cancellation", "how to cancel")) {
            return "You can cancel your order directly from 'My Orders' > 'Cancel Order' before the item is dispatched. If already shipped, you can reject the delivery.";
        }

        // 4. Product Return / Exchange Intent
        if (containsAny(query, "return", "return product", "return policy", "replace product", "exchange", "send back")) {
            return "You can request a return through the 'My Orders' section within 7 days of delivery. Please ensure the product is unused and in its original packaging.";
        }

        // 5. Refund Intent
        if (containsAny(query, "refund", "money back", "refund status", "when will i get refund", "refund policy")) {
            return "Refunds are processed within 5 to 7 business days after the returned item passes quality inspection. The amount is credited back to your original payment method.";
        }

        // 6. Payment Issue Intent
        if (containsAny(query, "payment", "payment failed", "transaction failed", "charged twice", "debited", "payment error", "money deducted")) {
            return "If money was deducted for a failed order, your bank will automatically reverse the transaction within 3 to 5 business days. For urgent verification, please share the transaction reference number.";
        }

        // 7. Delivery Information Intent
        if (containsAny(query, "delivery", "shipping", "how long delivery", "dispatch", "courier", "when will it arrive", "estimated delivery", "shipment")) {
            return "Standard delivery takes 3 to 5 business days. Express delivery arrives within 24 to 48 hours. You will receive an SMS and email notification once dispatched.";
        }

        // 8. Product Information / Warranty Intent
        if (containsAny(query, "product info", "warranty", "guarantee", "product details", "specifications", "is this in stock")) {
            return "All products come with a 1-year standard manufacturer warranty. You can view detailed technical specifications and customer reviews directly on the product's details page.";
        }

        // 9. Complaint / Escalation Intent
        if (containsAny(query, "complaint", "poor service", "damaged item", "bad product", "broken product", "not working", "escalate", "unhappy")) {
            return "We sincerely apologize for the inconvenience. Please share your registered email and order details, or call our customer care at 1800-123-4567 so we can resolve this with high priority.";
        }

        // 10. Contact Human Support Intent
        if (containsAny(query, "contact support", "talk to human", "speak to agent", "agent", "human", "representative", "customer care number", "helpline", "phone number", "customer support")) {
            return "You can reach our 24/7 human support team via toll-free helpline at 1800-123-4567 or email us anytime at support@example.com.";
        }

        // 11. Gratitude Intent
        if (containsAny(query, "thank you", "thanks", "appreciate it", "great help", "thank you very much")) {
            return "You're welcome! I'm happy to help. Let me know if you need assistance with anything else.";
        }

        // 12. Goodbye Intent
        if (containsAny(query, "bye", "goodbye", "see you", "exit", "quit")) {
            return "Goodbye! Thank you for contacting our customer support. Have a wonderful day ahead!";
        }

        // 13. Fallback for unrecognized questions
        return "I'm sorry, I couldn't understand your question. Please contact customer support at support@example.com or try asking about orders, returns, refunds, payments, or delivery.";
    }

    /**
     * Helper method to check if the query string contains any of the target keywords/phrases.
     * Uses word-boundary padding for short keywords (like "hi", "hey", "bye") to prevent false positives.
     */
    private boolean containsAny(String query, String... keywords) {
        String padded = " " + query.toLowerCase().replaceAll("[^a-z0-9]", " ") + " ";
        for (String keyword : keywords) {
            String trimmed = keyword.toLowerCase().trim();
            if (trimmed.length() <= 3) {
                if (padded.contains(" " + trimmed + " ")) {
                    return true;
                }
            } else {
                if (padded.contains(trimmed)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Retrieves all chat history ordered chronologically.
     */
    public List<ChatMessage> getAllMessages() {
        return chatMessageRepository.findAllByOrderByTimestampAsc();
    }

    /**
     * Clears all saved chat messages from the database.
     */
    public void clearHistory() {
        chatMessageRepository.deleteAll();
    }
}
