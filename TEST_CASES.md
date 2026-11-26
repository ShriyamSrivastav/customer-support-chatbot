# Test Cases & Verification Suite

## Project: AI Chatbot for Customer Support using Spring Boot and JPA

This document outlines the formal test cases designed to validate the customer support chatbot's intent classification, REST API behavior, JPA database persistence, input validation, and fallback mechanisms.

---

## 📋 Comprehensive Test Cases Table

| Test ID | User Question / Action | Expected Intent | Keywords Matched | Expected Bot Response / Behavior | Verification Status |
| :--- | :--- | :--- | :--- | :--- | :---: |
| **TC-01** | `Hello` | Greeting | `hello` | "Hello! Welcome to Customer Support. How can I help you today?" | ✅ PASSED |
| **TC-02** | `Hi there, good morning` | Greeting | `hi`, `good morning` | "Hello! Welcome to Customer Support. How can I help you today?" | ✅ PASSED |
| **TC-03** | `Where is my order?` | Order Tracking | `where is my order` | "Please provide your Order ID so I can help you check the current status and tracking details of your shipment." | ✅ PASSED |
| **TC-04** | `Can you track my order status?` | Order Tracking | `order status`, `track` | "Please provide your Order ID so I can help you check the current status and tracking details of your shipment." | ✅ PASSED |
| **TC-05** | `I want to cancel my order` | Order Cancellation | `cancel my order` | "You can cancel your order directly from 'My Orders' > 'Cancel Order' before the item is dispatched. If already shipped, you can reject the delivery." | ✅ PASSED |
| **TC-06** | `How can I return my product?` | Product Return | `return` | "You can request a return through the 'My Orders' section within 7 days of delivery. Please ensure the product is unused and in its original packaging." | ✅ PASSED |
| **TC-07** | `What is your return policy?` | Product Return | `return policy` | "You can request a return through the 'My Orders' section within 7 days of delivery. Please ensure the product is unused and in its original packaging." | ✅ PASSED |
| **TC-08** | `When will I get my refund?` | Refund | `refund`, `when will i get refund` | "Refunds are processed within 5 to 7 business days after the returned item passes quality inspection. The amount is credited back to your original payment method." | ✅ PASSED |
| **TC-09** | `My payment failed but money was deducted` | Payment Issue | `payment failed`, `payment` | "If money was deducted for a failed order, your bank will automatically reverse the transaction within 3 to 5 business days. For urgent verification, please share the transaction reference number." | ✅ PASSED |
| **TC-10** | `How long does delivery take?` | Delivery Timeline | `delivery`, `how long delivery` | "Standard delivery takes 3 to 5 business days. Express delivery arrives within 24 to 48 hours. You will receive an SMS and email notification once dispatched." | ✅ PASSED |
| **TC-11** | `What is the warranty on this product?` | Product Info | `warranty` | "All products come with a 1-year standard manufacturer warranty. You can view detailed technical specifications and customer reviews directly on the product's details page." | ✅ PASSED |
| **TC-12** | `The item received was damaged and broken` | Complaint | `damaged item`, `broken` | "We sincerely apologize for the inconvenience. Please share your registered email and order details, or call our customer care at 1800-123-4567 so we can resolve this with high priority." | ✅ PASSED |
| **TC-13** | `I need to speak to a human agent` | Contact Support | `speak to agent`, `agent`, `human` | "You can reach our 24/7 human support team via toll-free helpline at 1800-123-4567 or email us anytime at support@example.com." | ✅ PASSED |
| **TC-14** | `Thank you so much` | Gratitude | `thank you` | "You're welcome! I'm happy to help. Let me know if you need assistance with anything else." | ✅ PASSED |
| **TC-15** | `Goodbye, see you` | Goodbye | `goodbye`, `bye` | "Goodbye! Thank you for contacting our customer support. Have a wonderful day ahead!" | ✅ PASSED |
| **TC-16** | `Tell me a joke about dragons` | Unknown / Fallback | *(None)* | "I'm sorry, I couldn't understand your question. Please contact customer support at support@example.com or try asking about orders, returns, refunds, payments, or delivery." | ✅ PASSED |
| **TC-17** | `   ` (Empty / Whitespace) | Validation | *(None)* | HTTP 400 Bad Request with: `"Message cannot be empty. Please type a valid customer support question."` | ✅ PASSED |
| **TC-18** | Page Refresh / Reload | Chat History | Database Retrieval | HTTP 200 GET `/api/chat/history` loads all previous messages from H2 database in chronological order. | ✅ PASSED |
| **TC-19** | Click "Clear Chat" | Delete History | Database Deletion | HTTP 200 DELETE `/api/chat/history` deletes all rows in `chat_messages` table and resets UI. | ✅ PASSED |

---

## 🧪 How to Manually Run These Tests

### 1. Automated Unit Tests
Run the Maven test suite:
```powershell
.\mvnw.cmd test
```
Result: All 10 unit tests execute with `BUILD SUCCESS`.

### 2. Live API Testing via PowerShell
Start the application:
```powershell
.\mvnw.cmd spring-boot:run
```

In another terminal, test sending a query:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/chat" -Method Post -ContentType "application/json" -Body '{"message":"Where is my order?"}'
```

Test retrieving history:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/chat/history" -Method Get
```

### 3. Web UI Testing
1. Open `http://localhost:8080/` in Google Chrome / Edge.
2. Click any suggestion chip (e.g. "Track Order"). Notice immediate user message and bot reply.
3. Type an empty space and press Enter -> browser alerts with a friendly warning.
4. Refresh the page -> previous conversation re-populates from the H2 database.
5. Click "Clear Chat" -> confirms and clears both the screen and the database.
