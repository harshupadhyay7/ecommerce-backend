# E-Commerce Backend — Microservices (Spring Boot)

A modular e-commerce backend built with Java Spring Boot, following a microservices-style architecture. Each service runs independently on its own port and communicates via REST APIs.

---

## Architecture

```
ecommerce-backend/
├── user-service/       → Port 8081
├── product-service/    → Port 8082
└── order-service/      → Port 8083
```

Each service has its own:
- Spring Boot application
- H2 in-memory database
- REST API layer
- Service and Repository layer

The **Order Service** communicates with **Product Service** via REST (RestTemplate) to validate stock before placing an order.

---

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 In-Memory Database
- Maven
- REST APIs

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Step 1 — Run User Service
```bash
cd user-service
mvn spring-boot:run
```
Runs on: `http://localhost:8081`

### Step 2 — Run Product Service
```bash
cd product-service
mvn spring-boot:run
```
Runs on: `http://localhost:8082`

### Step 3 — Run Order Service
```bash
cd order-service
mvn spring-boot:run
```
Runs on: `http://localhost:8083`

> Open 3 separate terminals for all 3 services.

---

## API Reference

### User Service (port 8081)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | Login with email & password |
| GET | `/api/users/{id}` | Get user by ID |

**Register:**
```json
POST /api/users/register
{
  "name": "Harsh",
  "email": "harsh@example.com",
  "password": "1234"
}
```

**Login:**
```json
POST /api/users/login
{
  "email": "harsh@example.com",
  "password": "1234"
}
```

---

### Product Service (port 8082)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

**Add Product:**
```json
POST /api/products
{
  "name": "iPhone 15",
  "description": "Apple smartphone",
  "price": 79999,
  "stock": 50
}
```

---

### Order Service (port 8083)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Place an order |
| GET | `/api/orders/user/{userId}` | Get orders by user |
| GET | `/api/orders/{id}` | Get order by ID |

**Place Order:**
```json
POST /api/orders
{
  "userId": 1,
  "productId": 1,
  "quantity": 2
}
```

When an order is placed, Order Service calls Product Service to:
1. Verify the product exists
2. Check and reduce stock
3. Calculate total price automatically

---

## H2 Console (in-browser DB viewer)

| Service | URL |
|---------|-----|
| User DB | http://localhost:8081/h2-console |
| Product DB | http://localhost:8082/h2-console |
| Order DB | http://localhost:8083/h2-console |

JDBC URL: `jdbc:h2:mem:userdb` (or `productdb` / `orderdb`)

---

## Key Design Decisions

- **No Docker/Kafka** — kept simple and runnable locally
- **H2 in-memory** — no DB setup needed, data resets on restart
- **Inter-service REST call** — Order Service calls Product Service to reduce stock, demonstrating microservice communication
- **Modular structure** — each service is fully independent and deployable separately
