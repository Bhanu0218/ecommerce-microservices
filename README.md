# Architecture

![Microservices Architecture](architecture/ecommerce-microservices-architecture.png)

# E-Commerce Microservices Platform

A production-style E-Commerce Backend built using Java, Spring Boot, Spring Cloud, Kafka, Redis, Docker, and the Grafana Observability Stack.

The project demonstrates how modern enterprise backend applications are designed using microservices, secure authentication, distributed communication, caching, resilience patterns, centralized configuration, containerization, and observability.

---

# Architecture

![Microservices Architecture](architecture/ecommerce-microservices-architecture.png)

---

# Features

- Microservices-based Architecture
- Spring Cloud API Gateway
- Eureka Service Discovery
- Spring Cloud Config Server
- Spring Security + JWT Authentication
- OpenFeign Communication
- PostgreSQL Database per Service
- Redis Cache (Cache-Aside Pattern)
- Apache Kafka Event-driven Communication
- Resilience4j
  - Circuit Breaker
  - Retry
  - Rate Limiter
- Docker & Docker Compose
- Centralized Logging
- Distributed Tracing
- Metrics Monitoring
- Environment Profiles
- Multi-stage Docker Builds

---

# Microservices

## User Service

Responsible for

- User Registration
- Login
- JWT Generation
- Role-based Authorization
- User Management

---

## Order Service

Responsible for

- Create Order
- Update Order
- Cancel Order
- Retrieve Orders
- Communicates with Item Service using OpenFeign

---

## Item Service

Responsible for

- Item CRUD
- Bulk Item Search
- Pagination
- Redis Cache Integration

---

## API Gateway

Responsible for

- JWT Validation
- Request Routing
- Client-side Load Balancing
- Rate Limiting
- Circuit Breaker
- Retry Mechanism

---

## Config Server

Provides centralized configuration for all services.

---

## Eureka Server

Provides Service Discovery for all registered microservices.

---

# Request Flow

Client

↓

API Gateway

↓

JWT Validation

↓

Load Balancer

↓

Order Service

↓

OpenFeign

↓

Item Service

↓

PostgreSQL / Redis

---

# Authentication Flow

Client

↓

User Service

↓

Spring Security

↓

JWT Generated

↓

Client receives JWT

↓

API Gateway validates JWT

↓

Request forwarded to respective service

---

# Technology Stack

## Backend

- Java 17
- Spring Boot 3
- Spring Framework
- Spring Security
- Spring Cloud
- Spring Data JPA
- Hibernate

## Databases

- PostgreSQL
- Redis

## Messaging

- Apache Kafka
- Zookeeper

## Containerization

- Docker
- Docker Compose

## Cloud Components

- Eureka Server
- Config Server
- OpenFeign

## Observability

- Spring Boot Actuator
- Micrometer
- Prometheus
- Grafana
- Loki
- Tempo
- OpenTelemetry

---

# Distributed System Patterns

- API Gateway Pattern
- Service Discovery Pattern
- Database per Service
- Cache Aside Pattern
- Event Driven Architecture
- Circuit Breaker Pattern
- Retry Pattern
- Rate Limiting
- Centralized Configuration

---

# Observability Stack

Metrics

Spring Boot Actuator

↓

Micrometer

↓

Prometheus

↓

Grafana

---

Distributed Tracing

Application

↓

OpenTelemetry

↓

Tempo

↓

Grafana

---

Centralized Logging

Application Logs

↓

Loki

↓

Grafana

---

# Dockerized Deployment

Every microservice is containerized using Multi-stage Dockerfiles.

The complete application can be started using Docker Compose.

Services included

- API Gateway
- User Service
- Order Service
- Item Service
- Config Server
- Eureka Server
- PostgreSQL
- Kafka
- Zookeeper
- Redis
- Prometheus
- Grafana
- Loki
- Tempo

---

# API Documentation

Swagger/OpenAPI documentation is available for individual microservices.

---

# Project Highlights

- Production-style backend architecture
- Secure JWT Authentication
- Microservices communication using OpenFeign
- Distributed caching using Redis
- Event-driven communication using Kafka
- Fault tolerance using Resilience4j
- Complete Dockerized deployment
- Enterprise-grade monitoring and observability
- Centralized logging and distributed tracing

---

# Future Enhancements

- Payment Service
- Notification Service
- Inventory Service
- Kubernetes Deployment
- CI/CD Pipeline
- Distributed Transactions
- Outbox Pattern
