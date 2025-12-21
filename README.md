
# 🤖 Smart AI Chatbot with Database Integration +  GUI + Servlet Implementation

A robust Java Desktop Application that integrates **Swing GUI**, **Google Gemini AI API**, **JDBC and Servlet** and **MySQL Database** for persistent chat storage.

A Java project that starts as a **Swing-based desktop chatbot** and extends into a **Servlet-powered web chatbot**, both backed by a **MySQL database** for persistent chat storage and ready for real AI integration.

---

## 🚀 Features
- **Object-Oriented Design** (GUI, Service, Database layers separated)
- **MySQL Integration with JDBC**
- **Multithreading** for responsive UI
- **Extensible architecture** (can plug in a real AI API)
- **Swing GUI Chat Client**
- **Servlet-Based Web Chat Interface**
- **Modular OOP Design**: clear separation of GUI, Servlet, service, and database layers
---

## 🛠 Requirements
- Java JDK 8+
- MySQL Server
- JAR Libraries:
  - mysql-connector-j-8.3.0.jar
  - json-20240303.jar
  - Recommended IDE: IntelliJ IDEA / Eclipse / NetBeans

**Libraries (place in `lib/` for desktop and `WEB-INF/lib/` for web module):**

Place the JARs inside a `lib/` folder.

---

## 🗄 Database Setup

Run these commands in MySQL:

```sql
CREATE DATABASE chatbot_db;
USE chatbot_db;
CREATE TABLE chat_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_message TEXT,
    ai_response TEXT,
    saved_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 📁 Project Structure

```
src/
  chatbot/
    Main.java
    ui/ChatWindow.java
    db/DBManager.java
    service/ChatService.java
lib/
  mysql-connector-j-8.3.0.jar
  json-20240303.jar
README.md
```

---

## ▶️ Running the Project

### Compile:
```
javac -cp ".;lib/*" src/chatbot/**/*.java

Compile and Deploy
- Build and deploy the project to **Apache Tomcat**.
- Alternatively, use an IDE like **Eclipse** or **IntelliJ IDEA** with a Tomcat server configured.

```

### Run:
```
java -cp ".;lib/*;src" chatbot.Main
```
Open your browser and go to:

---

## 📄 Class Overview

### **ChatWindow.java**
- Handles UI (Swing)
- Sends/receives messages
- Uses background threads

### **ChatServlet.java**
- Acts as the Controller.
- Handles `GET` and `POST` requests.
- Forwards requests to `ChatService` and renders the response to JSP.

### **DBManager.java**
- Manages MySQL connection
- Saves chat logs using JDBC

### **ChatServlet.java**
- Acts as the Controller.
- Handles `GET` and `POST` requests.
- Forwards requests to `ChatService` and renders the response to JSP.

### **Main.java**
- Entry point launching the application

### **JSP Pages**
- **index.jsp**: Entry page with chat interface.
- **chat.jsp**: Displays active chat and AJAX-based message updates.


---

## 🧠 How It Works

1. User sends a message through the web form.
2. `ChatServlet` receives the request and passes the input to `ChatService`.
3. `ChatService` generates a response (mock or Gemini API).
4. The message pair (user + AI response) is saved using `DBManager`.
5. Response is displayed dynamically via JSP or AJAX.

---

## 🖼 Future Enhancements

- Real **Google Gemini AI API** integration
- **User authentication** and chat history per user
- Improved **AJAX/Fetch-based UI**
- **REST API endpoints** for other platforms
- **Dark mode** and enhanced styling with Bootstrap
- **WebSocket support** for real-time chat

---

## 🎯 Summary

This version demonstrates key Java web development concepts:

✔ Servlet + JSP-based web architecture  
✔ MVC design pattern  
✔ JDBC for database persistence  
✔ Modular OOP structure  
✔ Extensible and scalable chatbot system

---

💡 **Old Swing GUI version:** The previous version of this project used a Swing-based desktop interface. This new version modernizes it into a fully web-driven experience using Servlets and JSP.

---
