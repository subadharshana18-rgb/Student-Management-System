# Student Management System

## Project Overview
The Student Management System is a backend application developed using Java and Spring Boot to manage student records efficiently.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA (if used)
- MySQL
- REST API
- Maven

## Features
- Add a new student
- Search student details by ID
- Update student information
- Delete student records

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/student` | Add a student |
| GET | `/student/search/{id}` | Search student |
| PUT | `/student/update/{id}` | Update student |
| DELETE | `/student/delete/{id}` | Delete student |

## Database
MySQL is used to store and manage student information.

## How to Run
1. Clone this repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Configure your MySQL database.
4. Update database credentials in `application.properties`.
5. Run the Spring Boot application.

## Author
Subadharshana R