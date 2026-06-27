# Employee Payroll Microservice System

Production-oriented Java 17 / Spring Boot 3.2 microservice system with Eureka discovery, Spring Cloud Gateway JWT validation, PostgreSQL-per-service persistence, Feign-based service calls, payroll calculation, tax/TDS, attendance, leave management, email notification, Docker, sample data, and focused unit tests.

## Architecture

```
Client -> API Gateway :8080 -> Eureka-discovered services
                         |-> employee-service :8081 -> employee_db
                         |-> attendance-service :8082 -> attendance_db
                         |-> payroll-service :8083 -> payroll_db
                         |     |-> employee-service
                         |     |-> attendance-service
                         |     |-> tax-service
                         |     |-> notification-service
                         |-> tax-service :8084 -> tax_db
                         |-> notification-service :8085 -> SMTP + iText PDF
Eureka Server :8761
```

## Tech Stack

Java 17, Spring Boot 3.2.12, Spring Cloud 2023.0.5, Spring Security 6, JJWT 0.11.5, Spring Data JPA, PostgreSQL, OpenFeign, Eureka, Spring Cloud Gateway, Lombok, MapStruct, JavaMailSender, iText 7, Docker Compose, JUnit 5, Mockito.

## Run Locally

1. Start PostgreSQL databases or run only the database containers from Docker Compose.
2. Build all services:
   ```bash
   mvn clean install
   ```
3. Start services in order: eureka-server, api-gateway, employee-service, attendance-service, tax-service, payroll-service, notification-service.
4. Use the gateway at `http://localhost:8080`.

## Run With Docker Compose

```bash
mvn clean install -DskipTests
docker compose up --build
```

## Default Credentials

All sample users use password `password`.

| Username | Role |
| --- | --- |
| admin | ADMIN |
| hr | HR |
| employee | EMPLOYEE |

## JWT

`POST /api/auth/login` returns a JWT signed by employee-service. API Gateway validates the token for all non-public routes and forwards `X-Emp-Id`, `X-Role`, and `X-Username` headers. Downstream services enforce roles from those headers.

## Main Endpoints

Auth: `POST /api/auth/register`, `POST /api/auth/login`

Employees: `POST /api/employees`, `GET /api/employees`, `GET /api/employees/{id}`, `PUT /api/employees/{id}`, `DELETE /api/employees/{id}`, `GET /api/employees/department/{dept}`

Attendance and leaves: `POST /api/attendance/mark`, `GET /api/attendance/{empId}/monthly`, `GET /api/attendance/{empId}/summary`, `POST /api/leaves/apply`, `PUT /api/leaves/{id}/approve`, `GET /api/leaves/{empId}`, `GET /api/leaves/{empId}/balance`

Payroll: `POST /api/payroll/generate`, `GET /api/payroll/{empId}/history`, `GET /api/payroll/{empId}/{month}/{year}`, `GET /api/payroll/report/{month}/{year}`, `PUT /api/payroll/{id}/status`

Tax: `POST /api/tax/calculate`, `GET /api/tax/{empId}/annual`, `GET /api/tax/{empId}/monthly-tds`, `GET /api/tax/config/{regime}`

Notification: `POST /api/notify/payslip`, `POST /api/notify/custom`

## Sample Requests

Login:
```json
{ "username": "admin", "password": "password" }
```

Create employee:
```json
{
  "firstName": "Neha",
  "lastName": "Rao",
  "email": "neha.rao@example.com",
  "department": "Engineering",
  "designation": "Developer",
  "dateOfJoining": "2026-01-15",
  "baseSalary": 80000,
  "panNumber": "ABCDE1234F"
}
```

Generate payroll:
```json
{ "month": 6, "year": 2026 }
```

## Payroll Formula

Basic = base salary * 40%; HRA = basic * 20%; special allowance = base salary * 30%; gross = earnings + bonus + overtime. PF = basic * 12%; ESI = 0.75% of gross only when gross <= 21000; TDS comes from tax-service; LOP = per-day salary * LOP days. Net salary = gross - total deductions.
