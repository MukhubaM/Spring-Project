# Spring Messaging Project

##  Overview
This project demonstrates how the **Spring Framework** can be used to build a simple messaging system.  
It covers the full lifecycle of messages, including **sending, deleting, initializing and saving**, while showcasing Spring’s core features such as dependency injection, service layers and repository integration.

---

##  Features
- **Send Messages** – Create and send new messages.
- **Delete Messages** – Remove unwanted or outdated messages.
- **Initialize Messages** – Load default/sample messages at startup.
- **Save Messages** – Persist messages to the database for future use.

---

## ⚙️ Tech Stack
- **Java (JDK 21+)**
- **Jakarta.annotation-api**
- **Spring-aop**
- **Spring-beans**
- **Spring-context**
- **Spring-core**
- **Spring-expression**
- **Spring-jcl**
- **Maven** for build management

---

## 🗂️ Project Structure
- `AppConfig.java` → REST endpoints for message operations  
- `MessageService.java` → Business logic for handling messages  
- `MessageRepository.java` → For saving the message 
- `MainApp.java` → Entity class representing a message  

---

## 🚀 Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/MukhubaM/Spring-Project.git
