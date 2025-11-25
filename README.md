# AI-Chatbot-Using-Java
A modern Java AI chatbot with a responsive Swing GUI (dark/light mode), real-time Gemini 2.5-Flash API chat via multithreading, and instant answers. All chats auto-save to MySQL with JDBC. Clean OOP separates GUI and DB logic for maintainability.


# 🤖 Smart AI Chatbot with Database Integration

A robust Java Desktop Application that integrates **Swing GUI**, **Google Gemini AI API**, and **MySQL Database** for persistent chat storage.

---

## 🚀 Features
- **Object-Oriented Design** (GUI, Service, Database layers separated)
- **MySQL Integration with JDBC**
- **Multithreading** for responsive UI
- **Extensible architecture** (can plug in real AI API)

---

## 🛠 Requirements
- Java JDK 8+
- MySQL Server
- JAR Libraries:
  - mysql-connector-j-8.3.0.jar
  - json-20240303.jar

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
```

### Run:
```
java -cp ".;lib/*;src" chatbot.Main
```

---

## 📄 Class Overview

### **ChatWindow.java**
- Handles UI (Swing)
- Sends/receives messages
- Uses background threads

### **DBManager.java**
- Manages MySQL connection
- Saves chat logs using JDBC

### **ChatService.java**
- Generates AI responses (mock or real API)

### **Main.java**
- Entry point launching the application

---

## 🖼 Future Enhancements
- Real Gemini API integration
- Export chat history
- Better UI with JavaFX
- User authentication
- Dark mode support

---

## 🎯 Summary
This project demonstrates key Java concepts required in Review 1:  
✔ Swing GUI  
✔ JDBC Database persistence  
✔ Threads  
✔ Modular OOP Design  

