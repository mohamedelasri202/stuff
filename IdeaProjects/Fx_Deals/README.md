# FX Deals Data Warehouse

A robust Spring Boot application designed to ingest and store Foreign Exchange (FX) deals into a PostgreSQL data warehouse. This project was built for the ProgressSoft technical assessment, focusing on data integrity, professional logging, and containerized deployment.

## 🚀 Quick Start
This project is fully dockerized. You do not need to have Java or PostgreSQL installed on your machine to run it.

### Prerequisites
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (Must be running)
- [Make](https://www.gnu.org/software/make/) (Standard on Linux/Mac; use 'make' commands in PowerShell if installed)

### Running the Application
Open your terminal in the project root folder and run:

```bash
# Build the JAR, build the image, and start the App + Database
make up
#
## 🚀 Running the Application

The application will be available at:http://localhost:8080
```
## 🧪 Testing
```

The project includes "Respected Coverage" using JUnit 5, Mockito, and MockMvc

# Run all Unit tests (Service) and Integration tests (Controller)
make test

```
#### 📮 API Testing with Postman
```angular2html
You can test the deal ingestion process by sending a **POST** request using Postman (or any API client).

### 🔗 Endpoint : 
http://localhost:8080/api/deals/processDeal
Method: POST

Headers: Content-Type: application/json
```
## Sample Request Body (Valid)
``` 
{
"dealUniqueId": "FX-DEAL-001",
"fromCurrencyIsoCode": "USD",
"toCurrencyIsoCode": "JOD",
"dealTimestamp": "2026-02-26T15:00:00",
"dealAmount": 1500.50
}
```
## 🗄️ Database Configuration

- **Database Type:** PostgreSQL 15
- **Hibernate Strategy:** `update`  
  Ensures the database schema is updated automatically without losing historical records.
- **Environment Configuration:**  
  Database connection properties are externalized to support both:
    - 🐳 Docker environment
    - 💻 Local development (IntelliJ)

---

## 📁 Project Structure
```
 src/
├── main/java 
│ ├── controller # REST Controllers
│ ├── service # Business logic layer
│ ├── repository # JPA repositories
│ ├── dto # Data Transfer Objects
│ ├── mapper # MapStruct mappers
│ └── model # Entity models
│
└── test/java # Unit & Integration tests
```


### ⚙️ Configuration & Infrastructure

- **Dockerfile**  
  Multi-stage build:
    - Maven stage → builds the application
    - JRE stage → runs the application

- **docker-compose.yml**  
  Container orchestration for:
    - Spring Boot application
    - PostgreSQL database

- **Makefile**  
  Provides streamlined automation commands for developers.

- **pom.xml**  
  Maven configuration including:
    - Spring Boot 3.4.x
    - MapStruct
    - Lombok