# Project Explanation: Step-by-Step Development Breakdown

## Project: AI Chatbot for Customer Support using Spring Boot and JPA

This document explains the complete construction of the project from scratch in 10 clear, logical steps. For every step, we explain **what was done**, **how it was implemented**, and **why it was designed this way**.

---

### Step 1: Environment & Project Scaffolding
* **What was done:** Set up the project directory structure following standard Maven conventions (`src/main/java`, `src/main/resources/static`, etc.) and configured Apache Maven.
* **Why it was done:** Maven enforces standard directory organization across Java projects. Putting files in standard directories ensures that Spring Boot automatically detects components, entities, configuration files, and static web assets without requiring explicit path configurations.

---

### Step 2: Build Configuration (`pom.xml`)
* **What was done:** Created `pom.xml` with `spring-boot-starter-parent` version 3.2.5 and Java version 21.
* **Why it was done:** `spring-boot-starter-parent` manages compatible versions for all Spring dependencies, transitive libraries, and Maven plugins. This avoids dependency version conflicts (jar hell) and ensures a stable build.

---

### Step 3: Dependency Selection
* **What was done:** Selected 4 focused dependencies:
  1. `spring-boot-starter-web`: Provides Spring MVC, embedded Apache Tomcat, and Jackson JSON parser.
  2. `spring-boot-starter-data-jpa`: Bundles Hibernate ORM, JPA interfaces, and Spring Data repositories.
  3. `com.h2database:h2`: An embedded SQL database that runs directly inside Java.
  4. `spring-boot-starter-test`: Bundles JUnit 5 and Mockito for automated testing.
* **Why it was done:** We strictly avoided overengineering. We did not include Security, WebSockets, or Cloud SDKs because they would introduce unnecessary complexity for a beginner academic project. Every dependency included has a clear, essential purpose.

---

### Step 4: JPA Entity & Database Table Creation (`ChatMessage.java`)
* **What was done:** Created `ChatMessage.java` in package `com.example.chatbot.entity`. Annotated the class with `@Entity` and `@Table(name = "chat_messages")`. Defined fields: `id`, `userMessage`, `botResponse`, and `timestamp`.
* **Why it was done:** In relational databases, data is organized in rows and columns. In Java, data is represented as objects. JPA allows us to map the Java `ChatMessage` class directly to the `chat_messages` table. When Spring Boot starts, Hibernate checks the database and automatically generates the table schema according to `spring.jpa.hibernate.ddl-auto=update`.

---

### Step 5: Spring Data JPA Repository (`ChatMessageRepository.java`)
* **What was done:** Created the `ChatMessageRepository` interface extending `JpaRepository<ChatMessage, Long>`, and declared the finder method `findAllByOrderByTimestampAsc()`.
* **Why it was done:** In traditional Java (JDBC), writing database queries requires opening connections, creating statements, handling SQL exceptions, and iterating over ResultSets. Spring Data JPA eliminates all of that boilerplate code. By simply extending `JpaRepository`, Spring dynamically generates SQL implementations for saving, deleting, and querying entities at runtime.

---

### Step 6: Chatbot Business Logic & Intent Engine (`ChatService.java`)
* **What was done:** Created `ChatService.java` annotated with `@Service`. 
  - Implemented `generateBotResponse(String userMessage)` which normalizes user input and matches keywords to 12+ customer service intents (Order Tracking, Cancellations, Returns, Refunds, Payments, Delivery, Complaints, Support helpline, etc.).
  - Implemented `processAndSaveMessage(String message)` which invokes intent matching, packages the result into a `ChatMessage` entity, and saves it via `chatMessageRepository.save()`.
* **Why it was done:** Separating business logic into a dedicated Service layer adheres to the **Single Responsibility Principle**. Controllers should only handle HTTP routing and response codes, while the Service handles intelligence, validation, and data persistence decisions.

---

### Step 7: REST API Controller (`ChatController.java`)
* **What was done:** Created `ChatController.java` annotated with `@RestController` and `@RequestMapping("/api/chat")`.
  - `POST /api/chat`: Receives JSON `{ "message": "..." }`, validates that it is not blank, calls `chatService.processAndSaveMessage()`, and returns the saved entity as JSON.
  - `GET /api/chat/history`: Returns all stored messages as a JSON array.
  - `DELETE /api/chat/history`: Empties the table when a user wants a fresh start.
* **Why it was done:** REST (Representational State Transfer) is the industry-standard way for web and mobile frontends to communicate with backends. Using JSON allows any client (browser, mobile app, or Postman) to communicate with our Spring Boot server effortlessly.

---

### Step 8: Frontend Interface (`index.html`, `style.css`, `script.js`)
* **What was done:** Created static web resources in `src/main/resources/static/`:
  - `index.html`: Responsive layout with header, chat bubble container, quick suggestion chips, and input field.
  - `style.css`: Clean, modern styling with avatars, distinct blue user bubbles (right) and light grey bot bubbles (left), smooth scrollbars, and typing animation.
  - `script.js`: Vanilla JavaScript that calls `fetch('/api/chat')` on message submit and `fetch('/api/chat/history')` on page load.
* **Why it was done:** Placing static assets inside `src/main/resources/static/` allows Spring Boot's embedded Tomcat server to serve `index.html` automatically at `http://localhost:8080/`. Vanilla HTML/CSS/JS was chosen instead of heavy frameworks (like React or Angular) to keep the project completely lightweight, understandable, and runnable without needing Node.js or npm.

---

### Step 9: Database Persistence & Configuration (`application.properties`)
* **What was done:** Configured H2 with `jdbc:h2:file:./data/chatbotdb`. Enabled the H2 Web Console at `/h2-console`.
* **Why it was done:** By default, H2 runs entirely in memory (`mem:`), which means all data disappears as soon as the server stops. By changing the URL to `file:./data/chatbotdb`, conversations are saved to a file on disk. When you restart the application tomorrow, your previous chats will still be there! Furthermore, enabling `/h2-console` lets you show examiners the live database tables in your browser.

---

### Step 10: Testing & Verification (`ChatServiceTest.java`)
* **What was done:** Wrote comprehensive unit tests using JUnit 5 and Mockito to test all intent categories, fallback handling, empty input validation, and repository interaction.
* **Why it was done:** Automated tests prove that the chatbot logic works accurately and reliably under different user inputs before deploying or demonstrating the project in college.
