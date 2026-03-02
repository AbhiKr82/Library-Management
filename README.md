# Library Management System

A Spring Boot-based REST API for managing library operations, including user management, book inventory, and issue/return records with role-based access control and JWT authentication.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Authentication & Authorization](#authentication--authorization)
- [Sample Data](#sample-data)

---

## 🎯 Overview

The **Library Management System** is a comprehensive REST API built with Spring Boot that enables users to manage library operations efficiently. It supports user authentication, book management, and tracking of book issues and returns with role-based access control.

---

## ✨ Features

- **User Management**
  - User registration with email validation
  - Secure login with JWT token generation
  - Role-based access control (USER and ADMIN)

- **Book Management**
  - Create, Read, Update, and Delete (CRUD) books
  - Track book availability and quantity
  - ISBN-based book identification

- **Issue & Return Management**
  - Issue books to users with automatic tracking
  - Return books with issue record updates
  - Track issue dates, due dates, and return dates

- **Security**
  - JWT-based authentication
  - Spring Security with method-level authorization
  - Password encryption using BCrypt (12 rounds)
  - Stateless session management

- **Database**
  - MySQL relational database
  - JPA/Hibernate ORM for data persistence
  - Automatic table creation and updates

---

## 🔧 Technologies Used

| Technology          | Version | Purpose                        |
| ------------------- | ------- | ------------------------------ |
| **Java**            | 21      | Programming language           |
| **Spring Boot**     | 4.0.2   | Web framework                  |
| **Spring Security** | Latest  | Authentication & Authorization |
| **JWT (JJWT)**      | 0.12.6  | Token-based authentication     |
| **Spring Data JPA** | Latest  | Database ORM                   |
| **MySQL Connector** | Latest  | Database driver                |
| **Lombok**          | 1.18.30 | Code generation utilities      |
| **Maven**           | Latest  | Build tool                     |

---

## 📁 Project Structure

```
LibraryManagement/
├── src/
│   ├── main/
│   │   ├── java/com/example/LibraryManagement/
│   │   │   ├── LibraryManagementApplication.java     # Main entry point
│   │   │   ├── config/
│   │   │   │   ├── JwtFilter.java                    # JWT request filter
│   │   │   │   └── SecurityConfig.java               # Spring Security configuration
│   │   │   ├── controller/
│   │   │   │   ├── AdminController.java              # Admin operations
│   │   │   │   ├── BookController.java               # Book operations
│   │   │   │   ├── IssueRecordController.java        # Issue/Return operations
│   │   │   │   └── UserController.java               # User registration & login
│   │   │   ├── dto/
│   │   │   │   ├── BookDTO.java                      # Book data transfer object
│   │   │   │   ├── LoginDTO.java                     # Login data transfer object
│   │   │   │   └── UserDTO.java                      # User data transfer object
│   │   │   ├── entity/
│   │   │   │   ├── Book.java                         # Book entity
│   │   │   │   ├── IssueRecord.java                  # Issue record entity
│   │   │   │   ├── MyUserDetails.java                # Custom user details
│   │   │   │   ├── Role.java                         # Role entity
│   │   │   │   └── User.java                         # User entity
│   │   │   ├── jwt/
│   │   │   │   └── JWTService.java                   # JWT token generation & validation
│   │   │   ├── repository/
│   │   │   │   ├── BookRepository.java               # Book data access
│   │   │   │   ├── IssueRecordRepository.java        # Issue record data access
│   │   │   │   ├── RoleRepository.java               # Role data access
│   │   │   │   └── UserRepository.java               # User data access
│   │   │   └── service/
│   │   │       ├── BookService.java                  # Book business logic
│   │   │       ├── IssurRecordService.java           # Issue record business logic
│   │   │       ├── MyUserDetailService.java          # User details service
│   │   │       ├── RoleService.java                  # Role business logic
│   │   │       └── UserService.java                  # User business logic
│   │   └── resources/
│   │       ├── application.properties                # Application configuration
│   │       ├── static/                               # Static resources
│   │       └── templates/                            # Template resources
│   └── test/
│       └── java/com/example/LibraryManagement/
│           └── LibraryManagementApplicationTests.java
├── pom.xml                                           # Maven dependencies
├── mvnw & mvnw.cmd                                   # Maven wrapper scripts
                                      
```

---

## 🗄️ Database Schema

### Users Table

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);
```

| Column   | Type         | Constraints        |
| -------- | ------------ | ------------------ |
| id       | BIGINT       | PK, AUTO_INCREMENT |
| username | VARCHAR(255) | UNIQUE, NOT NULL   |
| email    | VARCHAR(255) | NOT NULL           |
| password | VARCHAR(255) | NOT NULL           |

**Sample Data:**

```
id | email              | password (bcrypt)                                     | username
2  | abhi@gmail.com     | $2a$12$q.q224Uv9ndIHTRp.3hirubXAkBmb9zNElHjEpRwuwcx... | abhi
3  | rohit@gmail.com    | $2a$12$7FVzR3NQ3RfLXUXW2xdl8.QAm9NGLsUUBJHNk0QngjXx... | rohit
```

---

### Books Table

```sql
CREATE TABLE book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    author VARCHAR(255),
    isbn VARCHAR(255),
    quantity INT,
    title VARCHAR(255),
    is_available BOOLEAN
);
```

| Column       | Type         | Constraints        |
| ------------ | ------------ | ------------------ |
| id           | BIGINT       | PK, AUTO_INCREMENT |
| author       | VARCHAR(255) | -                  |
| isbn         | VARCHAR(255) | -                  |
| quantity     | INT          | -                  |
| title        | VARCHAR(255) | -                  |
| is_available | BOOLEAN      | -                  |

**Sample Data:**

```
id | author            | isbn          | quantity | title                      | is_available
1  | Harper Lee        | 9780061120084 | 4        | To Kill a Mockingbird      | true
2  | J.R.R. Tolkien    | 9780547928227 | 2        | The Hobbit                 | true
3  | Morgan Housel     | 9789390166268 | 5        | The Psychology of Money    | true
```

---

### Roles Table

```sql
CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255)
);
```

| Column | Type         | Constraints        |
| ------ | ------------ | ------------------ |
| id     | BIGINT       | PK, AUTO_INCREMENT |
| name   | VARCHAR(255) | -                  |

**Common Roles:**

```
id | name
1  | ROLE_ADMIN
2  | ROLE_USER
```

---

### User Roles Junction Table

```sql
CREATE TABLE user_roles (
    user_id BIGINT,
    role_id BIGINT,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);
```

**Sample Data:**

```
user_id | role_id
2       | 1 (ADMIN)
2       | 2 (USER)
3       | 1 (ADMIN)
3       | 2 (USER)
```

---

### Issue Records Table

```sql
CREATE TABLE issue_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    issue_date DATE,
    due_date DATE,
    return_date DATE,
    is_returned BOOLEAN,
    book_id BIGINT,
    user_id BIGINT,
    FOREIGN KEY (book_id) REFERENCES book(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

| Column      | Type    | Constraints        |
| ----------- | ------- | ------------------ |
| id          | BIGINT  | PK, AUTO_INCREMENT |
| issue_date  | DATE    | -                  |
| due_date    | DATE    | -                  |
| return_date | DATE    | NULLABLE           |
| is_returned | BOOLEAN | -                  |
| book_id     | BIGINT  | FK                 |
| user_id     | BIGINT  | FK                 |



### Step 2: Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=LibraryManagement

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/LibraryManagement
spring.datasource.username=root            # Change if your MySQL username is different
spring.datasource.password=1234567890      # Change to your MySQL password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update       # Automatically creates/updates tables
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### Step 3: Create the Database

```bash
# Open MySQL command line or MySQL Workbench
mysql -u root -p

# Create the database
CREATE DATABASE LibraryManagement;
```

## 🔐 API Endpoints

### Base URL

```
http://localhost:8080
```

### 1️⃣ User Endpoints

#### Register a New User

```http
POST /api/user/register
Content-Type: application/json

{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "password123"
}
```

**Response (201 Created):**

```json
{
  "id": 4,
  "username": "newuser",
  "email": "newuser@example.com",
  "password": "$2a$12$...",
  "roles": [
    {
      "id": 2,
      "name": "ROLE_USER"
    }
  ]
}
```

#### Login (Get JWT Token)

```http
POST /api/user/login
Content-Type: application/json

{
    "username": "abhi",
    "password": "password123"
}
```

**Response (200 OK):**

```
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhYmhpIiwiaWF0IjoxNzA5NzEwMjQwLCJle...
```

---

### 2️⃣ Book Endpoints

#### Get All Books (Requires USER role)

```http
GET /api/books/getallbooks
Authorization: Bearer <JWT_TOKEN>
```

**Response (200 OK):**

```json
[
  {
    "id": 1,
    "title": "To Kill a Mockingbird",
    "author": "Harper Lee",
    "isbn": "9780061120084",
    "quantity": 4,
    "isAvailable": true
  },
  {
    "id": 2,
    "title": "The Hobbit",
    "author": "J.R.R. Tolkien",
    "isbn": "9780547928227",
    "quantity": 2,
    "isAvailable": true
  }
]
```

#### Get Book by ID (Requires USER role)

```http
GET /api/books/getbookbyid/{id}
Authorization: Bearer <JWT_TOKEN>
```

**Example:** `GET /api/books/getbookbyid/1`

**Response (200 OK):**

```json
{
  "id": 1,
  "title": "To Kill a Mockingbird",
  "author": "Harper Lee",
  "isbn": "9780061120084",
  "quantity": 4,
  "isAvailable": true
}
```

#### Add a New Book (Requires ADMIN role)

```http
POST /api/books/addbook
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
    "title": "1984",
    "author": "George Orwell",
    "isbn": "9780451524935",
    "quantity": 3,
    "isAvailable": true
}
```

**Response (201 Created):**

```json
{
  "id": 4,
  "title": "1984",
  "author": "George Orwell",
  "isbn": "9780451524935",
  "quantity": 3,
  "isAvailable": true
}
```

#### Update a Book (Requires ADMIN role)

```http
PUT /api/books/updatebook/{id}
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
    "title": "1984 (Updated)",
    "author": "George Orwell",
    "isbn": "9780451524935",
    "quantity": 5,
    "isAvailable": true
}
```

**Example:** `PUT /api/books/updatebook/4`

**Response (202 Accepted):**

```json
{
  "id": 4,
  "title": "1984 (Updated)",
  "author": "George Orwell",
  "isbn": "9780451524935",
  "quantity": 5,
  "isAvailable": true
}
```

#### Delete a Book (Requires ADMIN role)

```http
DELETE /api/books/deletebook/{id}
Authorization: Bearer <JWT_TOKEN>
```

**Example:** `DELETE /api/books/deletebook/4`

**Response (200 OK):**

```
Book deleted successfully
```

---

### 3️⃣ Issue/Return Endpoints

#### Issue a Book to User (Requires USER role)

```http
POST /api/issuerecords/issuebook/{bookId}
Authorization: Bearer <JWT_TOKEN>
```

**Example:** `POST /api/issuerecords/issuebook/1`

**Response (201 Created):**

```json
{
  "id": 1,
  "issueDate": "2024-03-02",
  "dueDate": "2024-03-16",
  "returnDate": null,
  "isReturned": false,
  "book": {
    "id": 1,
    "title": "To Kill a Mockingbird",
    "author": "Harper Lee",
    "isbn": "9780061120084",
    "quantity": 4,
    "isAvailable": true
  },
  "user": {
    "id": 2,
    "username": "abhi",
    "email": "abhi@gmail.com"
  }
}
```

#### Return a Book (Requires USER role)

```http
POST /api/issuerecords/returnbook/{issueRecordId}
Authorization: Bearer <JWT_TOKEN>
```

**Example:** `POST /api/issuerecords/returnbook/1`

**Response (200 OK):**

```json
{
  "id": 1,
  "issueDate": "2024-03-02",
  "dueDate": "2024-03-16",
  "returnDate": "2024-03-02",
  "isReturned": true,
  "book": {
    "id": 1,
    "title": "To Kill a Mockingbird",
    "author": "Harper Lee",
    "isbn": "9780061120084",
    "quantity": 4,
    "isAvailable": true
  },
  "user": {
    "id": 2,
    "username": "abhi",
    "email": "abhi@gmail.com"
  }
}
```

---

### 4️⃣ Admin Endpoints

#### Change User to Admin (Requires ADMIN role)

```http
POST /admin/create/{userId}
Authorization: Bearer <JWT_TOKEN>
```

**Example:** `POST /admin/create/3`

**Response (202 Accepted):**

```json
{
  "id": 3,
  "username": "rohit",
  "email": "rohit@gmail.com",
  "roles": [
    {
      "id": 1,
      "name": "ROLE_ADMIN"
    },
    {
      "id": 2,
      "name": "ROLE_USER"
    }
  ]
}
```

---

### 5️⃣ Public Endpoints

#### Health Check (No Authentication Required)

```http
GET /api/books/hello
```

**Response (200 OK):**

```
Hello from book controller
```

---

## 🔐 Authentication & Authorization

### JWT Token Structure

The application uses JWT (JSON Web Tokens) for stateless authentication:

**Token Format:**

```
Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VybmFtZSIsImlhdCI6MTU4ODAwMDAwMCwiZXhwIjoxNTg4MDAwMzAwfQ.signature
```

**Token Configuration:**

- **Algorithm:** HS256 (HMAC with SHA-256)
- **Expiration:** 5 minutes from generation
- **Secret Key:** Dynamically generated HmacSHA256 key

### Using JWT in Requests

All protected endpoints require the JWT token in the Authorization header:

```http
Authorization: Bearer <YOUR_JWT_TOKEN>
```

### Role-Based Access Control

The application implements role-based access control using Spring Security's `@PreAuthorize` annotation:

| Role         | Access Level                                                                   |
| ------------ | ------------------------------------------------------------------------------ |
| `ROLE_ADMIN` | Full access to all endpoints including book management and admin operations    |
| `ROLE_USER`  | Limited access - can view books, issue/return books, but cannot manage books   |
| Anonymous    | Access only to `/api/user/register`, `/api/user/login`, and `/api/books/hello` |

### Authentication Flow

1. **Register:** User creates an account via `/api/user/register`
2. **Login:** User sends credentials to `/api/user/login` to receive a JWT token
3. **Authenticated Request:** User includes the JWT token in the `Authorization` header
4. **Token Validation:** `JwtFilter` validates the token on each request
5. **Access Control:** `@PreAuthorize` annotations check user roles

---

## 💾 Sample Data

### Test User Credentials

| Username | Email           | Password      | Roles       |
| -------- | --------------- | ------------- | ----------- |
| abhi     | abhi@gmail.com  | password123\* | ADMIN, USER |
| rohit    | rohit@gmail.com | password123\* | ADMIN, USER |

\*Note: Passwords are bcrypt-encrypted in the database

### Sample Books

| ID  | Title                   | Author         | ISBN          | Quantity |
| --- | ----------------------- | -------------- | ------------- | -------- |
| 1   | To Kill a Mockingbird   | Harper Lee     | 9780061120084 | 4        |
| 2   | The Hobbit              | J.R.R. Tolkien | 9780547928227 | 2        |
| 3   | The Psychology of Money | Morgan Housel  | 9789390166268 | 5        |

### Testing Workflow

1. **Register a new user:**

   ```bash
   curl -X POST http://localhost:8080/api/user/register \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser","email":"test@example.com","password":"test123"}'
   ```

2. **Login to get JWT:**

   ```bash
   curl -X POST http://localhost:8080/api/user/login \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser","password":"test123"}'
   ```

3. **Use the token to access protected endpoints:**
   ```bash
   curl -X GET http://localhost:8080/api/books/getallbooks \
     -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
   ```

---

## 📝 Configuration Files

### application.properties

Located at: `src/main/resources/application.properties`

- Database connection details
- JPA/Hibernate configuration
- Application name and metadata

### pom.xml

Located at: `pom.xml`

- Maven dependencies and versions
- Build configuration
- Plugin management

---


