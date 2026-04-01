Student Management System (JDBC)
Overview

The Student Management System is a simple Java-based application that uses JDBC (Java Database Connectivity) to manage student records. This project allows users to perform basic database operations such as adding, updating, deleting, and viewing student details.

This project is mainly created for learning and practicing Java, JDBC, and database connectivity concepts.

Features

Add new student records
View all students
Update student details
Delete student records
Search student by ID
Simple and user-friendly console interface

Technologies Used

Java
JDBC (Java Database Connectivity)
MySQL Database
IDE (Eclipse / IntelliJ IDEA / VS Code)


Database Setup

Install MySQL and open MySQL Workbench or terminal.
Create database:
CREATE DATABASE student_db;
USE student_db;

Create table:

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100)
);

JDBC Configuration

Update your database credentials inside DBConnection.java:

String url = "jdbc:mysql://localhost:3306/student_db";
String user = "root";
String password = "your_password";

How to Run

Clone the repository:
git clone https://github.com/your-username/student-management-system.git
Open the project in your IDE.
Add MySQL Connector JAR file to the project.
Run Main.java.

Sample Operations

Add Student
View Students
Update Student
Delete Student

Learning Outcomes
Understanding of JDBC concepts
Performing CRUD operations
Database connectivity using Java
Writing structured Java code

