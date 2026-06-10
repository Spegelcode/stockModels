# Stock Models API

## Overview

Stock Models API is a Spring Boot REST application that retrieves stock market data from the Finnhub API, performs a basic analysis, and stores analysis results in memory during runtime.

The project demonstrates:

* REST API development with Spring Boot
* Layered architecture (Controller, Service, Repository)
* DTOs and input validation
* In-memory data storage
* Exception handling with ControllerAdvice
* Spring Security
* JWT authentication and authorization
* Role-based access control (RBAC)
* External API integration

## Architecture

The application follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
External API (Finnhub)
```

### Components

#### Controllers

* AuthController
* StockController

#### Services

* StockAnalysisService
* FinnhubService

#### Repository

* AnalysisRepository

#### Security

* SecurityConfig
* JwtService
* JwtFilter

#### Exception Handling

* GlobalExceptionHandler
* AnalysisNotFoundException

---

## Authentication

The API uses JWT (JSON Web Token) authentication.

### Login

```http
POST /login
```

Request:

```json
{
  "username": "admin",
  "password": "admin"
}
```

or

```json
{
  "username": "user",
  "password": "password"
}
```

Response:

```json
{
  "token": "JWT_TOKEN"
}
```

The returned token must be included in subsequent requests:

```http
Authorization: Bearer JWT_TOKEN
```

---

## Roles

### USER

Can:

* Analyze stocks
* View stock data

Cannot:

* Access analysis history
* Delete analyses

### ADMIN

Can:

* Analyze stocks
* View stock data
* View analysis history
* Retrieve analyses by ID
* Delete analyses

---

## API Endpoints

### Get Stock Data

```http
GET /api/stocks/{symbol}
```

Example:

```http
GET /api/stocks/AAPL
```

---

### Analyze Stock

```http
POST /api/stocks/analyze
```

Request:

```json
{
  "symbol": "TSLA"
}
```

Response:

```json
{
  "symbol": "TSLA",
  "currentPrice": 408.95,
  "previousClose": 391.00,
  "priceChange": 17.95,
  "percentChange": 4.59,
  "recommendation": "BUY",
  "id": 1
}
```

---

### Get Analysis History (ADMIN)

```http
GET /api/stocks/history
```

---

### Get Analysis By ID (ADMIN)

```http
GET /api/stocks/history/{id}
```

---

### Delete Analysis (ADMIN)

```http
DELETE /api/stocks/history/{id}
```

---

## Validation

The API validates incoming requests using Bean Validation.

Rules:

* Symbol cannot be empty
* Symbol must contain 1–5 uppercase letters

Example invalid request:

```json
{
  "symbol": ""
}
```

Example response:

```json
{
  "timestamp": "2026-06-10T10:00:00",
  "status": 400,
  "message": "Symbol cannot be empty"
}
```

---

## Error Handling

The application uses custom exception handling through GlobalExceptionHandler.

Example:

```json
{
  "timestamp": "2026-06-10T10:00:00",
  "status": 404,
  "message": "Analysis with id 999 not found"
}
```

---

## Data Storage

Analysis results are stored in memory using a ConcurrentHashMap.

Data is not persisted and will be lost when the application is restarted.

---

## External API

Stock market data is retrieved from:

* Finnhub API

The API key is configured through:

```properties
finnhub.api.key=YOUR_API_KEY
```

---

## Technologies

* Java 17
* Spring Boot
* Spring Web
* Spring Security
* JWT (jjwt)
* Bean Validation
* Maven
* Finnhub API

---

## Running the Application

1. Clone the repository

```bash
git clone 
```

2. Configure the API key

## Finnhub Configuration

This project requires a Finnhub API key.

Create or edit:

src/main/resources/application.properties

Add:

finnhub.api.key=YOUR_API_KEY

3. Start the application

```bash
mvn spring-boot:run
```

4. Access the API

```text
http://localhost:8080
```
