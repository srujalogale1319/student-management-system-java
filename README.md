# Student Management System (Java + JDBC)

## Description
A console-based Java application that performs CRUD operations on a MySQL database using JDBC.
Built to strengthen Core Java, OOP, and backend development fundamentals.

## Technologies Used
- Java
- JDBC
- MySQL
- Git

## Features
- Add student
- View students
- Update student details
- Delete student
- Input validation
- DAO design pattern

## How to Run
1. Create MySQL database `student_db`
2. Update DB credentials in `DBConnection.java`
3. Compile:
   javac -cp ".:lib/mysql-connector-j.jar" *.java
4. Run:
   java -cp ".:lib/mysql-connector-j.jar" Main

