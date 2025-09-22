# **User Management API**

This project is a secure, RESTful API for user authentication and management.  
It provides endpoints for user registration, login, and managing user data.

The API is built using **Spring Boot** and **Spring Security**, and it leverages **JWT** for stateless, token-based authentication.

---

## **Key Features** 🚀

- **User Authentication**: Secure user registration and login endpoints.
- **Password Hashing**: User passwords are securely stored using BCrypt.
- **JWT-Based Security**: Utilizes JSON Web Tokens for stateless and scalable authentication.
- **Protected Endpoints**: Access to user data is restricted to authenticated users.
- **Layered Architecture**: Organized into distinct layers (`api`, `application`, `domain`, `infrastructure`) for clean separation of concerns.
- **API Documentation**: Built-in interactive API documentation with Swagger/OpenAPI.

---

## **Technologies Used** 💻

- **Java 21**: The core programming language.
- **Spring Boot 3.5.6**: The framework for building the application.
- **Spring Security**: Handles all authentication and authorization logic.
- **JSON Web Tokens (JWT)**: For secure, stateless authentication.
- **PostgreSQL**: As the database (can be swapped with in-memory if needed).
- **Maven**: The build automation tool.
- **SpringDoc OpenAPI**: For generating API documentation (Swagger UI).
- **Lombok**: Reduces boilerplate code (getters/setters).

---

## **Getting Started**

### Prerequisites

- Java Development Kit (JDK) 21
- Maven
- A code editor or IDE (e.g., IntelliJ IDEA, VS Code)
- PostgreSQL running locally or in Docker

### Running the Application

Clone the repository, navigate to the project’s root directory, and run:

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**.

---

## **API Endpoints**

| Endpoint            | Method | Description                             | Requires Auth |
|---------------------|--------|-----------------------------------------|---------------|
| `/api/auth/signup`  | POST   | Creates a new user and returns a JWT.   | No            |
| `/api/auth/login`   | POST   | Authenticates a user and returns a JWT. | No            |
| `/api/auth/me`      | GET    | Retrieves the current user’s details.   | Yes           |
| `/api/users`        | GET    | Gets a list of all users.               | Yes           |

---

## **API Documentation**

Once the application is running, you can access the interactive API documentation (Swagger UI) at:

👉 [http://localhost:8080/docs](http://localhost:8080/docs)