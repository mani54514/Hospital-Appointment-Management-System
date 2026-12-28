# API Testing Plan

**Student:** Lovepreet  
**Roll No.:** 24100110058  
**Project:** Hospital Appointment Management System

This document is a proposed test plan. The cases below have not been executed against a running server; status codes are expected outcomes, not observed results.

| # | Scenario | Endpoint | Expected |
|---:|---|---|---|
| 1 | Register patient with valid details | POST /api/patients | 201 |
| 2 | List patients | GET /api/patients | 200 |
| 3 | Retrieve existing patient | GET /api/patients/1 | 200 |
| 4 | Retrieve missing patient | GET /api/patients/999 | 404 |
| 5 | Add doctor | POST /api/doctors | 201 |
| 6 | List doctors | GET /api/doctors | 200 |
| 7 | Filter doctors by department | GET /api/doctors/department/Cardiology | 200 |
| 8 | Retrieve existing doctor | GET /api/doctors/1 | 200 |
| 9 | Retrieve missing doctor | GET /api/doctors/999 | 404 |
| 10 | Book appointment with valid IDs | POST /api/appointments/book?patientId=1&doctorId=1 | 201 |
| 11 | List appointments | GET /api/appointments | 200 |
| 12 | Retrieve appointment | GET /api/appointments/1 | 200 |
| 13 | List patient's appointments | GET /api/appointments/patient/1 | 200 |
| 14 | Query doctor's appointments by date | GET /api/appointments/doctor/1?date=2027-01-10 | 200 |
| 15 | Cancel appointment | PATCH /api/appointments/1/cancel | 200 |
| 16 | Book with unknown patient ID | POST /api/appointments/book?patientId=999&doctorId=1 | 404 |
| 17 | Book with unknown doctor ID | POST /api/appointments/book?patientId=1&doctorId=999 | 404 |
| 18 | Submit invalid patient email | POST /api/patients | 400 |
| 19 | Submit appointment date in the past | POST /api/appointments/book | 400 |
| 20 | Book an already occupied doctor slot | POST /api/appointments/book | 409 |

## How to execute
1. Start the application using `mvn spring-boot:run`.
2. Create a patient and doctor first; use their returned IDs in appointment requests.
3. Execute each endpoint using Postman or curl.
4. Record actual response body, status, and date/time in a separate execution log.

No live API execution evidence is included in this project bundle.
