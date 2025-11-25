# Pet Adoption System - Pure Java Backend

## Project Description

This is a console-based pet adoption management system built using Core Java, JDBC, and MySQL. The system allows users to register, shelters to list pets, and users to submit adoption applications. The project demonstrates object-oriented programming principles and database connectivity without using any frameworks.

## OOP Concepts Used

1. **Encapsulation**: All model classes use private fields with public getter/setter methods
2. **Abstraction**: DAO interfaces abstract database operations from business logic
3. **Modularity**: Separation of concerns through Model, DAO, Service, and Util layers
4. **Information Hiding**: Database connection details encapsulated in DBConnection class
5. **Constructor Overloading**: Multiple constructors in model classes
6. **Data Abstraction**: Model classes represent real-world entities

## Folder Structure

```
PetAdoptionJava/
│
├── src/
│   └── com/petadoption/
│        ├── model/           # Entity classes (User, Pet, Application, Shelter)
│        ├── dao/             # Data Access Objects (JDBC operations)
│        ├── service/         # Business logic layer
│        ├── util/            # Database connection utility
│        └── Main.java        # Entry point with demo
│
├── database/
│     ├── schema.sql                      # MySQL database schema
│     └── er-diagram-description.txt      # ER diagram explanation
│
├── README.md
└── .gitignore
```

## Technology Stack

- **Language**: Java (JDK 8 or higher)
- **Database**: MySQL 8.0+
- **JDBC Driver**: MySQL Connector/J 8.0.33
- **Design Patterns**: DAO Pattern, Service Layer Pattern

## Prerequisites

1. Java Development Kit (JDK 8 or higher)
2. MySQL Server 8.0 or higher
3. MySQL Connector/J JDBC Driver (mysql-connector-java-8.0.33.jar)

## Database Setup

### Step 1: Install MySQL

Ensure MySQL is installed and running on your system.

### Step 2: Create Database

```sql
CREATE DATABASE pet_adoption;
```

### Step 3: Import Schema

```bash
mysql -u root -p pet_adoption < database/schema.sql
```

Or manually:

1. Open MySQL Workbench or command line
2. Connect to MySQL server
3. Select the `pet_adoption` database
4. Run the contents of `database/schema.sql`

### Step 4: Update Database Credentials

Edit `src/com/petadoption/util/DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/pet_adoption";
private static final String USER = "your_mysql_username";
private static final String PASSWORD = "your_mysql_password";
```

## How to Compile and Run

### Step 1: Download MySQL JDBC Driver

Download `mysql-connector-java-8.0.33.jar` from:
https://dev.mysql.com/downloads/connector/j/

### Step 2: Compile the Project

```bash
# Navigate to project root
cd PetAdoptionJava

# Compile with JDBC driver in classpath
javac -cp ".:mysql-connector-java-8.0.33.jar" -d bin src/com/petadoption/**/*.java src/com/petadoption/*.java
```

For Windows:
```bash
javac -cp ".;mysql-connector-java-8.0.33.jar" -d bin src/com/petadoption/**/*.java src/com/petadoption/*.java
```

### Step 3: Run the Application

```bash
# Run with JDBC driver in classpath
java -cp "bin:mysql-connector-java-8.0.33.jar" com.petadoption.Main
```

For Windows:
```bash
java -cp "bin;mysql-connector-java-8.0.33.jar" com.petadoption.Main
```

## Sample Output

```
=== Pet Adoption System Demo ===

--- Adding Shelter ---
Shelter added successfully with ID: 1

--- Adding User ---
User registered successfully with ID: 1

--- Adding Pet ---
Pet added successfully with ID: 1

--- Submitting Adoption Application ---
Application submitted successfully with ID: 1

--- Viewing All Pets ---
Pet{id=1, name='Buddy', species='Dog', breed='Golden Retriever', age=3, gender='Male', size='Large', color='Golden', description='Friendly and energetic dog', adoptionStatus='Available', shelterId=1, dateAdded=2025-11-25}

--- Viewing Application Details ---
Application{id=1, userId=1, petId=1, applicationDate=2025-11-25, status='Pending', message='I would love to adopt this pet'}

--- Approving Application ---
Application approved successfully

--- Updated Application Status ---
Application{id=1, userId=1, petId=1, applicationDate=2025-11-25, status='Approved', message='I would love to adopt this pet'}

--- Updated Pet Status ---
Pet{id=1, name='Buddy', species='Dog', breed='Golden Retriever', age=3, gender='Male', size='Large', color='Golden', description='Friendly and energetic dog', adoptionStatus='Adopted', shelterId=1, dateAdded=2025-11-25}

Demo completed successfully!
```

## Features Implemented

1. **User Management**
   - Register new users
   - Update user information
   - View user details

2. **Shelter Management**
   - Add shelters
   - Update shelter information
   - View shelter details

3. **Pet Management**
   - Add pets to shelters
   - Update pet information
   - View available pets
   - Filter pets by status

4. **Application Management**
   - Submit adoption applications
   - Approve/reject applications
   - View application history

5. **Database Operations**
   - Full CRUD operations for all entities
   - Transaction management
   - Foreign key relationships
   - Data integrity constraints

## Design Patterns

### DAO Pattern
Each entity has a dedicated DAO class that handles all database operations, separating data access logic from business logic.

### Service Layer Pattern
Service classes contain business logic and validation, calling DAO methods for data persistence.

## Error Handling

- All database operations use try-with-resources for automatic resource management
- PreparedStatements prevent SQL injection
- Exceptions are caught and logged appropriately

## Future Enhancements

- Add authentication and authorization
- Implement search and filter functionality
- Add email notifications
- Generate adoption reports
- Add pet medical history tracking

## Author

Academic Project - Pet Adoption System

## License

This project is for educational purposes only.
