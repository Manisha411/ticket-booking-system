# Ticket Booking System – Microservices Architecture

An end-to-end **Ticket Booking System** built using **Spring Boot microservices**, **PostgreSQL**, **Kafka**, and **Docker**.  
This project demonstrates **real-world backend system design** using **synchronous + asynchronous communication**, **database-per-service**, and **event-driven architecture**.

---

## High-Level Overview

The system allows users to book shows, reserve seats, and complete payments using independent microservices.

| Service | Responsibility | Port | Database |
|------|---------------|------|---------|
| **Booking Service** | Create & confirm bookings | 8082 | bookingdb |
| **Inventory Service** | Seat reservation & confirmation | 8081 | inventorydb |
| **Payment Service** | Handle payments | 8083 | paymentdb |

- Booking → Inventory communication is **synchronous (REST)**
- Booking → Payment communication is **asynchronous (Kafka)**
- Each service owns its **own database**

---

## Architecture Diagram

### Block Diagram

       ┌───────────────┐
       │     Client    │
       │ (Web / Mobile)│
       └───────┬───────┘
               │
               ▼
    ┌─────────────────────┐
    │   Booking Service   │  (8082)
    │─────────────────────│
    │ - Create booking    │
    │ - Confirm booking   │
    │ - Owns bookingdb    │
    └─────────┬───────────┘
              │ REST (sync)
              ▼
    ┌─────────────────────┐
    │  Inventory Service  │  (8081)
    │─────────────────────│
    │ - Reserve seats     │
    │ - Confirm seats     │
    │ - Owns inventorydb  │
    └─────────┬───────────┘
              │
              │ Kafka Event (async)
              ▼
    ┌─────────────────────┐
    │   Kafka Broker      │
    │ Topic: booking-     │
    │ confirmed           │
    └─────────┬───────────┘
              │
              ▼
    ┌─────────────────────┐
    │   Payment Service   │  (8083)
    │─────────────────────│
    │ - Create payment    │
    │ - Mark success/fail │
    │ - Owns paymentdb    │
    └─────────────────────┘


### Visual Reference

::contentReference[oaicite:0]{index=0}


---

## Why This Design?

- **Inventory is synchronous** → seat availability must be validated immediately
- **Payment is asynchronous** → payments can be slow or fail and should not block booking
- **Kafka** enables loose coupling and fault isolation
- **Database-per-service** avoids tight coupling and enables independent scaling

---

## Technology Stack

### Backend
- Java 17
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA (Hibernate)

### Messaging
- Apache Kafka

### Database
- PostgreSQL

### Infrastructure
- Docker
- Docker Compose

---

## Project Structure





Each service is an independent Spring Boot application.

---

## How to Run the Project

### Prerequisites
- Java 17
- Maven
- Docker & Docker Compose
- Git

---

### Start Infrastructure (Kafka + Postgres)

From the project root:

```bash
docker compose up -d
docker ps

### Create Databases
docker exec -it tbs-postgres psql -U tbs -d postgres
CREATE DATABASE bookingdb;
CREATE DATABASE inventorydb;
CREATE DATABASE paymentdb;
\q

### Run Services
cd services/inventory-service
mvn spring-boot:run

cd services/booking-service
mvn spring-boot:run

cd services/payment-service
mvn spring-boot:run

### API Testing 
1. Create Booking 
curl -X POST "http://localhost:8082/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{
    "showId": 1,
    "userId": "manisha",
    "seatCount": 2,
    "seatIds": [101,102]
  }'

2. Confirm Booking

curl -X POST "http://localhost:8082/api/bookings/confirm" \
  -H "Content-Type: application/json" \
  -d '{
    "bookingId": "BOOKING_ID_FROM_PREVIOUS_RESPONSE"
  }'

3. Create Payment
curl -X POST "http://localhost:8083/api/payments" \
  -H "Content-Type: application/json" \
  -d '{
    "bookingId": "book-123",
    "amountCents": 2000
  }'

### Verify Data in Database
docker exec -it tbs-postgres psql -U tbs -d bookingdb \
  -c "select booking_id, status, seat_count from bookings;"
docker exec -it tbs-postgres psql -U tbs -d paymentdb \
  -c "select payment_id, booking_id, amount_cents, status from payments;"
