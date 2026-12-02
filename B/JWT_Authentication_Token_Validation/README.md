# Assignment 15 – JWT Authentication and Token Validation

**Topic / Concepts:** Registration, Login, jsonwebtoken, 1-hour Expiration, Bearer Token, Authentication Middleware, Protected API  
**Default Port:** 3000  

---

## 📌 Project Overview
- Issues a **JWT Token** signed with a **1-hour expiration** (`expiresIn: '1h'`) on login.
- Middleware extracts the **Bearer Token** from the `Authorization` header.
- Protects the private profile API against unauthenticated access.

---

## 📂 Project Structure
```text
Assignment_15_JWT_Authentication_Token_Validation/
├── node_modules/
├── package.json
├── README.md
├── student.js   # Q1: Student JWT Auth -> GET /api/students/profile
├── employee.js  # Q2: Employee JWT Auth -> GET /api/employees/profile
├── faculty.js   # Q3: Faculty JWT Auth -> GET /api/faculty/profile
├── customer.js  # Q4: Customer JWT Auth -> GET /api/customers/profile
└── admin.js     # Q5: Admin JWT Auth -> GET /api/admin/profile
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student JWT Authentication System (`student.js`)

#### Step 1: Register User (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Student Profile User",
  "email": "student.jwt@college.edu",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `201 Created`

#### Step 2: Login to Receive JWT Token (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "student.jwt@college.edu",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "tokenType": "Bearer",
  "expiresIn": "1 hour",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 **Copy the generated `token` value!**

#### Step 3: Access Protected Route WITHOUT Token (Expect 401 Unauthorized)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students/profile`
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Access Denied: Missing Bearer Token in Authorization header"}`

#### Step 4: Access Protected Route WITH Bearer Token (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students/profile`
* In Postman:
  - Go to **Authorization** tab.
  - Type: **Bearer Token**
  - Token field: Paste the copied token.
* Click **Send** $\rightarrow$ **Expected Status: `200 OK`**!

---
### 🔹 Question 2 – Employee JWT Authentication System (`employee.js`)

#### Step 1: Register User (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Employee Profile User",
  "email": "employee.jwt@company.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `201 Created`

#### Step 2: Login to Receive JWT Token (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "employee.jwt@company.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "tokenType": "Bearer",
  "expiresIn": "1 hour",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 **Copy the generated `token` value!**

#### Step 3: Access Protected Route WITHOUT Token (Expect 401 Unauthorized)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees/profile`
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Access Denied: Missing Bearer Token in Authorization header"}`

#### Step 4: Access Protected Route WITH Bearer Token (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees/profile`
* In Postman:
  - Go to **Authorization** tab.
  - Type: **Bearer Token**
  - Token field: Paste the copied token.
* Click **Send** $\rightarrow$ **Expected Status: `200 OK`**!

---
### 🔹 Question 3 – Faculty JWT Authentication System (`faculty.js`)

#### Step 1: Register User (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Faculty Profile User",
  "email": "faculty.jwt@college.edu",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `201 Created`

#### Step 2: Login to Receive JWT Token (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "faculty.jwt@college.edu",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "tokenType": "Bearer",
  "expiresIn": "1 hour",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 **Copy the generated `token` value!**

#### Step 3: Access Protected Route WITHOUT Token (Expect 401 Unauthorized)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/faculty/profile`
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Access Denied: Missing Bearer Token in Authorization header"}`

#### Step 4: Access Protected Route WITH Bearer Token (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/faculty/profile`
* In Postman:
  - Go to **Authorization** tab.
  - Type: **Bearer Token**
  - Token field: Paste the copied token.
* Click **Send** $\rightarrow$ **Expected Status: `200 OK`**!

---
### 🔹 Question 4 – Customer JWT Authentication System (`customer.js`)

#### Step 1: Register User (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Customer Profile User",
  "email": "customer.jwt@retail.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `201 Created`

#### Step 2: Login to Receive JWT Token (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "customer.jwt@retail.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "tokenType": "Bearer",
  "expiresIn": "1 hour",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 **Copy the generated `token` value!**

#### Step 3: Access Protected Route WITHOUT Token (Expect 401 Unauthorized)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/customers/profile`
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Access Denied: Missing Bearer Token in Authorization header"}`

#### Step 4: Access Protected Route WITH Bearer Token (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/customers/profile`
* In Postman:
  - Go to **Authorization** tab.
  - Type: **Bearer Token**
  - Token field: Paste the copied token.
* Click **Send** $\rightarrow$ **Expected Status: `200 OK`**!

---
### 🔹 Question 5 – Admin JWT Authentication System (`admin.js`)

#### Step 1: Register User (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Admin Profile User",
  "email": "admin.jwt@system.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `201 Created`

#### Step 2: Login to Receive JWT Token (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "admin.jwt@system.com",
  "password": "SecretPass#123"
}
```
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "tokenType": "Bearer",
  "expiresIn": "1 hour",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
👉 **Copy the generated `token` value!**

#### Step 3: Access Protected Route WITHOUT Token (Expect 401 Unauthorized)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/admin/profile`
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Access Denied: Missing Bearer Token in Authorization header"}`

#### Step 4: Access Protected Route WITH Bearer Token (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/admin/profile`
* In Postman:
  - Go to **Authorization** tab.
  - Type: **Bearer Token**
  - Token field: Paste the copied token.
* Click **Send** $\rightarrow$ **Expected Status: `200 OK`**!

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील

या असाइनमेंटमध्ये युजर्सचा डेटा MongoDB मध्ये साठवला जातो आणि लॉगिन केल्यावर JWT टोकन जनरेट होते:

| प्रश्न | फाईल | Database | Collection |
|---|---|---|---|
| Q1 Student | `student.js` | `collegeDB` | `student_jwt` |
| Q2 Employee | `employee.js` | `collegeDB` | `employee_jwt` |
| Q3 Faculty | `faculty.js` | `collegeDB` | `faculty_jwt` |
| Q4 Customer | `customer.js` | `collegeDB` | `customer_jwt` |
| Q5 Admin | `admin.js` | `collegeDB` | `admin_jwt` |

### MongoDB मधील Document चे स्वरूप:
```json
{
  "_id": ObjectId("6740a4f5a6b7c8d9e0f1a222"),
  "name": "Student Profile User",
  "email": "student.jwt@college.edu",
  "password": "SecretPass#123",
  "__v": 0
}
```

---

## 🍃 MongoDB Compass & Documents Guide (परीक्षेसाठी महत्त्वाचे)

### 1. MongoDB Compass मध्ये Data कसा पाहायचा (Step-by-Step):
1. **MongoDB चालू करा:** खात्री करा की MongoDB Service किंवा mongod चालू आहे.
2. **MongoDB Compass उघडा:**
   - **URI Connection String:** `mongodb://127.0.0.1:27017` (किंवा `mongodb://localhost:27017`)
   - **Connect** बटणावर क्लिक करा.
3. **Database निवडा:**
   - डाव्या बाजूला Databases ची लिस्ट दिसेल. त्यामधून **`collegeDB`** वर क्लिक करा.
4. **Collection निवडा:**
   - Database मधील **`student_jwt`** कलेक्शनवर क्लिक करा.
5. **Documents तपासा:**
   - **Documents** टॅबमध्ये Postman द्वारे इन्सर्ट केलेले सर्व Documents दिसतील.
   - Postman मधून नवीन `POST`, `PUT` किंवा `DELETE` रिक्वेस्ट पाठवल्यानंतर Compass मधील **Refresh (🔄)** बटणावर क्लिक करा, जेणेकरून लाईव्ह बदल दिसतील!

---

### 2. MongoDB Shell (`mongosh`) कमांड्स (Viva / CLI साठी):
```bash
# 1. MongoDB Shell मध्ये जा:
mongosh

# 2. उपलब्ध सर्व Databases पाहण्यासाठी:
show dbs

# 3. डेटाबेस सिलेक्ट करा:
use collegeDB

# 4. डेटाबेसमधील Collections पाहण्यासाठी:
show collections

# 5. कलेक्शनमधील सर्व Documents पाहण्यासाठी:
db.student_jwt.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.student_jwt.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.student_jwt.countDocuments()
```

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Doctor JWT Authentication System (`doctor.js`)
* **Collection:** `doctor_jwt` | **Protected Route:** `GET /api/doctors/profile`
* **Register (`POST /api/register`):**
```json
{
  "name": "Doctor Profile User",
  "email": "doctor.jwt@hospital.com",
  "password": "SecretPass#123"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "doctor.jwt@hospital.com",
  "password": "SecretPass#123"
}
```
* **Protected Access:** `GET http://localhost:3000/api/doctors/profile` with Authorization -> Bearer Token.

---
### 🔹 Question 7 – Librarian JWT Authentication System (`librarian.js`)
* **Collection:** `librarian_jwt` | **Protected Route:** `GET /api/librarians/profile`
* **Register (`POST /api/register`):**
```json
{
  "name": "Librarian Profile User",
  "email": "librarian.jwt@library.edu",
  "password": "SecretPass#123"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "librarian.jwt@library.edu",
  "password": "SecretPass#123"
}
```
* **Protected Access:** `GET http://localhost:3000/api/librarians/profile` with Authorization -> Bearer Token.

---
### 🔹 Question 8 – Vendor JWT Authentication System (`vendor.js`)
* **Collection:** `vendor_jwt` | **Protected Route:** `GET /api/vendors/profile`
* **Register (`POST /api/register`):**
```json
{
  "name": "Vendor Profile User",
  "email": "vendor.jwt@shop.com",
  "password": "SecretPass#123"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "vendor.jwt@shop.com",
  "password": "SecretPass#123"
}
```
* **Protected Access:** `GET http://localhost:3000/api/vendors/profile` with Authorization -> Bearer Token.

---
