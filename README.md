# Student Management System

A menu-driven Student Management System developed using Java and MySQL. This application allows users to manage student records through CRUD operations and additional database features.

## Features

- Add Student
- View All Students
- Search Student by ID
- Update Student Details
- Delete Student
- Search Students by Department
- Sort Students by ID or Name
- Count Total Students
- Pagination
- Input Validation
- Exception Handling
- MySQL Database Integration

## Technologies Used

- Java 21
- MySQL
- JDBC
- Maven
- VS Code

## Database Structure

Database Name: `student_db`

Table Name: `students`

| Column | Data Type |
|---|---|
| id | INT |
| name | VARCHAR |
| age | INT |
| department | VARCHAR |
| email | VARCHAR |

## Project Structure

```text
studentmanagementsystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/student/
│   │   │       ├── app/
│   │   │       │   └── App.java
│   │   │       ├── model/
│   │   │       │   └── Student.java
│   │   │       ├── dao/
│   │   │       │   ├── DBConnection.java
│   │   │       │   └── StudentDAO.java
│   │   │       └── service/
│   │   │           └── StudentService.java
│   │   └── resources/
│   │       └── db.properties
├── pom.xml
├── README.md
└── .gitignore
```

## Setup Instructions

### 1. Install Prerequisites

- Java JDK 21
- Apache Maven
- MySQL Server
- Visual Studio Code

### 2. Create the Database

Run the following SQL commands in MySQL:

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    department VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL
);
```

### 3. Configure Database Connection

Create or update `src/main/resources/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/student_db
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Replace `YOUR_MYSQL_PASSWORD` with your own MySQL password.

### 4. Build the Project

```bash
mvn clean compile
```

### 5. Run the Application

```bash
mvn exec:java "-Dexec.mainClass=com.student.app.App"
```

## Application Menu

1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Search Students by Department
7. Sort Students
8. Count Total Students
9. Pagination
10. Exit

## Learning Outcomes

- Java OOP concepts
- JDBC database connectivity
- SQL CRUD operations
- DAO and Service Layer architecture
- Maven project management
- Input validation and exception handling
- Database integration

## Author

Ajay.R

## License

This project is created for educational and learning purposes.
