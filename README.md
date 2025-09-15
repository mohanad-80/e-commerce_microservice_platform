# E-Commerce Microservices Platform

A beginner-friendly e-commerce platform built with a modern microservices architecture using Java Spring Boot, .NET, Angular, and Docker. The system demonstrates core e-commerce flows: product browsing, cart management, order placement, and payment, with a modular, scalable backend and a clean Angular frontend.

---

## Features

- Product catalog: browse and view product details
- Add products to cart with quantity selection
- Cart expiration and persistence logic (Redis)
- Place orders from cart
- Payment processing for orders
- Modular microservices: Product, Order, Cart, Payment
- API Gateway for unified access and routing
- Angular frontend with modern UI
- Dockerized infrastructure for easy setup

---

## Tech Stack

- **Frontend:** Angular 18
- **API Gateway:** Spring Boot
- **Microservices:**
  - Product Service: Java Spring Boot, MySQL
  - Order Service: Java Spring Boot, PostgreSQL
  - Cart Service: .NET, Redis
  - Payment Service: .NET, MySQL
- **Databases:** MySQL, PostgreSQL, Redis
- **Containerization:** Docker, Docker Compose

---

## 📂 Directory Structure

```
e-commerce_app/
├── backend/
│   ├── dotnet-services/
│   │   ├── cart-service/
│   │   └── payment-service/
│   └── java-services/
│       ├── api-gateway/
│       ├── discovery-service/
│       ├── order-service/
│       └── product-service/
└── frontend/
    └── ecommerce-ui/
```

---

## System Architecture

```mermaid
flowchart TD
  User["🧑 User (Browser)"]
  Frontend["Angular Frontend"]
  APIGW["API Gateway (Spring Boot)"]
  Product["Product Service (Spring Boot, MySQL)"]
  Order["Order Service (Spring Boot, PostgreSQL)"]
  Cart["Cart Service (.NET, Redis)"]
  Payment["Payment Service (.NET, MySQL)"]

  User --> Frontend
  Frontend --> APIGW
  APIGW --> Product
  APIGW --> Order
  APIGW --> Cart
  APIGW --> Payment
```

---

## Installation & Setup

### Prerequisites

- [Node.js & npm](https://nodejs.org/)
- [Angular CLI](https://angular.dev/tools/cli)
- [Docker & Docker Compose](https://docs.docker.com/compose/)
- Java 17+
- .NET 9.0 SDK

### 1. Clone the repository

```sh
git clone <repo-url>
cd e-commerce_app
```

### 2. Start Infrastructure (Databases, Redis, etc.)

```sh
# Start all databases and infrastructure
# (from backend/dotnet-services/cart-service, payment-service, and java-services/product-service)
docker compose up -d
```

### 3. Start Backend Services

#### Java Services (API Gateway, Discovery, Product, Order)

```sh
# In each java service directory:
cd backend/java-services/<service-name>
./mvnw spring-boot:run
```

#### .NET Services (Cart, Payment)

```sh
# In each dotnet service directory:
cd backend/dotnet-services/<service-name>
dotnet run
```

### 4. Start Frontend

```sh
cd frontend/ecommerce-ui
npm install
npm start
```

---

## How to Run (Development & Production)

- **Development:** Use the above steps. All services run locally, and the frontend is served on [http://localhost:4200](http://localhost:4200).
- **Production:**
  - Build Docker images for each service and use Docker Compose to orchestrate.
  - Configure environment variables and secrets as needed.

---

## API Usage Examples

### Product Service

- `GET /api/product` — List all products
- `POST /api/product` — Add a new product

### Cart Service

- `POST /api/cart?userId=1&productId=2&quantity=3` — Add to cart
- `GET /api/cart?userId=1` — Get cart for user

### Order Service

- `POST /api/order` — Place order
- `GET /api/order/{id}` — Get order by ID

### Payment Service

- `POST /api/payment` — Pay for an order

---

## UI Screenshots

### Home Page

![Home Page](./screenshots/home-page.png)

### Add to Cart

![Add to Cart](./screenshots/add-to-cart.png)

### Place Order

![Place Order](./screenshots/place-order.png)

### Pay for Order

![Pay for Order](./screenshots/pay-for-order.png)

---

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

---
