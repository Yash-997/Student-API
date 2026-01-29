# 🎓 Student REST API (Spring Boot)

A simple RESTful API built using **Spring Boot**, **Spring Data JPA**, and **MySQL** to manage student records.  
This project demonstrates CRUD operations, REST principles, and database integration.

---

## 🚀 Features
- Create a student
- Get all students
- Get student by ID
- Update student name (PATCH)
- Update student email (PATCH)
- Delete a student

---

## 🛠 Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

---

## 📌 API Endpoints

| Method | Endpoint | Description |
|------|--------|------------|
| POST | `/students` | Create a new student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PATCH | `/students/{id}/name` | Update student name |
| PATCH | `/students/{id}/email` | Update student email |
| DELETE | `/students/{id}` | Delete a student |

---

## 📥 Sample Request

### Create Student (POST `/students`)
```json
{
  "name": "Yash Dabahade",
  "email": "yash.dabahade@gmail.com"
}
