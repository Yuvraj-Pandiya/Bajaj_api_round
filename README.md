# BFHL API — Acropolis Campus Hiring (May 2026)

REST API built with **Spring Boot 3 + Java 17** for the Bajaj Finserv Health campus hiring challenge.

| Field | Value |
|-------|-------|
| **Full Name** | Yuvraj Pandiya |
| **User ID** | `yuvraj_pandiya_05022005` |
| **Email** | yuvrajpandiya231280@acropolis.in |
| **Roll Number** | 0827AL231155 |

---

## API Endpoint

**POST** `/bfhl`

### Request

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

### Response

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

---

## Build & Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Build
```bash
mvn clean package -DskipTests
```

### Run Locally
```bash
java -jar target/*.jar
```

The server starts on **http://localhost:8080**.

### Test with curl
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data":["a","1","334","4","R","$"]}'
```

### Run Tests
```bash
mvn test
```

---

## Deploy on Render

1. Push this repo to GitHub.
2. Create a new **Web Service** on [Render](https://render.com).
3. Connect your GitHub repository.
4. Set the following:
   - **Build Command:** `mvn clean package -DskipTests`
   - **Start Command:** `java -jar target/*.jar`
   - **Environment:** Java 17
5. Deploy. Your API will be live at `https://<your-app>.onrender.com/bfhl`.

---

## Project Structure

```
src/main/java/com/bfhl/
├── BfhlApplication.java              # Spring Boot entry point
├── controller/BfhlController.java    # POST /bfhl endpoint
├── dto/BfhlRequest.java              # Request DTO
├── dto/BfhlResponse.java             # Response DTO with @JsonProperty
├── exception/GlobalExceptionHandler  # @RestControllerAdvice error handler
├── service/BfhlService.java          # Service interface
└── service/impl/BfhlServiceImpl.java # Core processing logic
```

---

## Docker

```bash
# Build the JAR first
mvn clean package -DskipTests

# Build Docker image
docker build -t bfhl-api .

# Run container
docker run -p 8080:8080 bfhl-api
```
