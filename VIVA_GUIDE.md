# College Viva & Presentation Guide

## Project: AI Chatbot for Customer Support using Spring Boot and JPA

This guide is structured to help you confidently present your project and answer any viva question from professors and external examiners in simple, clear, and technically accurate language.

---

## 🎯 Quick Elevator Pitches (Memorize One of These)

### ⏱️ 30-Second Explanation (Quick Summary)
> "Good morning, Sir/Madam. My project is an **AI-inspired Customer Support Chatbot** built using **Spring Boot**, **Spring Data JPA**, and an embedded **H2 database**. It provides an interactive web interface where customers can ask everyday support questions like order tracking, returns, refunds, and payment issues. The backend processes the questions using rule-based intent matching, generates instantaneous customer support responses, and persists the full conversation history to the database using JPA/Hibernate."

---

### ⏱️ 1-Minute Explanation (Standard College Presentation)
> "Good morning. In e-commerce platforms, customer support teams spend hours answering repetitive questions. My project solves this by creating an automated **Customer Support Chatbot**. 
> 
> On the frontend, I developed a clean, responsive chat interface using HTML, CSS, and JavaScript. When a user enters a query, JavaScript sends an asynchronous HTTP POST request to a Spring Boot REST API.
> 
> The Spring Boot backend follows a strict 3-tier layered architecture:
> 1. The **REST Controller** accepts the request.
> 2. The **Service Layer** analyzes the question using keyword-based intent classification and selects the right customer support response.
> 3. The **Repository Layer** uses **Spring Data JPA** and **Hibernate** to automatically persist the question, bot answer, and timestamp into an **H2 file-based database**.
> 
> The application also loads previous chat history upon page refresh and handles unknown questions gracefully with a fallback response. It runs completely locally without requiring external paid API keys."

---

### ⏱️ 2-Minute Explanation (Detailed Project Defense)
> "Respected examiners, I present my project: **AI Chatbot for Customer Support using Spring Boot and JPA**.
> 
> **Motivation & Problem:** E-commerce businesses face heavy support ticket volumes for common inquiries such as order tracking, refund timelines, and return policies. Human support for these basic queries is costly and slow.
> 
> **System Architecture:**
> I implemented a decoupled, layered architecture:
> - **Frontend (Presentation Layer):** Created with HTML5, CSS3, and modern JavaScript. It includes quick suggestion chips, message bubbles, and real-time history fetching using the `fetch()` API.
> - **Controller Layer:** `ChatController` exposes REST endpoints (`/api/chat` for sending messages and `/api/chat/history` for retrieving stored messages). It validates inputs to ensure no empty queries reach the database.
> - **Service Layer:** `ChatService` acts as the intelligence core. It cleans the user's input, identifies customer service intents (like Order Status, Cancellation, Returns, Refunds, Payment issues, Complaints, etc.), and generates appropriate responses. If an inquiry is outside of the supported domain, it triggers a helpful fallback message with customer support contact info.
> - **Data Persistence Layer:** Using **Spring Data JPA** and **Hibernate ORM**, we map the Java `ChatMessage` entity to a relational database table `chat_messages`. Because we extend `JpaRepository`, Spring automatically provides CRUD implementations at runtime without us having to write SQL queries manually.
> - **Database:** We configured an embedded **H2 file-based database** (`./data/chatbotdb`). This makes the application completely lightweight, portable, and persistent across server restarts, while also providing a built-in web console for live database inspection.
> 
> **Technical Honesty:** The chatbot uses a robust rule-based NLP intent classification system. It does not depend on cloud-based LLM APIs like OpenAI or Gemini, ensuring the project is 100% reliable, runs offline, has zero subscription costs, and never experiences rate-limiting."

---

## 🏛️ Architecture Walkthrough in Simple Words

Explain this when the examiner points to your code or asks "Explain your data flow":

```
[ Frontend: index.html & script.js ]
                │
                ▼ (1) HTTP POST /api/chat with JSON body
[ Controller: ChatController.java ]
                │
                ▼ (2) Calls processAndSaveMessage()
[ Service: ChatService.java ]
                │
                ▼ (3) Generates bot response & creates ChatMessage entity
[ Repository: ChatMessageRepository.java ]
                │
                ▼ (4) Calls repository.save(chatMessage)
[ JPA / Hibernate ]
                │
                ▼ (5) Generates SQL: INSERT INTO chat_messages (...)
[ Database: H2 (chatbotdb.mv.db) ]
```

1. **Frontend:** The customer types a message. JavaScript sends a `fetch('/api/chat')` POST request.
2. **Controller:** The `ChatController` receives the JSON, validates that it is not blank, and hands it to the `ChatService`.
3. **Service:** The `ChatService` determines what the user wants (e.g., return a product), picks the right answer, and packages both into a `ChatMessage` entity object.
4. **Repository:** The `ChatMessageRepository` receives the entity and calls `.save()`.
5. **JPA/Hibernate:** Hibernate converts the Java object into an SQL `INSERT` statement behind the scenes.
6. **Database:** H2 stores the row on disk in `./data/chatbotdb.mv.db`.
7. **Response:** The saved record is returned as JSON to the frontend, which creates a neat chat bubble on the screen.

---

## 📚 Frequently Asked Viva Questions & Answers

### Part 1: General & Project Concept

#### Q1: What is your project and what problem does it solve?
**Answer:** It is a web-based customer support chatbot application built on Spring Boot and JPA. It automates first-line customer service by answering frequent customer questions (tracking orders, returns, refunds, payment failures) instantly, reducing workload for human support staff.

#### Q2: Why did you choose this project?
**Answer:** It demonstrates the complete end-to-end software development lifecycle: creating a responsive frontend, designing REST APIs in Spring Boot, applying clean layered architecture, and using ORM (JPA/Hibernate) for database persistence.

#### Q3: What are the main features of the application?
**Answer:**
1. Real-time customer support conversation UI.
2. 12+ customer support intent categories (Order, Return, Refund, Payment, etc.).
3. Persistent chat storage using JPA and H2 database.
4. Automatic chat history retrieval on reload.
5. Graceful fallback for unknown queries.
6. Ability to clear chat history from both UI and database.

---

### Part 2: Spring Boot

#### Q4: What is Spring Boot?
**Answer:** Spring Boot is an open-source Java framework built on top of the Spring framework. It simplifies building production-ready applications by providing **starter dependencies**, **auto-configuration**, and an **embedded server** (like Tomcat), removing the need for complex XML configuration.

#### Q5: Why did you use Spring Boot instead of plain Spring MVC or Servlets?
**Answer:**
- **No complex configuration:** Spring Boot auto-configures Spring Web, JPA, and Datasources automatically.
- **Embedded Server:** It comes with embedded Tomcat, so we can run the app as a standard Java application (`main()` method) without configuring external Tomcat servers.
- **Starter Dependencies:** Adding `spring-boot-starter-web` and `spring-boot-starter-data-jpa` imports all necessary libraries in one line.

#### Q6: What is a REST API?
**Answer:** REST stands for Representational State Transfer. A REST API is an architectural style where clients and servers exchange data over HTTP using standard methods (`GET` to fetch, `POST` to create, `PUT` to update, `DELETE` to remove), typically transferring data in JSON format.

#### Q7: What is the role of `@RestController`?
**Answer:** `@RestController` is a convenience annotation combining `@Controller` and `@ResponseBody`. It marks a class as a request handler and tells Spring to automatically serialize return objects (like our `ChatMessage`) directly into JSON in the HTTP response body.

#### Q8: What is Dependency Injection (DI) and Inversion of Control (IoC)?
**Answer:** 
- **IoC:** Instead of our code creating objects with `new ChatService()`, the Spring IoC container manages the lifecycle of objects (called Beans).
- **DI:** The Spring framework "injects" required dependencies into classes where needed. In our project, `@Autowired` injects `ChatMessageRepository` into `ChatService`, and `ChatService` into `ChatController`. This makes classes loosely coupled and easy to test.

---

### Part 3: JPA & Hibernate

#### Q9: What is JPA?
**Answer:** JPA stands for **Java Persistence API** (now Jakarta Persistence). It is a standard Java specification for Object-Relational Mapping (ORM). It defines how Java objects (Entities) should be mapped to database tables.

#### Q10: What is Hibernate?
**Answer:** While JPA is a *specification* (a set of interfaces and rules), **Hibernate** is the *actual implementation* (the ORM provider) that implements the JPA standard and executes the underlying SQL queries.

#### Q11: What is an Entity in JPA?
**Answer:** An Entity is a lightweight Java domain class whose instances represent rows in a database table. In our project, `ChatMessage` is an entity representing rows in the `chat_messages` table.

#### Q12: What do `@Entity`, `@Id`, and `@GeneratedValue` do?
**Answer:**
- `@Entity`: Tells JPA/Hibernate that this Java class should be mapped to a relational database table.
- `@Id`: Designates the field that acts as the Primary Key for the table.
- `@GeneratedValue(strategy = GenerationType.IDENTITY)`: Tells the database to automatically generate and increment the primary key value (1, 2, 3...) upon insertion.

#### Q13: What is `JpaRepository`?
**Answer:** `JpaRepository` is an interface provided by Spring Data JPA. When our `ChatMessageRepository` extends it, Spring Data JPA automatically generates CRUD implementations (`save`, `findAll`, `findById`, `delete`, etc.) in memory at runtime. We don't have to write a single line of SQL or JDBC code.

#### Q14: How does `findAllByOrderByTimestampAsc()` work without an implementation?
**Answer:** Spring Data JPA uses **Query Creation from Method Names**. It parses the method name `findAllByOrderByTimestampAsc` and automatically derives the SQL:
`SELECT * FROM chat_messages ORDER BY created_at ASC`.

---

### Part 4: Database & H2

#### Q15: Why did you choose H2 Database?
**Answer:**
- **Zero-installation:** H2 is written entirely in Java and is embedded in the application. Examiners do not need to install MySQL, PostgreSQL, or Oracle to run the project.
- **File persistence:** By configuring `jdbc:h2:file:./data/chatbotdb`, all chat records are saved on disk, so conversations persist across server restarts.
- **Built-in Web Console:** H2 provides a graphical browser console at `http://localhost:8080/h2-console` to view and query tables during the presentation.

#### Q16: Could we switch this to MySQL or PostgreSQL?
**Answer:** Yes, easily! Because we use JPA and Hibernate, our code is database-agnostic. We would only need to swap the H2 Maven dependency with `mysql-connector-j` and update the connection URL and credentials in `application.properties`. No Java code changes would be needed.

---

### Part 5: Chatbot & AI Logic

#### Q17: Is this chatbot using Machine Learning or an external AI model like ChatGPT?
**Answer:** No. This chatbot is a **rule-based, intent-classification conversational agent**. It does not use external generative AI APIs (such as OpenAI or Google Gemini) or heavy ML models.

#### Q18: Why did you choose a rule-based approach over an external AI API?
**Answer:**
1. **Academic honesty and simplicity:** It is fully understandable and explainable in a viva.
2. **Reliability:** It works 100% offline, requires no secret paid API keys, and has zero latency or API rate-limit failures.
3. **Domain accuracy:** In customer support, deterministic, pre-approved business answers (e.g. strict 7-day return policy) are often preferred over hallucinations from generative models.

#### Q19: What happens when the user asks an unsupported question?
**Answer:** If the normalized query does not contain keywords from any known intent, the `ChatService` triggers the fallback branch:
> *"I'm sorry, I couldn't understand your question. Please contact customer support at support@example.com or try asking about orders, returns, refunds, payments, or delivery."*

---

## 🔟 Top 10 Concepts You Must Understand for Viva

1. **Layered Architecture:** Clear separation of concerns between Controller, Service, and Repository.
2. **REST Principles:** Using HTTP POST for submitting messages and HTTP GET for loading history.
3. **Spring Boot Auto-configuration:** How Spring Boot automatically sets up Tomcat, JPA, and DataSource without XML files.
4. **Dependency Injection:** `@Autowired` providing repository to service and service to controller.
5. **JPA Entity Mapping:** `@Entity`, `@Id`, `@GeneratedValue`, and `@Column` annotations.
6. **Spring Data JPA Repositories:** Why extending `JpaRepository` eliminates manual SQL/JDBC.
7. **H2 File Persistence:** Difference between in-memory H2 (`jdbc:h2:mem:...`) and file-based H2 (`jdbc:h2:file:...`).
8. **Intent Recognition:** How text normalization and keyword checking create an AI-like chatbot experience.
9. **JSON Serialization:** How Jackson library automatically converts Java objects to JSON and vice-versa.
10. **Asynchronous Frontend Communication:** Using JavaScript `fetch()` API to talk to REST endpoints without reloading the browser page.
