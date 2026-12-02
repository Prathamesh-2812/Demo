# Assignment 8 – Product Management System Using HTML

**Topic / Concepts:** HTML, Express, CRUD, Validation, Error Handling and Middleware  
**Port:** 3000  

---

## 📌 Project Overview
Provides complete REST API endpoints with:
- **Centralized Error Handling Middleware:** `app.use((err, req, res, next) => ...)`
- **Validation:** Missing required fields reject with **HTTP 400 Bad Request**.
- **Interactive HTML UI:** Served at `http://localhost:3000/`.

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Management System (`student.js`)
* **Base Endpoint:** `http://localhost:3000/api/students`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 101,
  "name": "Akash More",
  "course": "BCA",
  "marks": 85
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response via Middleware:**
```json
{
  "success": false,
  "status": 400,
  "message": "Valid numeric ID is required., name is required..."
}
```

#### 3. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/students/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 101,
  "name": "Akash More",
  "course": "MCA",
  "marks": 92
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/students/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "marks": 95
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/students/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Employee Management System (`employee.js`)
* **Base Endpoint:** `http://localhost:3000/api/employees`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 201,
  "name": "Naveen Rao",
  "department": "Operations",
  "salary": 54000
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response via Middleware:**
```json
{
  "success": false,
  "status": 400,
  "message": "Valid numeric ID is required., name is required..."
}
```

#### 3. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/employees/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 201,
  "name": "Naveen Rao",
  "department": "Management",
  "salary": 65000
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/employees/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "salary": 68000
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/employees/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Faculty Management System (`faculty.js`)
* **Base Endpoint:** `http://localhost:3000/api/faculty`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 301,
  "name": "Dr. Sandeep Patil",
  "department": "Civil",
  "designation": "Professor"
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response via Middleware:**
```json
{
  "success": false,
  "status": 400,
  "message": "Valid numeric ID is required., name is required..."
}
```

#### 3. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 301,
  "name": "Dr. Sandeep Patil",
  "department": "Civil",
  "designation": "HOD"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "designation": "Dean"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/faculty/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Customer Management System (`customer.js`)
* **Base Endpoint:** `http://localhost:3000/api/customers`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/customers`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 401,
  "name": "Pooja Hegde",
  "email": "pooja@example.com",
  "mobile": "9819012345"
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/customers`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response via Middleware:**
```json
{
  "success": false,
  "status": 400,
  "message": "Valid numeric ID is required., name is required..."
}
```

#### 3. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/customers/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 401,
  "name": "Pooja Hegde",
  "email": "pooja.work@example.com",
  "mobile": "9819012345"
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/customers/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "mobile": "9922012345"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/customers/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Department Management System (`department.js`)
* **Base Endpoint:** `http://localhost:3000/api/departments`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/departments`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 501,
  "name": "Mechanical",
  "hod": "Dr. D. S. Pawar",
  "totalFaculty": 16
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/departments`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response via Middleware:**
```json
{
  "success": false,
  "status": 400,
  "message": "Valid numeric ID is required., name is required..."
}
```

#### 3. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/departments/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 501,
  "name": "Mechanical & Mechatronics",
  "hod": "Dr. D. S. Pawar",
  "totalFaculty": 20
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/departments/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "totalFaculty": 22
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/departments/1`
* **Expected Status:** `200 OK`

---
