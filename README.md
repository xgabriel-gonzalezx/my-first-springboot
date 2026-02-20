# Product & User Management REST API

A RESTful API built with Spring Boot that provides authentication and CRUD operations for users and products. This project demonstrates secure API development using JWT authentication, layered architecture, and PostgreSQL integration.

## Features

- User registration and authentication using JWT
- Secure endpoints with Spring Security
- Product management (Create, Read, Update, Delete)
- Global exception handling
- PostgreSQL database integration
- Layered architecture (Controller, Service, Repository)
- Environment variable configuration for database credentials

## Technologies Used

- Java 21
- Spring Boot 4
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- PostgreSQL
- Maven

## Project Structure

```
src/main/java/com/fsbp/my_first_springboot

controller/
  AuthController.java
  ProductController.java

service/
  UserService.java
  ProductService.java

repository/
  UserRepository.java
  ProductRepository.java

model/
  User.java
  Product.java

security/
  JwtUtil.java
  JwtAuthFilter.java
  SecurityConfig.java

exception/
  GlobalExceptionHandler.java
  ResourceNotFoundException.java
```

## Authentication

This API uses JWT (JSON Web Token) for authentication.

Workflow:

1. Register a new user
2. Login with credentials
3. Receive a JWT token
4. Include the token in protected requests:

```
Authorization: Bearer YOUR_TOKEN
```

## API Endpoints

### Authentication

```
POST /auth/register
POST /auth/login
```

### Products

```
GET /products
GET /products/{id}
POST /products
PUT /products/{id}
DELETE /products/{id}
```

## Environment Variables

Create a `.env` file in the root directory:

```
DB_URL=jdbc:postgresql://localhost:5432/your_database
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

## Running the Project

### 1. Clone the repository

```
git clone https://github.com/xgabriel-gonzalezx/my-first-springboot.git
cd my-first-springboot
```

### 2. Configure environment variables

Create the `.env` file as shown above.

### 3. Run the application

Using Maven wrapper:

```
./mvnw spring-boot:run
```

Or using Maven:

```
mvn spring-boot:run
```

The API will start at:

```
http://localhost:8080
```

## Security

Authentication is handled using JWT tokens. Protected endpoints require a valid token in the Authorization header.

Passwords are securely stored and authentication is managed by Spring Security.

## Purpose of this Project

This project was created to learn and demonstrate:

- REST API development with Spring Boot
- Authentication and authorization with JWT
- Database integration using Spring Data JPA
- Backend architecture best practices

## Future Improvements

- Add roles and authorization levels
- Add unit and integration tests
- Add Docker support
- Add Swagger/OpenAPI documentation
- Deploy to cloud (AWS, Railway, or Render)

## Author

Gabriel Gonzalez

---

This is my first Spring Boot project focused on learning backend development and building secure REST APIs.