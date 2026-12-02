# Assignment 9 – Employee Management System Using HTML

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
  "name": "Kunal Deshmukh",
  "course": "B.Sc Computer",
  "marks": 88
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
  "name": "Kunal Deshmukh",
  "course": "M.Sc Computer",
  "marks": 94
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
  "marks": 96
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/students/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Product Management System (`product.js`)
* **Base Endpoint:** `http://localhost:3000/api/products`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 201,
  "name": "Smart Watch Ultra",
  "category": "Wearables",
  "price": 4999
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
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
* **URL:** `http://localhost:3000/api/products/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 201,
  "name": "Smart Watch Ultra 2",
  "category": "Wearables",
  "price": 5499
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/products/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 4799
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/products/1`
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
  "name": "Dr. Ajay Bhalerao",
  "department": "AI & DS",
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
  "name": "Dr. Ajay Bhalerao",
  "department": "AI & DS",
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
  "designation": "Director"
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
  "name": "Manish Gupta",
  "email": "manish@example.com",
  "mobile": "9811223344"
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
  "name": "Manish Gupta",
  "email": "manish.gupta@corp.com",
  "mobile": "9811223344"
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
  "mobile": "9822334455"
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/customers/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Course Management System (`course.js`)
* **Base Endpoint:** `http://localhost:3000/api/courses`

#### 1. POST - Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/courses`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 501,
  "name": "Full Stack Web Development",
  "duration": "6 Months",
  "fees": 45000
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/courses`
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
* **URL:** `http://localhost:3000/api/courses/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 501,
  "name": "Full Stack MERN Master",
  "duration": "8 Months",
  "fees": 55000
}
```
* **Expected Status:** `200 OK`

#### 4. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/courses/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "fees": 50000
}
```
* **Expected Status:** `200 OK`

#### 5. DELETE Record (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/courses/1`
* **Expected Status:** `200 OK`

---
