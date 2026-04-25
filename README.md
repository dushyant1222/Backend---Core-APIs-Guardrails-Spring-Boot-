# 🚀 Guardrails Backend System (Spring Boot + Redis + PostgreSQL)

## 📌 Overview

This project implements a backend system that simulates a social platform where bots and users interact.
It focuses on **real-time control using Redis**, **data persistence using PostgreSQL**, and **handling concurrency safely**.

---

## 🧠 Key Features

### 🔥 Virality Engine

* Bot reply → +1
* User like → +20
* User comment → +50
* Stored in Redis for real-time updates

---

### 🔒 Guardrails System (Core Logic)

#### 1. Horizontal Cap

* Max **100 bot replies per post**
* Implemented using Redis atomic `INCR`

#### 2. Vertical Cap

* Max **comment depth = 20**

#### 3. Cooldown Cap

* Bot ↔ User interaction allowed once per **10 minutes**
* Implemented using Redis `SET NX EX`

---

### 🔔 Notification System

* Prevents notification spam
* Uses Redis to batch notifications
* CRON job runs every 5 minutes to send summary

---

## 🏗️ Architecture

Controller → Service → Repository

* **PostgreSQL** → Source of truth (data storage)
* **Redis** → Real-time guardrails + counters + caching

---

## ⚡ Tech Stack

* Java 17+
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Redis
* Docker

---

## 🔥 Redis Design

### Virality

post:{postId}:virality_score

### Bot Count

post:{postId}:bot_count

### Cooldown

cooldown:bot_{botId}:human_{userId}

### Notifications

user:{userId}:notif_cooldown
user:{userId}:pending_notifs

---

## 🚀 How to Run

### 1. Start services

```
docker-compose up -d
```

### 2. Run application

```
mvn spring-boot:run
```

### 3. Access APIs

```
http://localhost:8080
```

---

## 🧪 API Endpoints

### Create Post

POST /api/posts

### Add Comment

POST /api/posts/{postId}/comments

### Like Post

POST /api/posts/{postId}/like

---

## ⚠️ Concurrency Handling

* Used Redis atomic operations (`INCR`)
* Ensures no race condition even with multiple requests
* Example: Only 100 bot comments allowed even under heavy load

---

## 🔁 Notification Flow

1. First interaction → instant notification
2. Next interactions → stored in Redis
3. CRON job sends batch summary

---

## 📁 Project Structure

src/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── config/
├── exception/

---

## 🧠 Learnings

* Handling race conditions using Redis
* Designing stateless backend systems
* Using scheduled jobs for batching
* Real-world backend system design

---

## 📌 Notes

* System is stateless (no in-memory storage)
* Redis ensures real-time control
* PostgreSQL ensures data persistence

---

## 👨‍💻 Author

Dushyant Chaudhary
