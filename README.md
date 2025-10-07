# ChetanRestApi

A Spring Boot REST API for managing employees with HATEOAS support, input validation, exception handling, and AOP-based logging.

## 🚀 Features
- ✅ CRUD operations for Employee entity
- 🔗 HATEOAS links for hypermedia-driven responses
- 🛡️ Input validation using annotations
- ⚠️ Centralized exception handling
- 📜 Swagger UI for interactive API documentation
- 📊 AOP logging for request tracking and observability

## 📮 Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/employees` | Save employee |
| GET    | `/api/employees/getall` | Get all employees |
| GET    | `/api/employees/{id}` | Get employee by ID |
| PUT    | `/api/employees/{id}` | Update employee |
| PATCH  | `/api/employees/{id}` | Partial update |
| DELETE | `/api/employees/{id}` | Delete employee |

## 🧪 Run Locally

```bash
git clone https://github.com/your-username/ChetanRestApi.git
cd ChetanRestApi
mvn spring-boot:run

## 📸 Screenshots

### Swagger UI Preview
![Swagger UI](images/swagger-ui.png)  
_Interactive documentation showing all available endpoints._

### Postman Test Example
![Postman Create Employee](images/postman-create.png)  
_Example POST request with validation and response._

## 🛠️ Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Spring HATEOAS
- Swagger (springdoc-openapi or Springfox)
- Maven

## 📦 Future Enhancements
- JWT-based authentication
- Role-based access control
- Pagination and filtering
- Dockerization

## 🧾 License
This project is licensed under the MIT License.