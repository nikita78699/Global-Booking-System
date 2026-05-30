# Global Booking System

A Spring Boot backend service for managing course offerings, session scheduling, and parent bookings for a live-learning platform.

The system allows teachers to create offerings and sessions while enabling parents to browse and book offerings. It includes booking conflict detection, timezone-aware scheduling, and concurrency-safe booking operations.

---

# Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

# Features

## Teacher Features

- Create offerings
- Add sessions to offerings
- View teacher offerings

## Parent Features

- View available offerings
- Book offerings
- View booked offerings

## Business Rules

- Parents book an entire offering.
- Individual sessions cannot be booked separately.
- Duplicate bookings are prevented.
- Overlapping bookings are rejected.
- Session timestamps are stored in UTC.
- Booking operations are concurrency-safe.

---

# API Documentation

## API Summary

| Method | Endpoint | Description |
|----------|----------|-------------|
| POST | `/api/teachers/{teacherId}/offerings` | Create offering |
| POST | `/api/offerings/{offeringId}/sessions` | Add session |
| GET | `/api/teachers/{teacherId}/offerings` | Get teacher offerings |
| GET | `/api/offerings` | Get all offerings |
| POST | `/api/parents/{parentId}/bookings` | Book offering |
| GET | `/api/parents/{parentId}/bookings` | Get parent bookings |

---

## Create Offering

### Endpoint

```http
POST /api/teachers/{teacherId}/offerings
```

### Request Body

```json
{
  "courseId": 1,
  "title": "Saturday Batch",
  "teacherTimezone": "Asia/Kolkata"
}
```

### Response

```json
{
  "id": 1,
  "title": "Saturday Batch",
  "teacherTimezone": "Asia/Kolkata"
}
```

---

## Add Session

### Endpoint

```http
POST /api/offerings/{offeringId}/sessions
```

### Request Body

```json
{
  "start": "2026-06-06T18:00:00+05:30",
  "end": "2026-06-06T19:00:00+05:30"
}
```

### Response

```json
{
  "id": 1,
  "startTime": "2026-06-06T12:30:00Z",
  "endTime": "2026-06-06T13:30:00Z"
}
```

---

## Get Teacher Offerings

### Endpoint

```http
GET /api/teachers/{teacherId}/offerings
```

---

## Get All Offerings

### Endpoint

```http
GET /api/offerings
```

---

## Book Offering

### Endpoint

```http
POST /api/parents/{parentId}/bookings
```

### Request Body

```json
{
  "offeringId": 1
}
```

### Response

```json
{
  "id": 10,
  "offeringId": 1,
  "parentId": 2,
  "status": "BOOKED"
}
```

---

## Get Parent Bookings

### Endpoint

```http
GET /api/parents/{parentId}/bookings
```

---

# Database Schema Overview

## Entities

### Course

- id
- title
- description

### Teacher

- id
- name
- email

### Parent

- id
- name
- email
- timezone

### Offering

- id
- title
- teacherTimezone
- course_id
- teacher_id

### Session

- id
- offering_id
- start_time
- end_time

### Booking

- id
- parent_id
- offering_id
- created_at

---

# Entity Relationships

```text
Course (1) -------- (*) Offering

Teacher (1) ------- (*) Offering

Offering (1) ------ (*) Session

Parent (1) -------- (*) Booking

Offering (1) ------ (*) Booking
```

---

# Assumptions

- Teachers and parents already exist in the system.
- APIs for creating teachers and parents are out of scope.
- Session times are submitted with timezone offsets.
- All session times are stored in UTC.
- Multiple parents can book the same offering.
- Conflict detection is performed per parent.

---

# Concurrency Handling

The booking workflow uses pessimistic locking to prevent race conditions.

## Booking Flow

1. Lock existing parent bookings using `FOR UPDATE`.
2. Load sessions from existing bookings.
3. Load sessions from the offering being booked.
4. Check for overlapping session timings.
5. Create booking only if no conflicts exist.

## Benefits

- Prevents double booking.
- Maintains consistency during concurrent requests.
- Ensures serialized booking operations per parent.

---

# Timezone Handling

## Teacher Perspective

Teachers submit session times in their local timezone.

Example:

```text
2026-06-20T10:00:00+05:30
```

## Storage

The application converts timestamps to UTC before persistence.

Example:

```text
Input  : 2026-06-20T10:00:00+05:30
Stored : 2026-06-20T04:30:00Z
```

## Parent Perspective

Session times can be converted from UTC to the parent's configured timezone when displayed.

---

# Environment Variables / Configuration

Update the following properties in:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/global_booking
spring.datasource.username=root
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Running Locally

## Clone Repository

```bash
git clone <repository-url>
cd GlobalBookingSystem
```

## Create Database

```sql
CREATE DATABASE global_booking;
```

## Build Project

```bash
mvn clean install
```

## Run Application

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

# Postman Collection

The repository contains:

```text
GlobalBookingSystem.postman_collection.json
```

The collection includes:

- Create Offering
- Add Session
- Get Teacher Offerings
- Get All Offerings
- Book Offering
- Get Parent Bookings
- Booking Conflict Demonstration

---

# Future Improvements

- JWT Authentication
- Teacher & Parent Management APIs
- Booking Cancellation
- Swagger / OpenAPI Documentation
- Email Notifications
- Redis Caching
- Docker Support
- CI/CD Pipeline

---

# Author

**Nikita Singhal**

Backend Developer | Java | Spring Boot | MySQL