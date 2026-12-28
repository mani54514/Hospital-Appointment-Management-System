# Hospital Appointment Management System

**Student:** Lovepreet  
**Roll Number:** 24100110058

A Spring Boot REST API for patient registration, doctor directory management, and hospital appointment booking. The application uses a layered structure with controllers, services, repositories, JPA entities, validation, and centralized exception handling.

## Technology Stack
- Java 21 and Spring Boot 3.5.6
- Spring Web, Spring Data JPA, Hibernate
- Jakarta Bean Validation
- H2 in-memory database
- Maven

## Run locally
```bash
mvn spring-boot:run
```
Application URL: `http://localhost:8080`  
H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:hospitaldb` (username `sa`, blank password).

## REST API

### Patients
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/patients` | Register a patient |
| GET | `/api/patients` | List all patients |
| GET | `/api/patients/{id}` | Get a patient by ID |

### Doctors
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/doctors` | Add a doctor |
| GET | `/api/doctors` | List all doctors |
| GET | `/api/doctors/{id}` | Get a doctor by ID |
| GET | `/api/doctors/department/{department}` | Filter doctors by department (case-insensitive) |

### Appointments
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/appointments/book?patientId=1&doctorId=1` | Book an appointment |
| GET | `/api/appointments` | List appointments |
| GET | `/api/appointments/{id}` | Get appointment details |
| GET | `/api/appointments/patient/{patientId}` | List appointments for a patient |
| GET | `/api/appointments/doctor/{doctorId}?date=2027-01-10` | List a doctor's appointments for a date |
| PATCH | `/api/appointments/{id}/cancel` | Cancel an appointment |

## Sample request bodies
Register patient:
```json
{"fullName":"Aman Sharma","email":"aman@example.com","phone":"+91 9876543210"}
```
Add doctor:
```json
{"fullName":"Dr. Meera Singh","department":"Cardiology","email":"meera@hospital.com"}
```
Book appointment:
```json
{"appointmentDate":"2027-01-10","appointmentTime":"10:30:00","reason":"Regular check-up"}
```

## Project-specific update
The doctor directory includes a department filter at `/api/doctors/department/{department}`. Department matching is case-insensitive, so `cardiology` and `Cardiology` return the same department results. The Java package namespace is `com.lovepreet.hospital`.

## Notes
The H2 database is in-memory, so data resets when the application restarts. This is an educational project, not a production-ready medical system. Production use would require authentication, authorization, audit logging, stronger privacy controls, and concurrency-safe appointment-slot constraints.
