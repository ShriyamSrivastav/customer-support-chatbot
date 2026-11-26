package com.example.chatbot;

import com.example.chatbot.entity.ChatMessage;
import com.example.chatbot.repository.ChatMessageRepository;
import com.example.chatbot.service.ChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for ChatService.
 * Validates chatbot intent recognition, fallback handling, and JPA repository interactions.
 */
@ExtendWith(MockitoExtension.class)
public class ChatServiceTest {

    @Mock
    private ChatMessageRepository chatMessageRepository;

    @InjectMocks
    private ChatService chatService;

    @Test
    void testGreetingIntent() {
        String response = chatService.generateBotResponse("Hello, good morning!");
        assertTrue(response.contains("Hello"), "Response should be a greeting.");
    }

    @Test
    void testOrderStatusIntent() {
        String response = chatService.generateBotResponse("Where is my order?");
        assertTrue(response.contains("Order ID"), "Response should prompt for Order ID.");
    }

    @Test
    void testReturnIntent() {
        String response = chatService.generateBotResponse("I want to return my product");
        assertTrue(response.contains("return"), "Response should mention return policy.");
    }

    @Test
    void testRefundIntent() {
        String response = chatService.generateBotResponse("How can I get my refund?");
        assertTrue(response.contains("Refunds are processed"), "Response should explain refund timeline.");
    }

    @Test
    void testPaymentIntent() {
        String response = chatService.generateBotResponse("My payment failed and money got deducted");
        assertTrue(response.contains("reverse the transaction"), "Response should address payment reversal.");
    }

    @Test
    void testDeliveryIntent() {
        String response = chatService.generateBotResponse("How long does shipping and delivery take?");
        assertTrue(response.contains("Standard delivery"), "Response should state delivery times.");
    }

    @Test
    void testContactSupportIntent() {
        String response = chatService.generateBotResponse("I need to speak to an agent");
        assertTrue(response.contains("1800-123-4567"), "Response should provide helpline number.");
    }

    @Test
    void testFallbackForUnknownIntent() {
        String response = chatService.generateBotResponse("Tell me a random joke about penguins");
        assertTrue(response.contains("couldn't understand your question"), "Response should fallback gracefully.");
    }

    @Test
    void testProcessAndSaveMessage() {
        ChatMessage mockSaved = new ChatMessage("Where is my order?", "Please provide your Order ID...", LocalDateTime.now());
        mockSaved.setId(1L);

        when(chatMessageRepository.save(any(ChatMessage.class))).thenReturn(mockSaved);

        ChatMessage result = chatService.processAndSaveMessage("Where is my order?");

        assertNotNull(result);
        assertEquals("Where is my order?", result.getUserMessage());
        verify(chatMessageRepository, times(1)).save(any(ChatMessage.class));
    }

    @Test
    void testEmptyMessageThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            chatService.processAndSaveMessage("   ");
        });
    }
}
