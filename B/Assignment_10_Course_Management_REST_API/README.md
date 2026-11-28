# Assignment 10 – Course Management REST API

**Topic / Concepts:** Express, Postman, CRUD, Validation, Invalid IDs and HTTP Status Codes  
**Port:** 3000  

---

## 📌 Expected HTTP Status Codes (Exam Standards):
- **200 – Success**: Successful GET, PUT, PATCH, DELETE operations.
- **201 – Created**: Successful POST creation.
- **400 – Invalid Request**: Validation error (missing fields) or non-numeric ID.
- **404 – Not Found**: Resource ID does not exist.

---

## 📂 Project Structure
```text
Assignment_10_Course_Management_REST_API/
├── node_modules/
├── package.json
├── README.md
├── student.js   # Question 1: Student Management REST API
├── employee.js  # Question 2: Employee Management REST API
├── book.js      # Question 3: Book Management REST API
├── product.js   # Question 4: Product Management REST API
└── library.js   # Question 5: Library Management REST API
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Management REST API (`student.js`)
* **Endpoint:** `http://localhost:3000/api/students`

#### 1. POST - Valid Request (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 101,
  "name": "Vikram Salunke",
  "course": "Computer Engineering",
  "marks": 89
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Invalid Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Body (raw JSON):**
```json
{
  "id": 102
}
```
* **Expected Status:** `400 Bad Request` ("Validation failed: Missing required fields")

#### 3. GET - Fetch by Invalid ID (Expect 404 Not Found)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students/999`
* **Expected Status:** `404 Not Found`

#### 4. GET - Fetch with Non-Numeric ID (Expect 400 Invalid Request)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students/abc`
* **Expected Status:** `400 Bad Request`

#### 5. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/students/1`
* **Body (raw JSON):**
```json
{
  "name": "Vikram Salunke",
  "course": "IT Engineering",
  "marks": 94
}
```
* **Expected Status:** `200 OK`

#### 6. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/students/1`
* **Body (raw JSON):**
```json
{
  "marks": 96
}
```
* **Expected Status:** `200 OK`

#### 7. DELETE (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/students/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Employee Management REST API (`employee.js`)
* **Endpoint:** `http://localhost:3000/api/employees`

#### 1. POST - Valid Request (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 201,
  "name": "Meera Joshi",
  "department": "Finance",
  "salary": 68000
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Invalid Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Body (raw JSON):**
```json
{
  "id": 202
}
```
* **Expected Status:** `400 Bad Request` ("Validation failed: Missing required fields")

#### 3. GET - Fetch by Invalid ID (Expect 404 Not Found)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees/999`
* **Expected Status:** `404 Not Found`

#### 4. GET - Fetch with Non-Numeric ID (Expect 400 Invalid Request)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees/abc`
* **Expected Status:** `400 Bad Request`

#### 5. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/employees/1`
* **Body (raw JSON):**
```json
{
  "name": "Meera Joshi-Rao",
  "department": "Accounts",
  "salary": 72000
}
```
* **Expected Status:** `200 OK`

#### 6. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/employees/1`
* **Body (raw JSON):**
```json
{
  "salary": 75000
}
```
* **Expected Status:** `200 OK`

#### 7. DELETE (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/employees/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Book Management REST API (`book.js`)
* **Endpoint:** `http://localhost:3000/api/books`

#### 1. POST - Valid Request (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 301,
  "title": "Design Systems",
  "author": "Alla Kholmatova",
  "price": 850
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Invalid Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Body (raw JSON):**
```json
{
  "id": 302
}
```
* **Expected Status:** `400 Bad Request` ("Validation failed: Missing required fields")

#### 3. GET - Fetch by Invalid ID (Expect 404 Not Found)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books/999`
* **Expected Status:** `404 Not Found`

#### 4. GET - Fetch with Non-Numeric ID (Expect 400 Invalid Request)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books/abc`
* **Expected Status:** `400 Bad Request`

#### 5. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/books/1`
* **Body (raw JSON):**
```json
{
  "title": "Design Systems Handbook",
  "author": "Alla Kholmatova",
  "price": 920
}
```
* **Expected Status:** `200 OK`

#### 6. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/books/1`
* **Body (raw JSON):**
```json
{
  "price": 800
}
```
* **Expected Status:** `200 OK`

#### 7. DELETE (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/books/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Product Management REST API (`product.js`)
* **Endpoint:** `http://localhost:3000/api/products`

#### 1. POST - Valid Request (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 401,
  "name": "Mechanical Keyboard",
  "category": "Hardware",
  "price": 3500
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Invalid Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Body (raw JSON):**
```json
{
  "id": 402
}
```
* **Expected Status:** `400 Bad Request` ("Validation failed: Missing required fields")

#### 3. GET - Fetch by Invalid ID (Expect 404 Not Found)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/products/999`
* **Expected Status:** `404 Not Found`

#### 4. GET - Fetch with Non-Numeric ID (Expect 400 Invalid Request)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/products/abc`
* **Expected Status:** `400 Bad Request`

#### 5. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/products/1`
* **Body (raw JSON):**
```json
{
  "name": "RGB Mechanical Keyboard",
  "category": "Hardware",
  "price": 4200
}
```
* **Expected Status:** `200 OK`

#### 6. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/products/1`
* **Body (raw JSON):**
```json
{
  "price": 3800
}
```
* **Expected Status:** `200 OK`

#### 7. DELETE (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/products/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Library Management REST API (`library.js`)
* **Endpoint:** `http://localhost:3000/api/library`

#### 1. POST - Valid Request (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/library`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "id": 501,
  "bookName": "Clean Architecture",
  "author": "Robert C. Martin",
  "price": 950
}
```
* **Expected Status:** `201 Created`

#### 2. POST - Validation Failure Test (Expect 400 Invalid Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/library`
* **Body (raw JSON):**
```json
{
  "id": 502
}
```
* **Expected Status:** `400 Bad Request` ("Validation failed: Missing required fields")

#### 3. GET - Fetch by Invalid ID (Expect 404 Not Found)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/library/999`
* **Expected Status:** `404 Not Found`

#### 4. GET - Fetch with Non-Numeric ID (Expect 400 Invalid Request)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/library/abc`
* **Expected Status:** `400 Bad Request`

#### 5. PUT - Full Update (Expect 200 OK)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/library/1`
* **Body (raw JSON):**
```json
{
  "bookName": "Clean Architecture (2nd Ed)",
  "author": "Robert C. Martin",
  "price": 1100
}
```
* **Expected Status:** `200 OK`

#### 6. PATCH - Partial Update (Expect 200 OK)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/library/1`
* **Body (raw JSON):**
```json
{
  "price": 999
}
```
* **Expected Status:** `200 OK`

#### 7. DELETE (Expect 200 OK)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/library/1`
* **Expected Status:** `200 OK`

---
