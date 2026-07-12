# Student Course Management System

A simple backend REST API built with **Spring Boot** that allows management of students, courses, and their enrollments. This project was built to practice and demonstrate core backend development concepts such as REST APIs, JPA relationships, layered architecture, and exception handling.

## Features

### Student Module
- Add a new student
- Update student details
- Delete a student
- Get a student by ID
- Get all students

### Course Module
- Add a new course
- Update course details
- Delete a course
- Get all courses

### Enrollment Module
- Enroll a student into a course
- View all courses a student is enrolled in
- View all students enrolled in a course
- Prevents duplicate enrollments

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database interaction (ORM) |
| MySQL | Relational database |
| Maven | Dependency management & build tool |
| Postman | API testing |

## Project Architecture

```
Controller  ->  Service  ->  Repository  ->  Database
```

- **Controller Layer** - Handles incoming HTTP requests and returns responses.
- **Service Layer** - Contains business logic (e.g., preventing duplicate enrollments).
- **Repository Layer** - Handles database operations using Spring Data JPA.
- **Entity Layer** - Java classes mapped to database tables.
- **DTO Layer** - Used to safely send clean data to the client and avoid circular JSON references.
- **Exception Layer** - Centralized error handling using `@RestControllerAdvice`.

## Database Design

| Table | Description |
|---|---|
| `students` | Stores student details |
| `courses` | Stores course details |
| `enrollments` | Links students and courses (Many-to-Many via a join entity), also stores enrollment date |

**Relationships:**
- One Student -> Many Enrollments
- One Course -> Many Enrollments
- Student <-> Course -> Many-to-Many (achieved through the Enrollment entity)

## API Endpoints

### Student APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |
| GET | `/api/students/{id}` | Get student by ID |
| GET | `/api/students` | Get all students |

### Course APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/courses` | Add a new course |
| PUT | `/api/courses/{id}` | Update a course |
| DELETE | `/api/courses/{id}` | Delete a course |
| GET | `/api/courses` | Get all courses |

### Enrollment APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/enrollments/student/{studentId}/course/{courseId}` | Enroll a student in a course |
| GET | `/api/enrollments/student/{studentId}/courses` | Get all courses of a student |
| GET | `/api/enrollments/course/{courseId}/students` | Get all students in a course |

## Sample Request & Response

**POST** `/api/students`

Request Body:
```json
{
    "name": "Aarav Sharma",
    "email": "aarav.sharma@example.com",
    "branch": "Computer Science",
    "semester": 5
}
```

Response (201 Created):
```json
{
    "id": 1,
    "name": "Aarav Sharma",
    "email": "aarav.sharma@example.com",
    "branch": "Computer Science",
    "semester": 5
}
```

## Error Handling

The application uses a global exception handler to return clean, consistent error responses instead of default server error pages.

Example (404 Not Found):
```json
{
    "timestamp": "2026-07-11T10:30:00.123",
    "status": 404,
    "error": "Not Found",
    "message": "Student not found with id: 999"
}
```

## How to Run This Project Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/student-course-management.git
   cd student-course-management
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE IF NOT EXISTS scms_db;
   ```

3. **Update database credentials** in `src/main/resources/application.properties`
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```
   Or run `StudentCourseManagementApplication.java` directly from IntelliJ.

5. **The application will start on:**
   ```
   http://localhost:8080
   ```

6. **Test the APIs using Postman** - a full list of endpoints is provided above.
   Optional: load `sql/sample_data.sql` after the first run to populate test data.

## Project Structure

```
src/main/java/com/scms/studentcoursemanagement/
|-- controller/       -> REST API endpoints
|-- service/          -> Business logic
|-- repository/       -> Database access layer
|-- entity/           -> JPA entities (database tables)
|-- dto/              -> Data Transfer Objects for clean API responses
|-- exception/        -> Custom exceptions & global error handling
`-- StudentCourseManagementApplication.java
```

## Future Improvements (What I'd Add Next)

- Add pagination and sorting for `GET` endpoints with large datasets
- Add search/filter functionality (e.g., search students by branch)
- Add Spring Security with JWT for authentication
- Write unit tests using JUnit and Mockito
- Add Swagger/OpenAPI documentation

## Author

Built as a personal learning project to strengthen Spring Boot, REST API design, and JPA concepts.
