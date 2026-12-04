
# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

This application allows users to manage student records through a menu-driven interface. Users can add, view, search, update, and delete student information.

## Features

- Add new student records
- View all student records
- Search students by ID
- Search students by name
- Update student details
- Delete student records
- Input validation
- Database error handling

## Technologies Used

- Java 21
- JDBC (Java Database Connectivity)
- MySQL
- Maven
- MySQL Connector/J 9.5.0

## Database Setup

1. Open MySQL Workbench or MySQL Command Line.
2. Create the database:

   ```sql
   CREATE DATABASE student_db;
   ```

3. Select the database:

   ```sql
   USE student_db;
   ```

4. Create the students table:

   ```sql
   CREATE TABLE students (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100) NOT NULL,
       course VARCHAR(100) NOT NULL
   );
   ```

## How to Run

1. Clone or download this repository.
2. Open the project in VS Code or any Java IDE.
3. Make sure Java 21 and Maven are installed.
4. Start your MySQL server.
5. Create the database and students table using the Database Setup instructions.
6. Update the MySQL username and password in DBConnection.java.
7. Run the App.java file.


## Project Structure

JdbcDemo/
├── src/
│   └── main/
│       └── java/
│           └── com/himanshu/
│               ├── App.java
│               ├── DBConnection.java
│               ├── Student.java
│               └── StudentDAO.java
├── pom.xml
└── README.md
