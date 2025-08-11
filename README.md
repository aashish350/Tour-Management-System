# Tour Management System

A Spring Boot application for managing tour packages, customer bookings, and related travel services.  
This project follows a layered architecture with DTOs, services, controllers, and exception handling, making it scalable and maintainable.

---

## Features
- **CRUD Operations** for Tour Packages
- DTO-based request/response handling
- Global Exception Handling with custom error responses
- Spring Data JPA for database interactions
- Centralized configuration via `application.properties`

---

## Technologies Used
- **Java 17** (update if using a different version)
- **Spring Boot**
- **Spring Data JPA**
- **Maven**
- **MySQL** (or your chosen database)
- **Lombok** (if enabled in your code)
- **Eclipse IDE**

---

## Project Structure
src/main/java/com/lcwd/serviceRegistery/
├── config/ # Application configurations
├── controller/ # REST controllers
├── dto/ # Data Transfer Objects
├── exception/ # Global exception handlers and custom exceptions
├── model/ # Entity classes
├── repository/ # JPA repositories
├── service/ # Service interfaces
├── service/impl/ # Service implementations
└── TourApplication.java # Main application entry point

src/main/resources/
└── application.properties # App configuration (DB, server port, etc.)
