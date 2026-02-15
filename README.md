Task Management API
A Spring Boot REST API for managing tasks with Basic Authentication.

Tech Stack
Java 17
Spring Boot
Spring Security (Basic Auth)
Spring Data JPA
Hibernate
MySQL
Maven
▶ How to Run the Project
Clone the repository.
Open the project in STS / IntelliJ.
Create a MySQL database:
CREATE DATABASE taskdb;

Configure application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=root
spring.datasource.password=pradnya@#1982
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true


5. Run the application as:

   Spring Boot Application

6. Application runs at:

   http://localhost:8080

---

#  Authentication

- Basic Authentication is used.
- Register a user first.
- Use Email and Password in Postman → Authorization → Basic Auth.
- All task APIs require authentication.

---

#  API Endpoints

##  User APIs

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | /users/register | Register a new user |

---

##  Task APIs (Authentication Required)

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | /tasks | Create new task |
| GET | /tasks | Get all tasks created by logged-in user |
| GET | /tasks/{id} | Get single task |
| PUT | /tasks/{id} | Update entire task |
| PATCH | /tasks/{id}/status | Update only task status |
| DELETE | /tasks/{id} | Delete task |

---

#  Database Schema

## USERS Table

| Column | Type | Description |
|--------|------|------------|
| id | BIGINT (PK) | User ID |
| name | VARCHAR | User name |
| email | VARCHAR (UNIQUE) | User email |
| password | VARCHAR | Encrypted password |
| created_at | TIMESTAMP | Account creation time |

---

## TASK Table

| Column | Type | Description |
|--------|------|------------|
| id | BIGINT (PK) | Task ID |
| title | VARCHAR | Task title |
| description | TEXT | Task description |
| status | VARCHAR | Task status (Enum) |
| created_by | BIGINT (FK) | Reference to USERS.id |
| assigned_to | BIGINT (FK) | Reference to USERS.id |
| created_at | TIMESTAMP | Task creation time |
| updated_at | TIMESTAMP | Last update time |

---

#  Assumptions

- Logged-in user is the creator of the task.
- Only the creator can update or delete their tasks.
- Status is stored as Enum.
- Basic Authentication is sufficient (JWT not required).
- Title cannot be empty.
- Email must be unique.
- Due date cannot be in the past.

---

#  Features Implemented

- User registration
- Basic Authentication
- Secure task ownership validation
- Create, Read, Update, Delete tasks
- PATCH endpoint for updating task status
- Field validation
- No hardcoded user ID

---

#  Testing Steps

1. Register user → `/users/register`
2. Open Postman → Authorization → Basic Auth
3. Enter Email & Password
4. Access `/tasks` endpoints

---

#  Author

Pradnya Panmand
