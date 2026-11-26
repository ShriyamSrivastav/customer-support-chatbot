# AI Chatbot for Customer Support using Spring Boot and JPA

An academic, beginner-friendly, full-stack customer support chatbot application built with **Java 21**, **Spring Boot 3**, **Spring Data JPA**, and an embedded **H2 database**, featuring an interactive web interface.

---

## 1. Project Title
**AI Chatbot for Customer Support using Spring Boot and JPA**

---

## 2. Project Objective
In modern e-commerce and web applications, customer support agents are often overwhelmed by repetitive inquiries such as order tracking, refund inquiries, return guidelines, and payment issues. 

The primary objective of this project is to build an automated, reliable customer-support chatbot prototype that:
1. Receives customer queries in real time through a web-based chat interface.
2. Identifies customer intent using transparent keyword/intent classification.
3. Formulates an instant, helpful customer service response.
4. Persists the conversation (both user questions and bot answers) into an **H2 relational database** using **JPA (Java Persistence API)** and **Hibernate**.
5. Displays conversation history upon startup and allows clearing history when needed.

---

## 3. Features
* **Interactive Web Chat UI**: Modern, responsive chat interface with message bubbles, avatars, timestamps, and typing indicators.
* **Quick Suggestion Chips**: One-click quick questions for common customer queries (Order Tracking, Returns, Refunds, Payments, Human Agent).
* **Intent-Based AI Response Engine**: Accurately recognizes greetings, order statuses, cancellations, returns, refunds, payment issues, delivery timelines, complaints, and contact requests.
* **Graceful Fallback Handling**: If a user asks an unknown or out-of-scope question, the chatbot returns a polite fallback message with guidance.
* **Input Validation**: Empty or blank messages are caught with user-friendly alerts.
* **Database Persistence via JPA**: Every conversation turn is saved in an H2 file database (`./data/chatbotdb`).
* **Chat History Retrieval**: Automatically reloads previous chats when the user opens or refreshes the page.
* **Built-in H2 Web Console**: Direct browser-based database management interface at `/h2-console` to inspect stored tables during college project demonstrations.
* **Zero External Dependencies / No API Keys**: Completely self-contained; no OpenAI, Gemini, or paid API keys required.

---

## 4. Technologies Used

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Language** | Java 21 | Core programming language |
| **Framework** | Spring Boot 3.2.5 | Enterprise backend framework, dependency injection, and embedded Tomcat server |
| **Web / REST** | Spring Web (Spring MVC) | RESTful API controllers and JSON serialization |
| **ORM / Persistence** | Spring Data JPA & Hibernate | Object-Relational Mapping (ORM) to interact with the database without writing manual SQL |
| **Database** | H2 Database (File-based) | Lightweight embedded SQL database that stores data in `./data/chatbotdb` |
| **Build Tool** | Apache Maven 3.9 | Dependency management and build automation |
| **Frontend** | HTML5, CSS3, Vanilla JavaScript | Responsive client interface communicating with backend using standard `fetch()` API |
| **Testing** | JUnit 5 & Mockito | Automated unit tests for service layer and intent logic |

---

## 5. Project Structure

```
customer-support-chatbot/
├── pom.xml                                   # Maven dependencies & build configuration
├── mvnw.cmd                                  # Maven wrapper execution script
├── README.md                                 # Main project documentation
├── VIVA_GUIDE.md                             # Comprehensive college viva preparation guide
├── PROJECT_EXPLANATION.md                    # 10-step beginner breakdown of the project
├── TEST_CASES.md                             # Complete test suite & verification table
├── src/
│   ├── main/
│   │   ├── java/com/example/chatbot/
│   │   │   ├── ChatbotApplication.java      # Main Spring Boot entry point
│   │   │   ├── entity/
│   │   │   │   └── ChatMessage.java          # JPA Entity mapped to 'chat_messages' table
│   │   │   ├── repository/
│   │   │   │   └── ChatMessageRepository.java# Spring Data JPA repository for DB operations
│   │   │   ├── service/
│   │   │   │   └── ChatService.java          # Chatbot intent matching & business logic
│   │   │   ├── controller/
│   │   │   │   └── ChatController.java       # REST Controller exposing HTTP endpoints
│   │   │   └── dto/
│   │   │       └── ChatRequest.java          # DTO for incoming JSON request
│   │   └── resources/
│   │       ├── application.properties        # App, H2, and JPA configuration
│   │       └── static/                       # Frontend web files
│   │           ├── index.html                # Chatbot webpage structure
│   │           ├── style.css                 # Clean, modern styling
│   │           └── script.js                 # REST API integration & DOM updates
│   └── test/
│       └── java/com/example/chatbot/
│           └── ChatServiceTest.java          # Unit tests verifying bot intents
```

---

## 6. How the Application Works (End-to-End Architecture)

The system follows a classic **Layered Architecture**:

```
[ User Browser / Web UI ]
          │
          │ 1. HTTP POST /api/chat with {"message": "Where is my order?"}
          ▼
[ REST Controller: ChatController.java ]
          │
          │ 2. Validates input and delegates to Service
          ▼
[ Service Layer: ChatService.java ]
          │
          │ 3. Analyzes query keywords -> selects Customer Support response
          │ 4. Creates ChatMessage entity object
          ▼
[ Repository Layer: ChatMessageRepository.java ]
          │
          │ 5. Calls repository.save(chatMessage)
          ▼
[ JPA / Hibernate ORM ]
          │
          │ 6. Automatically executes SQL: INSERT INTO chat_messages VALUES (...)
          ▼
[ H2 Relational Database ]
          │
          │ 7. Persists row into ./data/chatbotdb.mv.db file
          ▼
[ JSON Response returned to Browser ]
          │
          │ 8. script.js appends bot bubble to UI
```

---

## 7. Database Design

### Table Name: `chat_messages`

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | Primary Key, Auto-Increment | Unique identifier for each conversation turn |
| `user_message` | `VARCHAR(1000)` | NOT NULL | Exact text typed by the user |
| `bot_response` | `VARCHAR(2000)` | NOT NULL | Response generated by the chatbot |
| `created_at` | `TIMESTAMP` | NOT NULL | Date and time when the message was processed |

---

## 8. REST APIs

### 1. Send Message to Chatbot
* **Method**: `POST`
* **URL**: `/api/chat`
* **Content-Type**: `application/json`
* **Sample Request**:
  ```json
  {
    "message": "Where is my order?"
  }
  ```
* **Sample Response (200 OK)**:
  ```json
  {
    "id": 1,
    "userMessage": "Where is my order?",
    "botResponse": "Please provide your Order ID so I can help you check the current status and tracking details of your shipment.",
    "timestamp": "2026-09-09T18:55:00"
  }
  ```

### 2. Get Chat History
* **Method**: `GET`
* **URL**: `/api/chat/history`
* **Sample Response (200 OK)**:
  ```json
  [
    {
      "id": 1,
      "userMessage": "Where is my order?",
      "botResponse": "Please provide your Order ID so I can help you check...",
      "timestamp": "2026-09-09T18:55:00"
    }
  ]
  ```

### 3. Clear Chat History
* **Method**: `DELETE`
* **URL**: `/api/chat/history`
* **Sample Response (200 OK)**:
  ```json
  {
    "message": "Chat history successfully cleared."
  }
  ```

---

## 9. How JPA is Used in this Project

1. **Entity Definition (`ChatMessage.java`)**: The `@Entity` annotation tells Hibernate that instances of this class represent rows in the database. `@Id` and `@GeneratedValue` manage primary keys automatically.
2. **Repository Abstraction (`ChatMessageRepository.java`)**: By extending `JpaRepository<ChatMessage, Long>`, Spring Data JPA automatically provides ready-to-use CRUD methods:
   * `save(entity)`: Saves new messages.
   * `findAllByOrderByTimestampAsc()`: Automatically generates SQL `SELECT * FROM chat_messages ORDER BY created_at ASC`.
   * `deleteAll()`: Empties the table when user clicks "Clear Chat".
3. **Database Schema Auto-Generation**: In `application.properties`, `spring.jpa.hibernate.ddl-auto=update` tells Hibernate to automatically create the table upon first run.

---

## 10. How the Chatbot Generates Responses

The chatbot uses a **rule-based Natural Language Processing (NLP) intent classification engine**:
1. **Normalization**: The incoming text is trimmed, converted to lowercase, and stripped of extraneous punctuation symbols.
2. **Intent Matching**: The service evaluates normalized tokens against predefined keyword dictionaries corresponding to core e-commerce customer support domains:
   * **Greeting**: "hello", "hi", "hey"
   * **Order Status**: "order status", "track order", "where is my order", "order id"
   * **Order Cancellation**: "cancel order", "cancellation"
   * **Product Return**: "return", "return product", "return policy", "replace"
   * **Refund**: "refund", "money back", "refund status"
   * **Payment Issue**: "payment failed", "charged twice", "debited"
   * **Delivery Timeline**: "delivery", "shipping", "courier", "dispatch"
   * **Product Details**: "product info", "warranty", "specifications"
   * **Complaint**: "complaint", "damaged item", "bad product", "broken"
   * **Contact Human**: "contact support", "talk to human", "speak to agent", "helpline"
   * **Gratitude / Goodbye**: "thank you", "thanks", "bye", "goodbye"
3. **Fallback**: Any query that does not trigger recognized keywords receives a helpful fallback message prompting the user with valid topics and human support contact details.

---

## 11. How to Run the Project

### Method 1: One-Click Batch File (Easiest)
Simply go to the project folder in Windows File Explorer and **double-click**:
* `run.bat` (or `start_project.bat`)

This batch file will:
1. Automatically verify Java and Maven.
2. Launch the Spring Boot server.
3. Automatically open your default web browser to [http://localhost:8081/](http://localhost:8081/).

*(To stop the server at any time, just close the terminal or double-click `stop.bat`)*

---

### Method 2: Using Terminal / PowerShell

1. Open PowerShell or Command Prompt.
2. Navigate to the project folder:
   ```powershell
   cd C:\Users\shriy\.gemini\antigravity\scratch\customer-support-chatbot
   ```
3. Start the application:
   ```powershell
   .\run.bat
   ```
   *(Or using Maven: `.\mvnw.cmd spring-boot:run`)*
4. Once started, open your web browser:
   * **Chatbot Interface**: [http://localhost:8081/](http://localhost:8081/)
   * **H2 Database Console**: [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
     * JDBC URL: `jdbc:h2:file:./data/chatbotdb`
     * User Name: `sa`
     * Password: *(leave blank)*

---

## 12. Example Questions to Test

| Question | Expected Response Topic |
| :--- | :--- |
| `Hello` | Greeting and welcome prompt |
| `Where is my order?` | Request for Order ID to track shipment |
| `I want to return my product` | Explains 7-day return policy |
| `How can I get a refund?` | Explains 5-7 business day refund timeline |
| `My payment failed but money was deducted` | Informs about 3-5 day automatic bank reversal |
| `How long does delivery take?` | Details 3-5 day standard delivery time |
| `I want to cancel my order` | Explains cancellation via 'My Orders' |
| `I need customer support helpline` | Provides 1800-123-4567 toll-free number and email |
| `What is the capital of Mars?` | Graceful fallback response |

---

## 13. Expected Output

When you type `Where is my order?` and press **Send**:
1. User message bubble appears in blue on the right.
2. Typing indicator briefly appears.
3. Bot responds in a clean grey bubble on the left:
   > *"Please provide your Order ID so I can help you check the current status and tracking details of your shipment."*
4. A new record is stored in the `chat_messages` table in H2.
5. In the H2 console (`http://localhost:8080/h2-console`), running `SELECT * FROM chat_messages;` displays the saved record with its auto-generated ID, timestamp, user message, and bot answer.

---

## 14. Common Troubleshooting Steps

1. **Port 8080 is already in use (`Address already in use: bind`)**:
   * Change `server.port=8081` in `src/main/resources/application.properties`.
   * Access the UI at `http://localhost:8081/`.
2. **Database is locked**:
   * H2 file database allows single-process access at a time. If you stop the app, make sure no leftover Java process is running in the background (`taskkill /F /IM java.exe`).
3. **Chat history doesn't clear**:
   * Click the "Clear Chat" button and confirm the browser alert. It calls `DELETE /api/chat/history` and resets the H2 table.
