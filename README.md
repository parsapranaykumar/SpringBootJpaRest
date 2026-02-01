# SpringBootDataJpaRest

## 📌 Overview
This is a Spring Boot REST API built using Spring Data JPA to perform CRUD operations on a database.
The project follows a layered architecture: Controller → Service → Repository → Database.

This is not a UI project. It exposes REST endpoints meant to be consumed by tools like Postman, curl, or a frontend application.

## 🛠️ Tech Stack
- Java (JDK 8+ / 11+)
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven
- Database: MySQL / H2

## 📂 Project Structure
SpringBootDataJpaRest
├── src/main/java
│   └── com.demo
│       ├── controller
│       ├── service
│       ├── repository
│       ├── model
│       └── SpringBootApplication.java
├── src/main/resources
│   └── application.properties
├── pom.xml
└── README.md

## ▶️ How to Run
mvn spring-boot:run

## 👤 Author
Pranay Kumar
