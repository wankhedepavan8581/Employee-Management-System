# Employee Management System (EMS)

A comprehensive Employee Management System developed using Java, Spring Boot, Spring Security, JWT Authentication, and Oracle Database.

The application helps organizations manage employee information, departments, roles, attendance, leave requests, salaries, payroll, and projects through a centralized system.

## Technologies Used

- **Programming Language:** Java 21
- **Backend Framework:** Spring Boot 3.5.4
- **Web:** Spring MVC, REST APIs
- **Security:** Spring Security, JWT Authentication
- **ORM:** Spring Data JPA, Hibernate
- **Database:** Oracle Database 21c XE
- **Build Tool:** Maven
- **API Documentation:** Swagger / OpenAPI
- **Template Engine:** Thymeleaf
- **Frontend:** HTML, CSS, JavaScript
- **Other Tools:** Lombok, Bean Validation, Eclipse IDE

## Key Features

### 1. Authentication and Authorization
- Secure login and authentication.
- JWT-based authentication for REST APIs.
- Role-based access control.
- Password encryption.

### 2. Employee Management
- Add, update, view, and manage employees.
- Manage employee details and addresses.
- Employee profile management.

### 3. Department and Role Management
- Create and manage departments.
- Assign roles to employees.
- Manage employee permissions.

### 4. Attendance Management
- Record employee attendance.
- Track attendance status.
- Manage employee check-in and check-out.

### 5. Leave Management
- Apply for leave.
- Approve or reject leave requests.
- Track leave status.

### 6. Salary and Payroll Management
- Manage employee salary information.
- Generate payroll records.
- Calculate salary, bonuses, deductions, and net salary.

### 7. Project Management
- Create and manage projects.
- Assign employees to projects.
- Track employee project assignments.

### 8. Dashboard
- View employee and department summaries.
- Access role-based dashboards.

## Project Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Transfers data between application layers.
- **Mapper:** Converts entities and DTOs.
- **Security:** Handles authentication and authorization.
- **Exception:** Centralized exception handling.
- **Config:** Application configuration.

## Project Structure

```text
src/main/java/com/ems/
    config/
    controller/
    dto/
    entity/
    enums/
    exception/
    mapper/
    repository/
    security/
    service/

src/main/resources/
    static/
        css/
        js/
        images/
    templates/
    application.properties
    application-dev.properties
```

## Database Configuration

This project uses Oracle Database 21c XE.

Configure the following environment variables before running the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

The development configuration reads these values from environment variables.

## How to Run the Project

### Prerequisites

- Java 21
- Maven
- Oracle Database 21c XE
- Eclipse IDE or another Java IDE

### Steps

1. Clone the repository:

```bash
git clone https://github.com/wankhedepavan8581/Employee-Management-System.git
```

2. Open the project in Eclipse as an existing Maven project.

3. Configure the required environment variables:

```text
DB_URL=jdbc:oracle:thin:@localhost:1521:xe
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
JWT_SECRET=your_secure_jwt_secret
```

4. Run the Spring Boot application.

5. Open the application:

```text
http://localhost:8080
```

## API Documentation

Swagger UI is used to explore and test REST APIs.

After starting the application, open:

```text
http://localhost:8080/swagger-ui/index.html
```

## Future Enhancements

- Automated testing and test coverage improvements.
- Deployment to a cloud platform.
- Additional reporting and analytics features.

## Author

**Pavan Wankhede**

GitHub: [@wankhedepavan8581](https://github.com/wankhedepavan8581)

---

If you find this project useful, feel free to explore the repository and its implementation.
