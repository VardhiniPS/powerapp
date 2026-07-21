# ⚡ Power Reading System

A production-ready Full Stack Smart Electricity Billing System built using **Java Spring Boot**, **React.js**, **MySQL**, **JWT Authentication**, **Docker**, and **OCR**.

The system enables electricity consumers to upload meter readings, generate bills automatically, make payments, and monitor consumption trends, while administrators can manage users, meters, bills, payments, and dashboards.

---

# Features

## Customer Features

- User Registration & Login
- JWT Authentication
- Profile Management
- Meter Assignment
- Upload Meter Reading
- OCR Reading Recognition
- Reading History
- Bill Generation
- Bill Details
- Online Payment
- Payment History
- Dashboard
- Notifications
- Monthly Consumption Graphs

---

## Admin Features

- Secure Admin Login
- User Management
- Activate/Deactivate Users
- Assign Meters
- Generate Bills
- View All Bills
- Payment Monitoring
- Dashboard Analytics
- Revenue Tracking
- Reading Monitoring

---

# Tech Stack

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication
- Maven
- REST APIs
- MySQL
- Swagger / OpenAPI
- Docker

---

## Frontend

- React.js
- Vite
- Axios
- React Router
- Context API
- CSS3
- Chart.js

---

## Database

- MySQL

---

## Tools

- Git
- GitHub
- Postman
- Docker Desktop
- IntelliJ / Spring Tool Suite
- VS Code

---

# System Architecture

```
                React Frontend
                       │
                Axios REST Calls
                       │
                Spring Boot APIs
                       │
     Spring Security + JWT Authentication
                       │
               Service Layer
                       │
              Repository Layer
                       │
                 MySQL Database
```

---

# Project Structure

```
PowerReadingSystem
│
├── src
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── dto
│   ├── jwt
│   ├── security
│   ├── config
│   ├── exception
│   └── util
│
├── power-reading-ui
│   ├── src
│   │   ├── pages
│   │   ├── components
│   │   ├── services
│   │   ├── routes
│   │   ├── context
│   │   └── layouts
│
├── Dockerfile
├── pom.xml
└── README.md
```

---

# Backend Modules

- Authentication
- User Management
- Meter Management
- Reading Management
- Billing Module
- Payment Module
- Dashboard Module
- Notification Module
- OCR Module
- Invoice Module

---

# Frontend Pages

## Authentication

- Login
- Register

## Dashboard

- User Dashboard
- Admin Dashboard

## User

- Profile
- Reading Upload
- Reading History
- Bills
- Bill Details
- Payments
- Payment History
- Notifications

## Admin

- Users
- Bills
- Payments
- Dashboard
- Meter Assignment

---

# Authentication

The project uses JWT Authentication.

```
User Login

↓

Spring Security

↓

JWT Token

↓

Authorization Header

↓

Protected APIs
```

Authorization Header

```
Authorization: Bearer <JWT_TOKEN>
```

---

# API Modules

## Authentication

```
POST /api/auth/register

POST /api/auth/login
```

---

## User

```
GET /api/users/profile

PUT /api/users/profile
```

---

## Readings

```
POST /api/readings/upload

GET /api/readings/history
```

---

## Bills

```
GET /api/bills

GET /api/bills/{id}
```

---

## Payments

```
POST /api/payments

GET /api/payments/history
```

---

## Dashboard

```
GET /api/dashboard/user

GET /api/dashboard/admin
```

---

## Admin

```
GET /api/admin/users

GET /api/admin/{id}

PUT /api/admin/{id}

DELETE /api/admin/{id}

PATCH /api/admin/{id}/status

POST /api/admin/{userId}/meter

POST /api/admin/bills/{readingId}
```

---

# Database Tables

- users
- meters
- readings
- bills
- payments
- notifications

---

# Dashboard Statistics

### Admin Dashboard

- Total Users
- Total Meters
- Total Readings
- Total Bills
- Paid Bills
- Pending Bills
- Total Revenue

---

### User Dashboard

- Current Bill
- Total Bills
- Total Payments
- Monthly Consumption
- Recent Readings

---

# OCR Module

The system supports OCR-based meter reading extraction.

Workflow

```
Upload Image

↓

OCR Engine

↓

Extract Reading

↓

Validate

↓

Save Reading

↓

Generate Bill
```

---

# Billing Flow

```
Reading Upload

↓

Reading Verification

↓

Bill Generation

↓

Payment

↓

Payment Confirmation

↓

Notification
```

---

# Running the Project

## Clone Repository

```bash
git clone https://github.com/yourusername/PowerReadingSystem.git
```

---

## Backend

```bash
cd PowerReadingSystem

mvn clean install

mvn spring-boot:run
```

Runs on

```
http://localhost:8080
```

---

## Frontend

```bash
cd power-reading-ui

npm install

npm run dev
```

Runs on

```
http://localhost:5173
```

---

# Docker

Build Image

```bash
docker build -t power-reading-system .
```

Run Container

```bash
docker run -p 8080:8080 power-reading-system
```

---

# Swagger API Documentation

```
http://localhost:8080/swagger-ui/index.html
```

---

# Testing

Backend

```bash
mvn test
```

Frontend

```bash
npm run build
```

---

# Security

- JWT Authentication
- Password Encryption (BCrypt)
- Spring Security
- Role-Based Access Control
- CORS Configuration
- Protected REST APIs

---

# Future Enhancements

- Stripe Payment Gateway
- Email Notifications
- SMS Notifications
- AWS S3 Image Storage
- Kubernetes Deployment
- CI/CD Pipeline (GitHub Actions)
- Redis Caching
- RabbitMQ / Kafka Event Processing
- Multi-Tenant Support
- Mobile Application (Android / iOS)

---

# Author

**Sai Vardhini P**

Java Full Stack Developer

Skills

- Java
- Spring Boot
- Spring Security
- React.js
- MySQL
- Docker
- JWT
- REST APIs
- Hibernate
- Maven

---

# License

This project is intended for educational, portfolio, and demonstration purposes.
