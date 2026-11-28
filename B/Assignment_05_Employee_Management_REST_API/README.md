# Assignment 5 – Employee Management REST API

**Topic / Concepts:** Employee Array, Minimum 5 Records, Express CRUD API  
**Port:** 3000  

---

## 📌 Project Overview
Each file initializes an array with **at least 5 pre-populated records**.
Below is the **exact JSON payload** to copy-paste into **Postman** for all 5 questions.

---

## 📂 Project Structure
```text
Assignment_05_Employee_Management_REST_API/
├── node_modules/
├── package.json
├── README.md
├── faculty.js       # Q1: Faculty Management (Min 5 records)
├── customers.js     # Q2: Customer Management (Min 5 records)
├── departments.js   # Q3: Department Management (Min 5 records)
├── staff.js         # Q4: Hospital Staff Management (Min 5 records)
└── collegeStaff.js  # Q5: College Staff Management (Min 5 records)
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Faculty Management REST API (`faculty.js`)
* **Base Endpoint:** `http://localhost:3000/api/faculty`

#### 1. GET All Records (Shows at least 5 initial records)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/faculty`
* **Expected Status:** `200 OK`

#### 2. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Prof. Deepak Jadhav",
  "department": "Civil Engineering",
  "designation": "Assistant Professor",
  "salary": 68000
}
```
* **Expected Status:** `201 Created`

#### 3. PUT (Update Record)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Dr. Deepak Jadhav",
  "department": "Civil Engineering",
  "designation": "Associate Professor",
  "salary": 82000
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "salary": 85000
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Customer Management REST API (`customers.js`)
* **Base Endpoint:** `http://localhost:3000/api/customers`

#### 1. GET All Records (Shows at least 5 initial records)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/customers`
* **Expected Status:** `200 OK`

#### 2. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/customers`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Neha Kulkarni",
  "email": "neha.kulkarni@example.com",
  "phone": "9823456789",
  "city": "Nashik"
}
```
* **Expected Status:** `201 Created`

#### 3. PUT (Update Record)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/customers/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Neha Kulkarni-Shah",
  "email": "neha.shah@example.com",
  "phone": "9823456789",
  "city": "Mumbai"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/customers/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "city": "Pune"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/customers/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Department Management REST API (`departments.js`)
* **Base Endpoint:** `http://localhost:3000/api/departments`

#### 1. GET All Records (Shows at least 5 initial records)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/departments`
* **Expected Status:** `200 OK`

#### 2. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/departments`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Artificial Intelligence",
  "hod": "Dr. P. V. Rao",
  "totalEmployees": 15,
  "location": "Innovation Block"
}
```
* **Expected Status:** `201 Created`

#### 3. PUT (Update Record)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/departments/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "AI & Data Science",
  "hod": "Dr. P. V. Rao",
  "totalEmployees": 22,
  "location": "Innovation Tower"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/departments/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "totalEmployees": 25
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/departments/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Hospital Staff Management REST API (`staff.js`)
* **Base Endpoint:** `http://localhost:3000/api/staff`

#### 1. GET All Records (Shows at least 5 initial records)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/staff`
* **Expected Status:** `200 OK`

#### 2. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/staff`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Kavita Shinde",
  "role": "Staff Nurse",
  "department": "Emergency",
  "shift": "Rotational"
}
```
* **Expected Status:** `201 Created`

#### 3. PUT (Update Record)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/staff/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Kavita Shinde",
  "role": "Senior Nursing Officer",
  "department": "ICU",
  "shift": "Morning"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/staff/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "shift": "Night"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/staff/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – College Staff Management REST API (`collegeStaff.js`)
* **Base Endpoint:** `http://localhost:3000/api/collegeStaff`

#### 1. GET All Records (Shows at least 5 initial records)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/collegeStaff`
* **Expected Status:** `200 OK`

#### 2. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/collegeStaff`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Ajay Thorat",
  "role": "Store Keeper",
  "department": "Central Stores",
  "experience": "4 years"
}
```
* **Expected Status:** `201 Created`

#### 3. PUT (Update Record)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/collegeStaff/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Ajay Thorat",
  "role": "Senior Store Officer",
  "department": "Purchase & Stores",
  "experience": "5 years"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/collegeStaff/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "experience": "6 years"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/collegeStaff/1`
* **Expected Status:** `200 OK`

---
