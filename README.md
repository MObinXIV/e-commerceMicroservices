# E-Commerce Microservices

A full microservices e-commerce backend built with **Spring Boot 3.5**, **Spring Cloud**, **Kafka**, **PostgreSQL**, and **MongoDB**.

---

## Architecture

```
                        ┌─────────────────────────────────────────────────┐
                        │              CLIENT (Postman / Browser)          │
                        └─────────────────────┬───────────────────────────┘
                                              │
                                              ▼
                        ┌─────────────────────────────────────────────────┐
                        │           API GATEWAY  :8222                    │
                        │      (Spring Cloud Gateway + Eureka LB)         │
                        └──┬──────────┬──────────┬──────────┬─────────────┘
                           │          │          │          │
              ┌────────────▼─┐  ┌─────▼──────┐ ┌▼──────────┐ ┌▼────────────┐
              │  CUSTOMER    │  │  PRODUCT   │ │   ORDER   │ │  PAYMENT    │
              │  :8090       │  │  :8050     │ │   :8070   │ │  :8060      │
              │  MongoDB     │  │  PostgreSQL│ │ PostgreSQL│ │  PostgreSQL │
              └──────────────┘  └────────────┘ └─────┬─────┘ └──────┬──────┘
                                                      │              │
                                                      │  Feign calls │
                                                      ▼              ▼
                                              ┌───────────────────────────┐
                                              │        KAFKA              │
                                              │  order-topic              │
                                              │  payment-topic            │
                                              └──────────────┬────────────┘
                                                             │
                                                             ▼
                                              ┌─────────────────────────────┐
                                              │     NOTIFICATION  :8040     │
                                              │     MongoDB + MailDev       │
                                              │   Sends confirmation emails │
                                              └─────────────────────────────┘

         ┌─────────────────────┐        ┌──────────────────────┐
         │  CONFIG SERVER :8888│        │  EUREKA (Discovery)  │
         │  Serves config to   │        │  :8761               │
         │  all services       │        │  Service registry    │
         └─────────────────────┘        └──────────────────────┘
```

---

## Service Communication Flow

### Create Order flow (the main flow)
```
POST /api/v1/orders
      │
      ├─► Customer Service   (Feign)  → validate customer exists
      │
      ├─► Product Service    (REST)   → purchase/reserve products
      │
      ├─► Save Order         (JPA)    → PostgreSQL order DB
      │
      ├─► Save Order Lines   (JPA)    → PostgreSQL order DB
      │
      ├─► Payment Service    (Feign)  → process payment → PostgreSQL payment DB
      │                                       │
      │                                       └─► Kafka payment-topic ──► Notification Service
      │                                                                          │
      ├─► Kafka order-topic ──────────────────────────────────────────► Notification Service
      │                                                                          │
      └─► Return order ID                                               Send email via MailDev
```

---

## Tech Stack

| Component | Technology |
|---|---|
| Services | Spring Boot 3.5.4 |
| Service discovery | Spring Cloud Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Config management | Spring Cloud Config Server |
| Messaging | Apache Kafka + Zookeeper |
| ORM | Spring Data JPA (Hibernate) |
| NoSQL | Spring Data MongoDB |
| Email | Spring Mail + MailDev |
| Templates | Thymeleaf |
| HTTP clients | OpenFeign, RestTemplate |
| Database | PostgreSQL 17, MongoDB 7 |

---

## Services & Ports

| Service | Port | Database |
|---|---|---|
| Config Server | 8888 | — |
| Eureka Discovery | 8761 | — |
| API Gateway | 8222 | — |
| Customer Service | 8090 | MongoDB |
| Product Service | 8050 | PostgreSQL |
| Order Service | 8070 | PostgreSQL |
| Payment Service | 8060 | PostgreSQL |
| Notification Service | 8040 | MongoDB |
| Kafka | 9092 | — |
| MongoDB | 27017 | — |
| PostgreSQL | 5433 | — |
| MailDev UI | 1080 | — |

---

## Running Locally

### Prerequisites
- Java 17
- Docker Desktop
- Maven

### 1. Start infrastructure
```bash
docker compose up -d postgres mongodb kafka zookeeper mail-dev
```

### 2. Create PostgreSQL databases
```bash
docker exec ms_pg_sql psql -U mohamed -c 'CREATE DATABASE "order";'
docker exec ms_pg_sql psql -U mohamed -c 'CREATE DATABASE "payment";'
docker exec ms_pg_sql psql -U mohamed -c 'CREATE DATABASE "product";'
```

### 3. Start services in order
Start each in IntelliJ or via `mvnw spring-boot:run`:
1. `config-server`
2. `discovery`
3. `gateway`
4. `customer`, `product`, `payment`, `order`, `notification` (any order)

---

## API Endpoints

All requests go through the gateway on **port 8222**.

### Customer Service
| Method | URL | Description |
|---|---|---|
| POST | `/api/v1/customers` | Create customer |
| PATCH | `/api/v1/customers` | Update customer |
| GET | `/api/v1/customers` | Get all customers |
| GET | `/api/v1/customers/{id}` | Get customer by ID |
| GET | `/api/v1/customers/exists/{id}` | Check customer exists |
| DELETE | `/api/v1/customers/{id}` | Delete customer |

### Product Service
| Method | URL | Description |
|---|---|---|
| POST | `/api/v1/products` | Create product |
| POST | `/api/v1/products/purchase` | Purchase products (internal) |
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{id}` | Get product by ID |

### Order Service
| Method | URL | Description |
|---|---|---|
| POST | `/api/v1/orders` | Create order (triggers full flow) |
| GET | `/api/v1/orders` | Get all orders |
| GET | `/api/v1/orders/{id}` | Get order by ID |
| GET | `/api/v1/order-lines/order/{id}` | Get order lines |

### Payment Service
| Method | URL | Description |
|---|---|---|
| POST | `/api/v1/payments` | Process payment (called by order service) |

---

## Monitoring & Debugging

| Tool | URL | Purpose |
|---|---|---|
| Eureka Dashboard | http://localhost:8761 | View all registered services |
| MailDev | http://localhost:1080 | View sent emails |
| Config Server | http://localhost:8888/{service}/default | View service config |

---

## Example Requests

### Create Customer
```json
POST /api/v1/customers
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "address": {
    "street": "123 Main St",
    "houseNumber": "5A",
    "zipCode": "10001"
  }
}
```

### Create Product
```json
POST /api/v1/products
{
  "name": "Laptop",
  "description": "High performance laptop",
  "availableQuantity": 50,
  "price": 1200.00,
  "categoryId": 1
}
```

### Create Order
```json
POST /api/v1/orders
{
  "reference": "ORD-2024-001",
  "amount": 1200.00,
  "paymentMethod": "CREDIT_CARD",
  "customerId": "<customer-id-from-create>",
  "products": [
    {
      "productId": 1,
      "quantity": 1
    }
  ]
}
```
