# Student Management System – Backend

## Project Description
The Student Management System is a backend application developed using Java and Spring Boot. It provides REST APIs to manage student information and perform CRUD operations.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Features
- Add new student details
- Retrieve all student records
- Search students by ID
- Update student information
- Delete student records
- Store and manage student data using MySQL
- Handle exceptions and API errors

## Project Structure

```text
src/
 └── main/
     ├── java/
     │   └── controller/
     │   └── service/
     │   ├── repository/
     │   └── model/
     └── resources/
         └── application.properties
```

## Database Configuration

Configure your MySQL database using environment variables:

- DB_USERNAME
- DB_PASSWORD

Do not store actual database credentials in the source code.

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Set the required environment variables.
5. Run the Spring Boot application.

## Author
Subadharshana R.