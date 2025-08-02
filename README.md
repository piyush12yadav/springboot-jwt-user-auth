## 🧩 Project Description

This project is a secure, role-based user authentication system built with Spring Boot and JWT. It supports registration and login for three roles:

- 🙋 **VOLUNTEER**
- 🎓 **INTERN**
- 👑 **ADMIN**

It uses JWT for stateless session management, MySQL for persistence, Lombok for reducing boilerplate code, and Swagger UI for API documentation and testing.

---

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Security**
- **JWT (JSON Web Tokens)**
- **MySQL**
- **Lombok**
- **Maven**
- **Swagger (Springdoc OpenAPI)**

---

src/
├── config/ # Security and Swagger configuration
├── controller/ # Auth and Admin REST APIs
├── dto/ # Login and Register DTOs
├── entity/ # User entity
├── enums/ # Role enums
├── repository/ # UserRepository
├── security/ # JWT filter and utilities
└── Application.java # Main Spring Boot entry point


---

## ✅ Features

- 📝 User Registration (VOLUNTEER, INTERN, ADMIN)
- 🔐 Login using **username or email**
- 🔁 JWT token generation and validation
- 🔒 Password hashing with BCrypt
- 🧾 Admin-only access to fetch all users
- 📄 Swagger UI for easy API testing
- 🧼 Clean DTO-layered architecture

---

## 🔧 How to Run the Project

1. **Clone the repository**
2. **Set up MySQL database**, and update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=root
spring.datasource.password=yourpassword

jwt.secret=YourVerySecureJWTSecretKey123456789012
jwt.expiration=3600000


./mvnw spring-boot:run


🧠 Skills Demonstrated
Spring Boot RESTful API development

Secure authentication using JWT

Role-based access control with @PreAuthorize

Swagger documentation with Springdoc

Clean layered architecture (Controller, DTO, Entity, Config)

Password encryption with BCrypt

Exception handling and validation

## 📁 Project Structure

