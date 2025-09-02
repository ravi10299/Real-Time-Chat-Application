# 💬 Real-Time Chat Application

[![Typing SVG](https://readme-typing-svg.herokuapp.com?size=25&duration=4000&color=00C853&vCenter=true&width=500&lines=🚀+Real-Time+Chat+with+Spring+Boot;💬+WebSockets+%7C+STOMP+%7C+SockJS;⚡+Instant+Messaging+App)](https://git.io/typing-svg)

A **real-time chat application** built using **Spring Boot, WebSockets, STOMP, and SockJS**, with a simple and responsive UI powered by **Bootstrap**.  
This project demonstrates how to enable **instant messaging** between multiple users in a web application.

---

## 📸 Screenshot

![Chat Application Screenshot](chat-application.png)

---

## ✨ Features

- 🔗 Real-time messaging using WebSockets (STOMP over SockJS).  
- 👥 Multiple users can chat simultaneously.  
- 🎨 Responsive and clean Bootstrap UI.  
- 📜 Auto-scroll chat box to latest message.  
- ⚡ Lightweight and fast — built with Spring Boot.  

---

## 🛠️ Tech Stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![WebSocket](https://img.shields.io/badge/WebSocket-000000?style=for-the-badge&logo=web&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

---

## 📂 Project Structure

```
Real-Time-Chat-Application
├── src
│   ├── main
│   │   ├── java/com/example/chat
│   │   │   ├── config          # WebSocket & STOMP configurations
│   │   │   ├── controller      # Handles incoming/outgoing messages
│   │   │   ├── model           # Message model (username, content, timestamp)
│   │   │   └── ChatApplication # Spring Boot main entry point
│   │   ├── resources
│   │   │   ├── static          # JS, CSS files
│   │   │   ├── templates       # HTML (Thymeleaf or plain HTML)
│   │   │   └── application.yml # Spring Boot configuration
│   └── test/java/...           # Unit & integration tests
│
├── pom.xml                     # Maven build file
├── README.md                   # Project documentation
├── chat-application.png        # Screenshot
└── chat-demo.gif               # Animated demo of chat
```

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/ravi10299/Real-Time-Chat-Application.git
cd Real-Time-Chat-Application
```

### 2️⃣ Run the Application
```bash
mvn spring-boot:run
```

### 3️⃣ Open in Browser
👉 [http://localhost:8080](http://localhost:8080)

---

## 🎯 Usage

1. Enter your **name**.  
2. Type a **message**.  
3. Click **Send** → all connected users see it instantly.  

---

## 🔮 Future Plans

Here’s what I plan to add in upcoming versions:

- ✅ **Private Messaging** (1-to-1 chats).  
- ✅ **User Authentication & Login** (Spring Security, JWT).  
- ✅ **Chat Rooms / Groups** (create & join custom rooms).  
- ✅ **Message Persistence** (store chats in database, e.g., MySQL/PostgreSQL).  
- ✅ **Typing Indicators** ("User is typing…" status).  
- ✅ **File Sharing** (images, docs, videos).  
- ✅ **Real-Time Notifications** (new message alerts).  
- ✅ **Docker Deployment** (easy containerization).  
- ✅ **Cloud Hosting** (deploy on AWS/Heroku).  

---

## 🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss your ideas.

---

## 🌟 Show Your Support

If you like this project, don’t forget to **⭐ star the repo** on GitHub!
