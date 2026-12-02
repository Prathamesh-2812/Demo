# Assignment 20 – Secure Backend APIs Using JWT, CORS and Rate Limiting

**Topic / Concepts:** Node.js, Express.js, JWT Authentication, CORS, Rate Limiting, Postman  
**Default Port:** 3000  

---

## 📌 Security Features Implemented:
1. **CORS**: Cross-Origin Resource Sharing enabled.
2. **Rate Limiting**: Configured with `express-rate-limit` allowing maximum **15 requests per minute** per IP. Exceeding calls triggers **HTTP 429 Too Many Requests**.
3. **JWT Authentication**: Protected profile routes requiring valid Bearer Token.

---

## 📂 Project Structure
```text
Assignment_20_Secure_Backend_JWT_CORS_RateLimit/
├── node_modules/
├── package.json
├── README.md
├── student.js   # Q1: Student Secure Backend API -> /api/students/profile
├── employee.js  # Q2: Employee Secure Backend API -> /api/employees/profile
├── admin.js     # Q3: Admin Secure Backend API -> /api/admin/profile
├── college.js   # Q4: College Secure Backend API -> /api/college/profile
└── customer.js  # Q5: Customer Secure Backend API -> /api/customers/profile
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Secure Backend API (`student.js`)

#### Step 1: POST /api/login (Obtain Token)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "username": "student_user",
  "password": "SecurePassword#2026"
}
```
* **Expected Status:** `200 OK`
* **Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 *Copy the `token` value.*

#### Step 2: GET Protected API with Bearer Token
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students/profile`
* In Postman: **Authorization** $\rightarrow$ **Bearer Token** $\rightarrow$ Paste token.
* **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "Secure API accessed successfully",
  "securityFeatures": {
    "corsEnabled": true,
    "rateLimiterActive": "Max 15 requests / min",
    "jwtVerified": true
  }
}
```

#### Step 3: Rate Limiting Test (HTTP 429 Test!)
* Rapidly click **Send** in Postman 16 times within one minute.
* On the 16th click:
  * **Expected Status:** `429 Too Many Requests`
  * **Response:**
```json
{
  "success": false,
  "statusCode": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded: You have made too many requests. Please try again after 1 minute."
}
```

---
### 🔹 Question 2 – Employee Secure Backend API (`employee.js`)

#### Step 1: POST /api/login (Obtain Token)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "username": "employee_user",
  "password": "SecurePassword#2026"
}
```
* **Expected Status:** `200 OK`
* **Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 *Copy the `token` value.*

#### Step 2: GET Protected API with Bearer Token
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees/profile`
* In Postman: **Authorization** $\rightarrow$ **Bearer Token** $\rightarrow$ Paste token.
* **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "Secure API accessed successfully",
  "securityFeatures": {
    "corsEnabled": true,
    "rateLimiterActive": "Max 15 requests / min",
    "jwtVerified": true
  }
}
```

#### Step 3: Rate Limiting Test (HTTP 429 Test!)
* Rapidly click **Send** in Postman 16 times within one minute.
* On the 16th click:
  * **Expected Status:** `429 Too Many Requests`
  * **Response:**
```json
{
  "success": false,
  "statusCode": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded: You have made too many requests. Please try again after 1 minute."
}
```

---
### 🔹 Question 3 – Admin Secure Backend API (`admin.js`)

#### Step 1: POST /api/login (Obtain Token)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "username": "admin_user",
  "password": "SecurePassword#2026"
}
```
* **Expected Status:** `200 OK`
* **Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 *Copy the `token` value.*

#### Step 2: GET Protected API with Bearer Token
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/admin/profile`
* In Postman: **Authorization** $\rightarrow$ **Bearer Token** $\rightarrow$ Paste token.
* **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "Secure API accessed successfully",
  "securityFeatures": {
    "corsEnabled": true,
    "rateLimiterActive": "Max 15 requests / min",
    "jwtVerified": true
  }
}
```

#### Step 3: Rate Limiting Test (HTTP 429 Test!)
* Rapidly click **Send** in Postman 16 times within one minute.
* On the 16th click:
  * **Expected Status:** `429 Too Many Requests`
  * **Response:**
```json
{
  "success": false,
  "statusCode": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded: You have made too many requests. Please try again after 1 minute."
}
```

---
### 🔹 Question 4 – College Secure Backend API (`college.js`)

#### Step 1: POST /api/login (Obtain Token)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "username": "college_user",
  "password": "SecurePassword#2026"
}
```
* **Expected Status:** `200 OK`
* **Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 *Copy the `token` value.*

#### Step 2: GET Protected API with Bearer Token
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/college/profile`
* In Postman: **Authorization** $\rightarrow$ **Bearer Token** $\rightarrow$ Paste token.
* **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "Secure API accessed successfully",
  "securityFeatures": {
    "corsEnabled": true,
    "rateLimiterActive": "Max 15 requests / min",
    "jwtVerified": true
  }
}
```

#### Step 3: Rate Limiting Test (HTTP 429 Test!)
* Rapidly click **Send** in Postman 16 times within one minute.
* On the 16th click:
  * **Expected Status:** `429 Too Many Requests`
  * **Response:**
```json
{
  "success": false,
  "statusCode": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded: You have made too many requests. Please try again after 1 minute."
}
```

---
### 🔹 Question 5 – Customer Secure Backend API (`customer.js`)

#### Step 1: POST /api/login (Obtain Token)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "username": "customer_user",
  "password": "SecurePassword#2026"
}
```
* **Expected Status:** `200 OK`
* **Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 *Copy the `token` value.*

#### Step 2: GET Protected API with Bearer Token
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/customers/profile`
* In Postman: **Authorization** $\rightarrow$ **Bearer Token** $\rightarrow$ Paste token.
* **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "Secure API accessed successfully",
  "securityFeatures": {
    "corsEnabled": true,
    "rateLimiterActive": "Max 15 requests / min",
    "jwtVerified": true
  }
}
```

#### Step 3: Rate Limiting Test (HTTP 429 Test!)
* Rapidly click **Send** in Postman 16 times within one minute.
* On the 16th click:
  * **Expected Status:** `429 Too Many Requests`
  * **Response:**
```json
{
  "success": false,
  "statusCode": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded: You have made too many requests. Please try again after 1 minute."
}
```

---

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Doctor Secure Backend API (`doctor.js`)
* **Login (`POST http://localhost:3000/api/login`):**
```json
{
  "username": "doctor_user",
  "password": "SecurePassword#2026"
}
```
* **Protected Endpoint:** `GET http://localhost:3000/api/doctors/profile` (with Bearer Token).
* **Rate Limit Test:** Send >15 requests in 1 min $\rightarrow$ `429 Too Many Requests`.

---
### 🔹 Question 7 – Vendor Secure Backend API (`vendor.js`)
* **Login (`POST http://localhost:3000/api/login`):**
```json
{
  "username": "vendor_user",
  "password": "SecurePassword#2026"
}
```
* **Protected Endpoint:** `GET http://localhost:3000/api/vendors/profile` (with Bearer Token).
* **Rate Limit Test:** Send >15 requests in 1 min $\rightarrow$ `429 Too Many Requests`.

---
### 🔹 Question 8 – Banking Secure Backend API (`banking.js`)
* **Login (`POST http://localhost:3000/api/login`):**
```json
{
  "username": "banking_user",
  "password": "SecurePassword#2026"
}
```
* **Protected Endpoint:** `GET http://localhost:3000/api/banking/profile` (with Bearer Token).
* **Rate Limit Test:** Send >15 requests in 1 min $\rightarrow$ `429 Too Many Requests`.

---
