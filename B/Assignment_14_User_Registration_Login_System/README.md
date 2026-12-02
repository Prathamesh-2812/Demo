# Assignment 14 – User Registration and Login System

**Topic / Concepts:** Node.js, Express.js, MongoDB, User Schema, Registration, Login, Email Validation  
**Default Port:** 3000  

---

## 📌 Project Overview
Provides complete authentication endpoints:
- `POST /api/register`: Validates email format, checks for duplicate email, and stores user in MongoDB.
- `POST /api/login`: Verifies email and credentials, returning appropriate status codes.

---

## 📂 Project Structure
```text
Assignment_14_User_Registration_Login_System/
├── node_modules/
├── package.json
├── README.md
├── student.js   # Q1: Student Registration and Login
├── employee.js  # Q2: Employee Registration and Login
├── faculty.js   # Q3: Faculty Registration and Login
├── customer.js  # Q4: Customer Registration and Login
└── admin.js     # Q5: Admin Registration and Login
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Registration and Login System (`student.js`)

#### 1. POST /api/register (Successful Registration)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Student User",
  "email": "student101@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created`  
* **Response:** `{"success": true, "message": "Student registered successfully"}`

#### 2. POST /api/register (Duplicate Email Test)
* Click **Send** with the exact same email again.
* **Expected Status:** `400 Bad Request`  
* **Response:** `{"success": false, "message": "Email already exists. Please login."}`

#### 3. POST /api/login (Correct Credentials)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "student101@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Student login successful"}`

#### 4. POST /api/login (Incorrect Password Test)
* Change password to `"WrongPass999"`.
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials"}`

---
### 🔹 Question 2 – Employee Registration and Login System (`employee.js`)

#### 1. POST /api/register (Successful Registration)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Employee User",
  "email": "emp.sharma@company.com",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created`  
* **Response:** `{"success": true, "message": "Employee registered successfully"}`

#### 2. POST /api/register (Duplicate Email Test)
* Click **Send** with the exact same email again.
* **Expected Status:** `400 Bad Request`  
* **Response:** `{"success": false, "message": "Email already exists. Please login."}`

#### 3. POST /api/login (Correct Credentials)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "emp.sharma@company.com",
  "password": "Password#123"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Employee login successful"}`

#### 4. POST /api/login (Incorrect Password Test)
* Change password to `"WrongPass999"`.
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials"}`

---
### 🔹 Question 3 – Faculty Registration and Login System (`faculty.js`)

#### 1. POST /api/register (Successful Registration)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Faculty User",
  "email": "faculty.joshi@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created`  
* **Response:** `{"success": true, "message": "Faculty registered successfully"}`

#### 2. POST /api/register (Duplicate Email Test)
* Click **Send** with the exact same email again.
* **Expected Status:** `400 Bad Request`  
* **Response:** `{"success": false, "message": "Email already exists. Please login."}`

#### 3. POST /api/login (Correct Credentials)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "faculty.joshi@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Faculty login successful"}`

#### 4. POST /api/login (Incorrect Password Test)
* Change password to `"WrongPass999"`.
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials"}`

---
### 🔹 Question 4 – Customer Registration and Login System (`customer.js`)

#### 1. POST /api/register (Successful Registration)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Customer User",
  "email": "customer.patil@shop.com",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created`  
* **Response:** `{"success": true, "message": "Customer registered successfully"}`

#### 2. POST /api/register (Duplicate Email Test)
* Click **Send** with the exact same email again.
* **Expected Status:** `400 Bad Request`  
* **Response:** `{"success": false, "message": "Email already exists. Please login."}`

#### 3. POST /api/login (Correct Credentials)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "customer.patil@shop.com",
  "password": "Password#123"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Customer login successful"}`

#### 4. POST /api/login (Incorrect Password Test)
* Change password to `"WrongPass999"`.
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials"}`

---
### 🔹 Question 5 – Admin Registration and Login System (`admin.js`)

#### 1. POST /api/register (Successful Registration)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Admin User",
  "email": "admin.super@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created`  
* **Response:** `{"success": true, "message": "Admin registered successfully"}`

#### 2. POST /api/register (Duplicate Email Test)
* Click **Send** with the exact same email again.
* **Expected Status:** `400 Bad Request`  
* **Response:** `{"success": false, "message": "Email already exists. Please login."}`

#### 3. POST /api/login (Correct Credentials)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "admin.super@college.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Admin login successful"}`

#### 4. POST /api/login (Incorrect Password Test)
* Change password to `"WrongPass999"`.
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials"}`

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील

या असाइनमेंटमध्ये युजर रजिस्टर झाल्यानंतर त्याचा डेटा MongoDB मध्ये सेव्ह होतो:

| प्रश्न | फाईल | Database | Collection | Unique Field |
|---|---|---|---|---|
| Q1 Student | `student.js` | `collegeDB` | `students_auth` | `email` |
| Q2 Employee | `employee.js` | `collegeDB` | `employees_auth` | `email` |
| Q3 Faculty | `faculty.js` | `collegeDB` | `faculty_auth` | `email` |
| Q4 Customer | `customer.js` | `customerDB` | `customers_auth` | `email` |
| Q5 Admin | `admin.js` | `collegeDB` | `admins_auth` | `email` |

### MongoDB मधील Saved Document (Compass मध्ये पहा):
```json
{
  "_id": ObjectId("6740a3e4f5a6b7c8d9e0f111"),
  "name": "Student User",
  "email": "student101@college.edu",
  "password": "Password#123",
  "__v": 0
}
```
* **टीप:** MongoDB Compass मध्ये `collegeDB` $\rightarrow$ `students_auth` उघडून तुम्ही रजिस्टर झालेले सर्व युजर्स थेट पाहू शकता.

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
   - Database मधील **`students_auth`** कलेक्शनवर क्लिक करा.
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
db.students_auth.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.students_auth.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.students_auth.countDocuments()
```

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Doctor Registration and Login System (`doctor.js`)
* **Database:** `hospitalDB` | **Collection:** `doctors_auth`
* **POST `/api/register` Body:**
```json
{
  "name": "Doctor User",
  "email": "doctor.kadam@hospital.com",
  "password": "Password#123"
}
```
* **POST `/api/login` Body:**
```json
{
  "email": "doctor.kadam@hospital.com",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created` (Register), `200 OK` (Login), `401 Unauthorized` (Wrong Password), `400 Bad Request` (Duplicate Email).

---
### 🔹 Question 7 – Librarian Registration and Login System (`librarian.js`)
* **Database:** `libraryDB` | **Collection:** `librarians_auth`
* **POST `/api/register` Body:**
```json
{
  "name": "Librarian User",
  "email": "librarian.patil@library.edu",
  "password": "Password#123"
}
```
* **POST `/api/login` Body:**
```json
{
  "email": "librarian.patil@library.edu",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created` (Register), `200 OK` (Login), `401 Unauthorized` (Wrong Password), `400 Bad Request` (Duplicate Email).

---
### 🔹 Question 8 – Vendor Registration and Login System (`vendor.js`)
* **Database:** `shopDB` | **Collection:** `vendors_auth`
* **POST `/api/register` Body:**
```json
{
  "name": "Vendor User",
  "email": "vendor.shinde@shop.com",
  "password": "Password#123"
}
```
* **POST `/api/login` Body:**
```json
{
  "email": "vendor.shinde@shop.com",
  "password": "Password#123"
}
```
* **Expected Status:** `201 Created` (Register), `200 OK` (Login), `401 Unauthorized` (Wrong Password), `400 Bad Request` (Duplicate Email).

---
