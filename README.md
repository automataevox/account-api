# Account API

Production-ready account management microservice built with Spring Boot 3.

## 🚀 Highlights
- **CRUD + lifecycle controls** for customer accounts (create, read, block, activate, delete, email update).
- **Transactional service layer** backed by Spring Data JPA and an in-memory H2 database for tests.
- **Global error handling** returning structured JSON payloads for domain and validation errors.
- **Ready-to-run tests** covering happy paths and critical validation flows with `@DataJpaTest`.

## 🛠️ Tech Stack
- Java 21
- Spring Boot 3 (Web, Data JPA, Validation)
- H2 (tests) / configurable SQL database
- Maven
- JUnit 5

## 📦 Project Structure
```
src/
├── main
│   ├── java/com/example/account
│   │   ├── controller      # REST endpoints
│   │   ├── service         # Transactional business logic
│   │   ├── domain          # JPA entities & enums
│   │   ├── repository      # Spring Data repositories
│   │   ├── dto             # Request/response payloads
│   │   └── exception       # Domain exceptions + advice
│   └── resources
│       └── application.yaml
└── test/java/com/example/account
    └── service             # Focused service tests
```

## ✅ Prerequisites
- Java 21 (`sdk install java 21.0.x-open`)
- Maven 3.9+

## ▶️ Running Locally
```bash
./mvnw spring-boot:run
```
Application starts on `http://localhost:8080`.

### Configuration
Adjust datasource settings in `src/main/resources/application.yaml` to point at your database. For interviews/demos the default H2 setup is sufficient.

## 🧪 Testing
```bash
./mvnw test
```
Key coverage:
- Account creation, duplicate detection, and lifecycle transitions.
- Repository interaction via `@DataJpaTest` slice.

## 🌐 REST API
| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/accounts/create` | Create a new account from `email`. |
| `GET` | `/accounts/{id}` | Fetch a single account. |
| `GET` | `/accounts/all` | List all accounts. |
| `PATCH` | `/accounts/block/{id}` | Mark account as `BLOCKED`. |
| `PATCH` | `/accounts/activate/{id}` | Mark account as `ACTIVE`. |

**Example request**
```http
POST /accounts/create
Content-Type: application/json

{
  "email": "test@example.com"
}
```

**Success response**
```json
{
  "id": "40d4e4f0-6c94-4d5a-9d60-01a176ddbe6f",
  "email": "test@example.com",
  "status": "ACTIVE",
  "createdAt": "2026-01-15T09:30:12.123456",
  "balance": 0
}
```

### Error Contract
All errors emit `ErrorResponse` payloads:
```json
{
  "status": 400,
  "error": "INVALID_ACCOUNT_STATE",
  "message": "Account is already blocked",
  "timestamp": "2026-01-15T09:31:00.000",
  "messsage": "Account is already blocked" // legacy field; slated for cleanup
}
```

## 📐 Design Notes
- **Entity-first modeling:** `Account` entity encapsulates lifecycle fields (status, balance, timestamps).
- **Service guards:** prevents invalid transitions (double block/activate) and duplicate emails via custom exceptions.
- **Exception advice:** keeps controller code lean while enforcing consistent JSON error responses.

## 📚 Useful Commands
| Task | Command |
|------|---------|
| Clean + build | `./mvnw clean verify` |
| Run app | `./mvnw spring-boot:run` |
| Format (if using Spotless/Checkstyle) | `./mvnw spotless:apply` |
