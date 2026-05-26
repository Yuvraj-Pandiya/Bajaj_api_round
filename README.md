# 🏥 BFHL API — Bajaj Finserv Health

> Built for the **Acropolis Campus Hiring Challenge (May 2026)**

Hey! This is my REST API submission for the BFHL hiring round. It takes in an array of mixed data (numbers, letters, special characters) and classifies everything neatly — odd numbers, even numbers, alphabets, special chars, their sum, and a fun concatenation string.

---

## 👤 About Me

| | |
|---|---|
| **Name** | Yuvraj Pandiya |
| **User ID** | `yuvraj_pandiya_05022005` |
| **Email** | yuvrajpandiya231280@acropolis.in |
| **Roll No.** | 0827AL231155 |

---

## 🚀 The API

**`POST /bfhl`** — Send an array, get it classified.

### Sample Request
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

### Sample Response
```json
{
  "is_success": true,
  "user_id": "yuvraj_pandiya_05022005",
  "email": "yuvrajpandiya231280@acropolis.in",
  "roll_number": "0827AL231155",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

**`GET /health`** — Quick health check to see if the API is alive.

---

## 🧠 What It Does

Given an input array of strings, the API:

1. **Separates numbers** into odd and even (returned as strings)
2. **Picks out alphabets** and uppercases them
3. **Catches special characters** — anything that isn't purely a number or alphabet
4. **Sums up** all the numeric values
5. **Builds a concat string** — this one's the trickiest:
   - Collects every individual letter from alphabet strings (e.g., `"ABCD"` → `A, B, C, D`)
   - Reverses the whole list
   - Applies alternating caps (upper, lower, upper, lower…)

---

## 🛠️ Tech Stack

- **Java 17** + **Spring Boot 3**
- **Lombok** (less boilerplate)
- **JUnit 5** + **MockMvc** (5 test cases)
- **Docker** (multi-stage build)

---

## 💻 Run It Locally

### Prerequisites
- Java 17+
- Maven 3.8+

### Build
```bash
mvn clean package -DskipTests
```

### Start the server
```bash
java -jar target/bfhl-api-1.0.0.jar
```

Server starts at **http://localhost:8080**

### Try it out
```bash
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d '{"data":["a","1","334","4","R","$"]}'
```

### Run tests
```bash
mvn test
```

---

## 🐳 Docker

```bash
docker build -t bfhl-api .
docker run -p 8080:8080 bfhl-api
```

The Dockerfile uses a **multi-stage build** — Maven builds the JAR in stage 1, and stage 2 just runs it. Clean and lightweight.

---

## ☁️ Deploy on Render

1. Push this repo to GitHub
2. Go to [render.com](https://render.com) → **New Web Service**
3. Connect the GitHub repo
4. Render auto-detects the `Dockerfile` — no extra config needed!
5. Hit **Deploy** and you're live 🎉

---

## 📁 Project Structure

```
src/main/java/com/bfhl/
├── BfhlApplication.java              # Entry point
├── controller/BfhlController.java    # POST /bfhl + GET /health
├── dto/BfhlRequest.java              # Request body
├── dto/BfhlResponse.java             # Response with @JsonProperty
├── exception/GlobalExceptionHandler  # Handles errors gracefully
├── service/BfhlService.java          # Interface
└── service/impl/BfhlServiceImpl.java # All the processing logic
```

---

Made with ☕ by Yuvraj Pandiya
