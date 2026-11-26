/**
 * AI Customer Support Chatbot - Frontend Script
 * 
 * Interacts with Spring Boot backend via REST APIs:
 * - POST   /api/chat         -> Sends message, receives response & saved entity
 * - GET    /api/chat/history -> Loads saved conversations from H2 via JPA
 * - DELETE /api/chat/history -> Clears history
 */

document.addEventListener('DOMContentLoaded', () => {
    const chatForm = document.getElementById('chat-form');
    const messageInput = document.getElementById('message-input');
    const chatMessages = document.getElementById('chat-messages');
    const sendBtn = document.getElementById('send-btn');
    const clearBtn = document.getElementById('clear-btn');
    const typingIndicator = document.getElementById('typing-indicator');
    const chips = document.querySelectorAll('.chip');

    // Load saved chat history from the backend database on page load
    loadChatHistory();

    // Handle form submission (Sending message)
    chatForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const text = messageInput.value.trim();

        if (!text) {
            alert('Please enter a valid message.');
            return;
        }

        await sendMessage(text);
    });

    // Handle Quick Suggestion Chip clicks
    chips.forEach(chip => {
        chip.addEventListener('click', () => {
            const suggestedText = chip.getAttribute('data-msg');
            messageInput.value = suggestedText;
            sendMessage(suggestedText);
        });
    });

    // Handle Clear Chat button
    clearBtn.addEventListener('click', async () => {
        if (!confirm('Are you sure you want to clear all chat history from the database?')) {
            return;
        }

        try {
            const response = await fetch('/api/chat/history', { method: 'DELETE' });
            if (response.ok) {
                // Clear UI messages except the initial greeting
                chatMessages.innerHTML = `
                    <div class="message-row bot-row">
                        <div class="avatar-small">🤖</div>
                        <div class="bubble bot-bubble">
                            <p>Chat history has been cleared. How can I assist you now?</p>
                            <span class="timestamp">${formatTime(new Date())}</span>
                        </div>
                    </div>
                `;
            } else {
                alert('Failed to clear history from server.');
            }
        } catch (error) {
            console.error('Error clearing history:', error);
            alert('Error connecting to backend server.');
        }
    });

    /**
     * Sends message to POST /api/chat
     */
    async function sendMessage(userText) {
        // Append user bubble to UI immediately
        appendUserMessage(userText, new Date());

        // Clear input and focus
        messageInput.value = '';
        messageInput.disabled = true;
        sendBtn.disabled = true;
        showTyping(true);

        try {
            const response = await fetch('/api/chat', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ message: userText })
            });

            if (!response.ok) {
                const errorData = await response.json().catch(() => ({}));
                const errMsg = errorData.error || 'Server error occurred.';
                appendBotMessage(`Error: ${errMsg}`, new Date());
                return;
            }

            const data = await response.json();
            // data contains: { id, userMessage, botResponse, timestamp }
            appendBotMessage(data.botResponse, data.timestamp || new Date());

        } catch (error) {
            console.error('API Error:', error);
            appendBotMessage("Sorry, I'm having trouble connecting to the backend server. Please verify the Spring Boot application is running.", new Date());
        } finally {
            showTyping(false);
            messageInput.disabled = false;
            sendBtn.disabled = false;
            messageInput.focus();
        }
    }

    /**
     * Fetches saved chat history from GET /api/chat/history
     */
    async function loadChatHistory() {
        try {
            const response = await fetch('/api/chat/history');
            if (response.ok) {
                const history = await response.json();
                if (history && history.length > 0) {
                    // Render existing historical messages
                    history.forEach(item => {
                        appendUserMessage(item.userMessage, item.timestamp);
                        appendBotMessage(item.botResponse, item.timestamp);
                    });
                }
            }
        } catch (err) {
            console.log('Could not load chat history yet (server might be starting up).', err);
        }
    }

    /**
     * Appends a user message bubble (aligned to the right)
     */
    function appendUserMessage(text, timestamp) {
        const row = document.createElement('div');
        row.className = 'message-row user-row';

        const bubble = document.createElement('div');
        bubble.className = 'bubble user-bubble';
        bubble.innerHTML = `
            <p>${escapeHtml(text)}</p>
            <span class="timestamp">${formatTime(timestamp)}</span>
        `;

        row.appendChild(bubble);
        chatMessages.appendChild(row);
        scrollToBottom();
    }

    /**
     * Appends a bot message bubble (aligned to the left)
     */
    function appendBotMessage(text, timestamp) {
        const row = document.createElement('div');
        row.className = 'message-row bot-row';

        row.innerHTML = `
            <div class="avatar-small">🤖</div>
            <div class="bubble bot-bubble">
                <p>${escapeHtml(text)}</p>
                <span class="timestamp">${formatTime(timestamp)}</span>
            </div>
        `;

        chatMessages.appendChild(row);
        scrollToBottom();
    }

    /**
     * Smoothly scrolls chat window to latest message
     */
    function scrollToBottom() {
        chatMessages.scrollTop = chatMessages.scrollHeight;
    }

    function showTyping(show) {
        typingIndicator.style.display = show ? 'flex' : 'none';
        if (show) scrollToBottom();
    }

    function formatTime(dateInput) {
        try {
            const date = new Date(dateInput);
            return date.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
        } catch (e) {
            return '';
        }
    }

    function escapeHtml(str) {
        if (!str) return '';
        return str
            .replace(/&/g, '&amp;')
            .replace(/</g, '&lt;')
            .replace(/>/g, '&gt;')
            .replace(/"/g, '&quot;')
            .replace(/'/g, '&#039;');
    }
});
