# 🎓 College Faculty Management System

A RESTful web application built with **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **MySQL 8+** to manage comprehensive college faculty records, contact details, designations, departments, and salaries.

---

## 🛠️ Technology Stack

- **Backend Framework**: Java 17+, Spring Boot 3.3.0
- **Web Framework**: Spring Web (Spring MVC REST)
- **Persistence & ORM**: Spring Data JPA, Hibernate
- **Database**: MySQL 8.0+
- **Build Tool**: Apache Maven
- **API Testing**: Postman

---

## 📂 Project Structure

```
college staff management/
├── pom.xml
├── README.md
├── Faculty_Management_System.postman_collection.json
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── faculty/
        │               ├── FacultyApplication.java          # Main Application Launcher
        │               ├── config/
        │               │   └── DataInitializer.java        # Pre-loads initial 10 faculty records
        │               ├── controller/
        │               │   └── FacultyController.java      # REST Endpoints (/faculty)
        │               ├── model/
        │               │   └── Faculty.java                # JPA Entity for `faculty` table
        │               └── repository/
        │                   └── FacultyRepository.java      # Spring Data JPA Repository
        └── resources/
            └── application.properties                      # Database & Hibernate Config
```

---

## 🗄️ Database Setup & Configuration

### 1. MySQL Configuration
Ensure MySQL Server is running on `localhost:3306`. The application automatically creates the database `faculty_db` if it does not already exist.

Default credentials configured in `src/main/resources/application.properties`:
```properties
spring.application.name=faculty
server.port=8080

# MySQL Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/faculty_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA / Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### 2. Entity Schema (`faculty` Table)

| Field Name | Data Type | Constraints / Description |
| :--- | :--- | :--- |
| `id` | `int` | Primary Key, Auto-incremented (`IDENTITY`) |
| `name` | `String` | Faculty Member Name (NOT NULL) |
| `email` | `String` | Contact Email (NOT NULL, UNIQUE) |
| `phoneNumber` | `String` | Contact Phone Number (`phone_number`) |
| `department` | `String` | Academic Department |
| `designation` | `String` | Academic Designation (e.g. Assistant Professor, HOD) |
| `salary` | `double` | Monthly / Annual Salary |

---

## 📊 Initial Seed Dataset

On application boot, `DataInitializer.java` automatically seeds **10 faculty records** if the database table is empty:

- 🟢 **3 Assistant Professors**: Dr. Rajesh Kumar, Priya Sharma, Ananya Roy
- 🔵 **3 Associate Professors**: Dr. Vikram Singh, Meera Nair, Suresh Patel
- 🟣 **2 Professors**: Dr. Ramesh Verma, Dr. Sunita Rao
- 🔴 **2 HODs**: Dr. Amit Joshi, Dr. Kavita Gupta

---

## 🚀 Running the Application

### Method 1: Using Maven Command Line

1. Set `JAVA_HOME` to Java 17:
   ```bash
   set JAVA_HOME=C:\Program Files\Java\jdk-17
   ```
2. Build the project:
   ```bash
   mvn clean package -DskipTests
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`.

---

## 📡 REST API Specifications

### Base URL
`http://localhost:8080/faculty`

---

### 1️⃣ Get All Faculty
- **HTTP Method**: `GET`
- **Endpoint**: `/faculty`
- **Description**: Retrieves and returns a complete list of faculty records from the database.
- **Response Status**: `200 OK`
- **Sample Response Body**:
```json
[
  {
    "id": 1,
    "name": "Dr. Rajesh Kumar",
    "email": "rajesh.k@college.com",
    "phoneNumber": "9876543210",
    "department": "Computer Science",
    "designation": "Assistant Professor",
    "salary": 60000.0
  },
  {
    "id": 2,
    "name": "Priya Sharma",
    "email": "priya@college.com",
    "phoneNumber": "9876543211",
    "department": "Computer Science",
    "designation": "Assistant Professor",
    "salary": 55000.0
  }
]
```

---

### 2️⃣ Add New Faculty
- **HTTP Method**: `POST`
- **Endpoint**: `/faculty`
- **Header**: `Content-Type: application.json`
- **Description**: Accepts a JSON body mapping to `Faculty` and persists it into the MySQL database.
- **Request Body Example**:
```json
{
    "name": "Priya",
    "email": "priya.new@college.com",
    "phoneNumber": "9876543211",
    "department": "Computer Science",
    "designation": "Assistant Professor",
    "salary": 55000
}
```
- **Response Status**: `201 Created`
- **Sample Response Body**:
```json
{
    "id": 11,
    "name": "Priya",
    "email": "priya.new@college.com",
    "phoneNumber": "9876543211",
    "department": "Computer Science",
    "designation": "Assistant Professor",
    "salary": 55000.0
}
```

---

### 3️⃣ Additional CRUD Operations

| Endpoint | Method | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `/faculty/{id}` | `GET` | Retrieve a specific faculty member by ID | `200 OK` / `404 Not Found` |
| `/faculty/{id}` | `PUT` | Update an existing faculty member record | `200 OK` / `404 Not Found` |
| `/faculty/{id}` | `DELETE` | Delete a faculty member record by ID | `24 No Content` / `404 Not Found` |

---

## 🧪 Testing with Postman

1. Open **Postman**.
2. Click **Import** -> Select `Faculty_Management_System.postman_collection.json`.
3. Start the Spring Boot application on port `8080`.
4. Execute the imported requests:
   - `Get All Faculty`: Sends `GET http://localhost:8080/faculty`
   - `Add Faculty`: Sends `POST http://localhost:8080/faculty` with valid JSON body.
