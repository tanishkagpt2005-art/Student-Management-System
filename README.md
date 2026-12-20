# Student Management System

### Java Spring Boot Backend Project

**Developed By: Tanishka Gupta**

---

## 1. Project Overview

The Student Management System is a backend REST API application developed using Java and Spring Boot.

This project provides functionality to manage student records, perform CRUD operations, search and filter student data, and secure APIs using JWT-based authentication.

The application uses MySQL as its database and Spring Data JPA for database operations.

## 2. Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- Hibernate
- MySQL
- Maven
- REST API
- Postman
- BCrypt Password Encryption

## 3. Project Features

### A. Student Management (CRUD)

- Add new student records
- Retrieve all students
- Retrieve student details by ID
- Update student information
- Delete student records

### B. Authentication and Security

- User Registration
- User Login
- Password encryption using BCrypt
- JWT Token Generation
- JWT-based Authentication
- Secure student APIs
- Duplicate Email Protection

### C. Data Validation

- Student name validation
- Email format validation
- Age validation
- Request validation using DTO
- Invalid input handling

### D. Exception Handling

- Global Exception Handling
- Resource Not Found Exception
- Validation Exception Handling
- Duplicate Email Exception Handling
- Appropriate HTTP status codes

### E. Pagination and Sorting

- Retrieve student records page by page
- Control page size
- Sort records by selected fields
- Ascending and descending sorting

### F. Search and Filtering

- Search students by name
- Filter students by course
- Filter students by age

## 4. REST API Endpoints

### Authentication APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Login and generate JWT token |

### Student Management APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a new student |
| GET | `/students` | Get all students |
| GET | `/students/id/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |

### Pagination API

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students/pagination?page=0&size=5&sortBy=id&direction=asc` | Pagination and sorting |

### Search API

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students/search?name=Aman` | Search student by name |

### Filter APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students/filter/course?course=MCA` | Filter by course |
| GET | `/students/filter/age?age=21` | Filter by age |

## 5. Database Details

**Database:** MySQL

**Database Name:** student_db

Main database tables:

- student
- user

Spring Data JPA and Hibernate are used for database interaction and persistence.

## 6. Security Implementation

- Spring Security is used to protect REST APIs.
- JWT tokens are generated after successful login.
- BCrypt is used to encrypt user passwords.
- Protected APIs require a valid Bearer Token.
- Registration and login endpoints are publicly accessible.

## 7. API Testing

The application APIs were tested using Postman.

Testing includes:

- User Registration
- User Login
- JWT Token Generation
- Duplicate Email Protection
- Student CRUD Operations
- Pagination
- Sorting
- Search by Name
- Filter by Course
- Filter by Age
- Input Validation
- Unauthorized API Access

## 8. How to Run the Project

1. Clone or download the project.
2. Open the project in VS Code or IntelliJ IDEA.
3. Configure MySQL database settings in `application.properties`.
4. Set the database username and password.
5. Run `StudentManagementSystemApplication.java`.
6. The application runs on port `8080`.
7. Use Postman to test the REST APIs.

## 9. Project Structure

```text
student_management_system
│
├── src
│   └── main
│       ├── java
│       │   └── com.student.student_management_system
│       │       ├── controller
│       │       ├── service
│       │       ├── repository
│       │       ├── dto
│       │       ├── entity
│       │       ├── SecurityConfig.java
│       │       ├── JwtService.java
│       │       ├── JwtAuthenticationFilter.java
│       │       ├── GlobalExceptionHandler.java
│       │       └── StudentManagementSystemApplication.java
│       │
│       └── resources
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 10. Project Information

**Project Name:** Student Management System

**Project Type:** Backend Development

**Domain:** Java Backend Development

**Framework:** Spring Boot

**Database:** MySQL

**API Testing Tool:** Postman

## 11. Developer

**Developed By: Tanishka Gupta**

**Role:** Java Backend Developer

**Project:** Student Management System

**Technologies:** Java, Spring Boot, MySQL, Spring Security, JWT

---

*This project was developed as a practical Java Backend Development project to implement REST APIs, database management, authentication, security, and backend application development concepts.*