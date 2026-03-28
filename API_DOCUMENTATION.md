# Private Family Assistant API Documentation

## Quick Start

### Access Swagger UI
Once the application is running, visit:
```
http://localhost:8080/api/swagger-ui.html
```

### Access OpenAPI JSON
```
http://localhost:8080/api/v1/api-docs
```

---

## Authentication

The API uses **JWT (JSON Web Token)** Bearer authentication.

### Step 1: Get JWT Token via Login

**Endpoint:** `POST /api/v1/auth/login`

**Request:**
```json
{
  "email": "user@example.com",
  "password": "yourPassword123"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "user": {
      "id": 1,
      "email": "user@example.com",
      "firstName": "John",
      "lastName": "Doe",
      "role": "FAMILY_OWNER"
    }
  }
}
```

### Step 2: Use Token in Requests

Add the token to the `Authorization` header:
```
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
```

---

## API Endpoints

### 1. **Authentication** (`/api/v1/auth`)
- `POST /login` - User login (public)
- `POST /register` - User registration (public)

### 2. **Families** (`/api/v1/families`)
- `GET /` - List all families
- `POST /` - Create new family
- `GET /{id}` - Get family details
- `PUT /{id}` - Update family
- `DELETE /{id}` - Delete family

### 3. **Expenses** (`/api/v1/families/{familyId}/expenses`)
- `GET /` - List expenses
- `POST /` - Create expense
- `GET /{id}` - Get expense details
- `PUT /{id}` - Update expense
- `DELETE /{id}` - Delete expense

### 4. **Tasks** (`/api/v1/families/{familyId}/tasks`)
- `GET /` - List tasks
- `POST /` - Create task
- `GET /{id}` - Get task details
- `PUT /{id}` - Update task
- `DELETE /{id}` - Delete task

### 5. **Health Metrics** (`/api/v1/families/{familyId}/health-metrics`)
- `GET /` - List health metrics
- `POST /` - Record health metric
- `GET /{id}` - Get metric details
- `PUT /{id}` - Update metric
- `DELETE /{id}` - Delete metric

### 6. **Documents** (`/api/v1/families/{familyId}/documents`)
- `GET /` - List documents
- `POST /` - Upload document
- `GET /{id}` - Get document details
- `DELETE /{id}` - Delete document

### 7. **Reminders** (`/api/v1/families/{familyId}/reminders`)
- `GET /` - List reminders
- `POST /` - Create reminder
- `GET /{id}` - Get reminder details
- `PUT /{id}` - Update reminder
- `DELETE /{id}` - Delete reminder

---

## Database Schema

### Tables
- `users` - User accounts with roles
- `families` - Family groups
- `expenses` - Financial transactions
- `tasks` - Task management
- `health_metrics` - Health tracking
- `documents` - File storage
- `reminders` - Event reminders

All tables support:
- Auto-incrementing BIGINT primary keys
- Created/updated timestamps
- Soft deletes where applicable

---

## Security

### Roles
- `FAMILY_OWNER` - Owns a family, full access
- `FAMILY_MEMBER` - Member of a family, limited access
- `ADMIN` - System administrator
- `GUEST` - Read-only access

### Endpoints Security
- **Public:** `/auth/login`, `/auth/register`, `/swagger-ui/**`, `/v1/api-docs/**`
- **Authenticated:** All `/api/v1/**` endpoints (require valid JWT)

---

## Error Handling

All responses follow a consistent format:

**Success (200):**
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... }
}
```

**Error (4xx/5xx):**
```json
{
  "success": false,
  "message": "Error message",
  "errors": [
    {
      "field": "email",
      "message": "Invalid email format",
      "code": "VALIDATION_ERROR"
    }
  ]
}
```

---

## Testing with cURL

### Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password123"}'
```

### Get Families (with token)
```bash
curl -X GET http://localhost:8080/api/v1/families \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Create Family
```bash
curl -X POST http://localhost:8080/api/v1/families \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "name": "Smith Family",
    "description": "Our family",
    "address": "123 Main St",
    "phoneNumber": "555-1234"
  }'
```

---

## Configuration

- **Server Port:** 8080
- **Base Path:** `/api`
- **API Version:** `v1`
- **Database:** MySQL 8.0.45
- **Dialect:** MySQLDialect
- **DDL-Auto:** update (dev), validate (prod)

---

## Running the Application

```bash
cd E:\private-family-assistant-app
mvnw.cmd spring-boot:run -DskipTests
```

Access at: `http://localhost:8080/api/swagger-ui.html`


