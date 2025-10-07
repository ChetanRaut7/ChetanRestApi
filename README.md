# ChetanRestApi

A Spring Boot REST API for managing employees with HATEOAS support.

## Features
- CRUD operations
- HATEOAS links
- Swagger UI
- Validation
- AOP logging

## Endpoints
- `POST /api/employees` – Save employee
- `GET /api/employees/getall` – Get all employees
- `GET /api/employees/{id}` – Get employee by ID
- `PUT /api/employees/{id}` – Update employee
- `PATCH /api/employees/{id}` – Partial update
- `DELETE /api/employees/{id}` – Delete employee

## Run Locally
```bash
mvn spring-boot:run