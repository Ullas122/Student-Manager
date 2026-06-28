# Student Information Management System

This project is a Java Maven application that demonstrates:

- OOP design with model, DAO, service, and controller layers
- JDBC connectivity with MySQL
- MVC-style architecture for student record management
- A relational schema with 5 tables

## Setup

1. Install MySQL and create a database named `student_manager`.
2. Run the SQL script in `schema.sql`.
3. Update the database credentials in `src/main/java/com/studentmanager/db/DatabaseConnection.java` if needed.
4. Build and run:
   - `mvn test`
   - `mvn exec:java -Dexec.mainClass=com.studentmanager.app.App`

## Notes

The app uses JDBC directly and is structured to be extended with a console UI or web interface later.
