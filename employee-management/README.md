# Employee Management System

Stack: Java 21, Spring Boot 3.5, Spring Web REST API, Spring Data JPA/Hibernate, PostgreSQL, HTML, CSS, JavaScript, Bootstrap and Maven.

## Run in IntelliJ IDEA
1. Extract this ZIP.
2. Open IntelliJ IDEA → File → Open and select the extracted `employee-management` folder containing `pom.xml`.
3. Set Project SDK to JDK 21 (File → Project Structure → Project).
4. Allow Maven dependencies to download.
5. In PostgreSQL/pgAdmin, run `CREATE DATABASE employee_db;`.
6. Open `src/main/resources/application.properties` and set `spring.datasource.password` to your local PostgreSQL password if it is not `postgres`.
7. Run `EmployeeManagementApplication.java`.
8. Open http://localhost:8080/

## Database defaults
URL: `jdbc:postgresql://localhost:5432/employee_db`
Username: `postgres`
Password: `postgres` (change this to your local password).

You can alternatively configure environment variables: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`.

## APIs
- POST `/api/employees`
- GET `/api/employees`
- GET `/api/employees/{id}`
- PUT `/api/employees/{id}`
- DELETE `/api/employees/{id}`
- GET `/api/employees/search?keyword=rahul`
- GET `/api/employees/department/IT`

Bootstrap is loaded from jsDelivr CDN, so internet access is needed for frontend styling and modal behavior. This is a learning/resume starter; add authentication, authorization, pagination and production configuration before deployment.
