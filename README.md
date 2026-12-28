# Address Service

A Spring Boot microservice responsible for managing student address information. It exposes REST APIs consumed by Student Service.

## Architecture

| Service | Port | Responsibility |
|---|---:|---|
| Student Service | 8080 | Student management |
| Address Service | 8081 | Address management |

Address Service exposes REST endpoints for creating, retrieving, updating, and deleting addresses.

## Technology Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Git

## Prerequisites

- Java 25
- MySQL
- Git
- Maven (or the included Maven Wrapper)

## Database Configuration

Create the database if it does not already exist:

```sql
CREATE DATABASE student_management;
```

Configure the following environment variables:

| Variable | Default Value |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/student_management` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `root` |
| `SERVER_PORT` | `8081` |

The Address Service manages address records in `address_table`.

The intended relationship is:

```text
student_table
-------------
id (Primary Key)
first_name
last_name
email

        |
        | 1 : 1 (if one address per student)
        |
        v

address_table
-------------
id (Primary Key)
student_id (Foreign Key)
city
state
country
pincode
```

The foreign key is maintained in the database, referencing `student_table.id`.

## Running the Application

Start MySQL and ensure the database is available.

Run:

```bash
./mvnw spring-boot:run
```

The application will be available at:

`http://localhost:8081`

## REST API

Base URL:

`http://localhost:8081/api/addresses`

### 1. Create Address

**POST** `/api/addresses`

Request:

```json
{
  "studentId": 1,
  "city": "Hyderabad",
  "state": "Telangana",
  "country": "India",
  "pincode": "500081"
}
```

Expected response: `201 Created`

```json
{
  "id": 1,
  "studentId": 1,
  "city": "Hyderabad",
  "state": "Telangana",
  "country": "India",
  "pincode": "500081"
}
```

### 2. Get Address by ID

**GET** `/api/addresses/{id}`

Example:

`GET /api/addresses/1`

Expected response: `200 OK`

### 3. Get Address by Student ID

**GET** `/api/addresses/student/{studentId}`

Example:

`GET /api/addresses/student/1`

Expected response: `200 OK`

### 4. Update Address

**PUT** `/api/addresses/{id}`

Request:

```json
{
  "studentId": 1,
  "city": "Bengaluru",
  "state": "Karnataka",
  "country": "India",
  "pincode": "560001"
}
```

Expected response: `200 OK`

### 5. Delete Address

**DELETE** `/api/addresses/{id}`

Expected response: `204 No Content`

## Error Handling

| HTTP Status | Description |
|---|---|
| 400 | Invalid request data |
| 404 | Address not found |
| 500 | Internal server error |

## Build and Test

Run tests:

```bash
./mvnw test
```

Build the application:

```bash
./mvnw clean package
```

## Future Enhancements

- Docker containerization
- Docker Compose
- GitHub Actions CI/CD
- Kubernetes deployment using Minikube
- Kubernetes deployment using AWS EKS
- API Gateway integration
- Centralized logging and monitoring

## Related Repository

Student Service: `https://github.com/HarishKokkula/Student-Service`

---

**Project:** Student and Address Microservices  
**Service:** Address Service