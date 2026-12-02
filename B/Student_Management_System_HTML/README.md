# Assignment 6 – Student Management System

**Topic / Original Level:** Node.js, Express.js, HTML, CRUD and HTTP Status Codes  
**Default Port:** 3000  

---

## 📌 Project Overview
This project contains solutions for all 5 questions of **Assignment 6 – Student Management System**.
All servers run with Node.js and Express.js on Port 3000.

---

## 📂 Files Included
```text
Assignment_06_Student_Management_System_HTML/
├── package.json
├── README.md
├── employee.js  # Question 1 – Employee Management System
├── faculty.js  # Question 2 – Faculty Management System
├── customer.js  # Question 3 – Customer Management System
├── department.js  # Question 4 – Department Management System
├── course.js  # Question 5 – Course Management System
```

---

## 🚀 How to Run
```bash
cd Assignment_06_Student_Management_System_HTML
node <filename>.js
```
Example:
```bash
node employee.js
```

---

## 📝 Questions & API Specifications

> 🌐 **HTML Interface:** Visit `http://localhost:3000/` in your browser to view the interactive management system with live table, forms, and CRUD operations!

### 🔹 Question 1 – Employee Management System (`employee.js`)
**Endpoint:** `/api/employees`  
**Fields:** ID, Name, Department, Salary

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/employees` | `200` |
| `GET` | `/api/employees/:id` | `200` / `404` |
| `POST` | `/api/employees` | `201` |
| `PUT` | `/api/employees/:id` | `200` / `404` |
| `PATCH` | `/api/employees/:id` | `200` / `404` |
| `DELETE` | `/api/employees/:id` | `200` / `404` |

---

### 🔹 Question 2 – Faculty Management System (`faculty.js`)
**Endpoint:** `/api/faculty`  
**Fields:** ID, Name, Department, Designation

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/faculty` | `200` |
| `GET` | `/api/faculty/:id` | `200` / `404` |
| `POST` | `/api/faculty` | `201` |
| `PUT` | `/api/faculty/:id` | `200` / `404` |
| `PATCH` | `/api/faculty/:id` | `200` / `404` |
| `DELETE` | `/api/faculty/:id` | `200` / `404` |

---

### 🔹 Question 3 – Customer Management System (`customer.js`)
**Endpoint:** `/api/customers`  
**Fields:** ID, Name, Email, Mobile

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/customers` | `200` |
| `GET` | `/api/customers/:id` | `200` / `404` |
| `POST` | `/api/customers` | `201` |
| `PUT` | `/api/customers/:id` | `200` / `404` |
| `PATCH` | `/api/customers/:id` | `200` / `404` |
| `DELETE` | `/api/customers/:id` | `200` / `404` |

---

### 🔹 Question 4 – Department Management System (`department.js`)
**Endpoint:** `/api/departments`  
**Fields:** ID, Department Name, HOD, Total Faculty

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/departments` | `200` |
| `GET` | `/api/departments/:id` | `200` / `404` |
| `POST` | `/api/departments` | `201` |
| `PUT` | `/api/departments/:id` | `200` / `404` |
| `PATCH` | `/api/departments/:id` | `200` / `404` |
| `DELETE` | `/api/departments/:id` | `200` / `404` |

---

### 🔹 Question 5 – Course Management System (`course.js`)
**Endpoint:** `/api/courses`  
**Fields:** ID, Name, Duration, Fees

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/courses` | `200` |
| `GET` | `/api/courses/:id` | `200` / `404` |
| `POST` | `/api/courses` | `201` |
| `PUT` | `/api/courses/:id` | `200` / `404` |
| `PATCH` | `/api/courses/:id` | `200` / `404` |
| `DELETE` | `/api/courses/:id` | `200` / `404` |

---

## 🎯 Exam & Viva Quick Tips
1. **Status Code 200**: Standard response for successful HTTP requests.
2. **Status Code 201**: Request succeeded and led to the creation of a new resource.
3. **Status Code 400**: Client error due to malformed request syntax or validation error.
4. **Status Code 404**: The requested resource was not found on the server.
5. **Middleware**: Function with signature `(req, res, next)` or `(err, req, res, next)` for error handling.