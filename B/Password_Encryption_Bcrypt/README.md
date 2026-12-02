# Assignment 16 – Password Encryption Using Bcrypt

**Topic / Concepts:** Password Encryption, bcrypt, MongoDB, Registration, Login, Password Comparison  
**Default Port:** 3000  

---

## 📌 Project Overview
- Uses `bcrypt.hash(password, 10)` to securely encrypt passwords before storing in MongoDB.
- Uses `bcrypt.compare()` during login to authenticate against the stored cryptographic hash.
- Open **MongoDB Compass** to verify that passwords start with `$2a$10$...` and are never stored in plain text!

---

## 📂 Project Structure
```text
Assignment_16_Password_Encryption_Bcrypt/
├── node_modules/
├── package.json
├── README.md
├── student.js   # Q1: Student Password Encryption
├── employee.js  # Q2: Employee Password Encryption
├── faculty.js   # Q3: Faculty Password Encryption
├── customer.js  # Q4: Customer Password Encryption
└── admin.js     # Q5: Admin Password Encryption
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Password Encryption System (`student.js`)

#### Step 1: Register User with Password Hashing (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Student Secure User",
  "email": "student.enc@college.edu",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `201 Created`
* **Response:**
```json
{
  "success": true,
  "message": "Student registered successfully with encrypted password",
  "storedHashPreview": "$2a$10$e8..."
}
```

#### Step 2: Login with Correct Password (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "student.enc@college.edu",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Student login successful (password matched securely)"}`

#### Step 3: Login with Wrong Password (Bcrypt Rejection Test)
* **Body (raw JSON):**
```json
{
  "email": "student.enc@college.edu",
  "password": "WrongPasswordAttempt"
}
```
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials (bcrypt.compare failed)"}`

---
### 🔹 Question 2 – Employee Password Encryption System (`employee.js`)

#### Step 1: Register User with Password Hashing (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Employee Secure User",
  "email": "emp.enc@company.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `201 Created`
* **Response:**
```json
{
  "success": true,
  "message": "Employee registered successfully with encrypted password",
  "storedHashPreview": "$2a$10$e8..."
}
```

#### Step 2: Login with Correct Password (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "emp.enc@company.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Employee login successful (password matched securely)"}`

#### Step 3: Login with Wrong Password (Bcrypt Rejection Test)
* **Body (raw JSON):**
```json
{
  "email": "emp.enc@company.com",
  "password": "WrongPasswordAttempt"
}
```
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials (bcrypt.compare failed)"}`

---
### 🔹 Question 3 – Faculty Password Encryption System (`faculty.js`)

#### Step 1: Register User with Password Hashing (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Faculty Secure User",
  "email": "faculty.enc@college.edu",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `201 Created`
* **Response:**
```json
{
  "success": true,
  "message": "Faculty registered successfully with encrypted password",
  "storedHashPreview": "$2a$10$e8..."
}
```

#### Step 2: Login with Correct Password (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "faculty.enc@college.edu",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Faculty login successful (password matched securely)"}`

#### Step 3: Login with Wrong Password (Bcrypt Rejection Test)
* **Body (raw JSON):**
```json
{
  "email": "faculty.enc@college.edu",
  "password": "WrongPasswordAttempt"
}
```
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials (bcrypt.compare failed)"}`

---
### 🔹 Question 4 – Customer Password Encryption System (`customer.js`)

#### Step 1: Register User with Password Hashing (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Customer Secure User",
  "email": "customer.enc@shopping.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `201 Created`
* **Response:**
```json
{
  "success": true,
  "message": "Customer registered successfully with encrypted password",
  "storedHashPreview": "$2a$10$e8..."
}
```

#### Step 2: Login with Correct Password (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "customer.enc@shopping.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Customer login successful (password matched securely)"}`

#### Step 3: Login with Wrong Password (Bcrypt Rejection Test)
* **Body (raw JSON):**
```json
{
  "email": "customer.enc@shopping.com",
  "password": "WrongPasswordAttempt"
}
```
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials (bcrypt.compare failed)"}`

---
### 🔹 Question 5 – Admin Password Encryption System (`admin.js`)

#### Step 1: Register User with Password Hashing (`POST /api/register`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/register`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Admin Secure User",
  "email": "admin.enc@system.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `201 Created`
* **Response:**
```json
{
  "success": true,
  "message": "Admin registered successfully with encrypted password",
  "storedHashPreview": "$2a$10$e8..."
}
```

#### Step 2: Login with Correct Password (`POST /api/login`)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/login`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "email": "admin.enc@system.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Expected Status:** `200 OK`  
* **Response:** `{"success": true, "message": "Admin login successful (password matched securely)"}`

#### Step 3: Login with Wrong Password (Bcrypt Rejection Test)
* **Body (raw JSON):**
```json
{
  "email": "admin.enc@system.com",
  "password": "WrongPasswordAttempt"
}
```
* **Expected Status:** `401 Unauthorized`  
* **Response:** `{"success": false, "message": "Invalid password credentials (bcrypt.compare failed)"}`

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील (Bcrypt Hashed Password)

> 🔐 **अत्यंत महत्त्वाचे (Exam Viva Point):**  
> या असाइनमेंटमध्ये पासवर्ड डेटाबेसमध्ये प्लेन टेक्स्ट (Plain Text) मध्ये साठवला जात नाही!  
> त्याऐवजी तो **`bcrypt.hash()`** द्वारे एन्क्रिप्ट करून `$2a$10$...` अशा 60 अक्षरांच्या सुरक्षित हॅश स्वरूपात सेव्ह होतो.

| प्रश्न | फाईल | Database | Collection |
|---|---|---|---|
| Q1 Student | `student.js` | `collegeDB` | `student_bcrypt` |
| Q2 Employee | `employee.js` | `collegeDB` | `employee_bcrypt` |
| Q3 Faculty | `faculty.js` | `collegeDB` | `faculty_bcrypt` |
| Q4 Customer | `customer.js` | `collegeDB` | `customer_bcrypt` |
| Q5 Admin | `admin.js` | `collegeDB` | `admin_bcrypt` |

### MongoDB Compass मध्ये Document कसा दिसेल (Verify Encrypted Password):
```json
{
  "_id": ObjectId("6740a5a6b7c8d9e0f1a2b333"),
  "name": "Secure User",
  "email": "student.enc@college.edu",
  "password": "$2a$10$wK1eE1Vb/e2wM9qL7k.fI.P7gL8V4mQ6zO8rJ9kL0aB1cD2eF3gHi",
  "__v": 0
}
```
*परीक्षकाला दाखवताना MongoDB Compass उघडून `password` फील्डमधील एन्क्रिप्टेड हॅश दाखवा!*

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
   - Database मधील **`student_bcrypt`** कलेक्शनवर क्लिक करा.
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
db.student_bcrypt.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.student_bcrypt.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.student_bcrypt.countDocuments()
```

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Doctor Password Encryption System (`doctor.js`)
* **Collection:** `doctor_bcrypt`
* **Register (`POST /api/register`):**
```json
{
  "name": "Doctor Secure User",
  "email": "doctor.enc@hospital.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "doctor.enc@hospital.com",
  "password": "MySuperSecretPassword@2026"
}
```

---
### 🔹 Question 7 – Librarian Password Encryption System (`librarian.js`)
* **Collection:** `librarian_bcrypt`
* **Register (`POST /api/register`):**
```json
{
  "name": "Librarian Secure User",
  "email": "librarian.enc@library.edu",
  "password": "MySuperSecretPassword@2026"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "librarian.enc@library.edu",
  "password": "MySuperSecretPassword@2026"
}
```

---
### 🔹 Question 8 – Vendor Password Encryption System (`vendor.js`)
* **Collection:** `vendor_bcrypt`
* **Register (`POST /api/register`):**
```json
{
  "name": "Vendor Secure User",
  "email": "vendor.enc@shop.com",
  "password": "MySuperSecretPassword@2026"
}
```
* **Login (`POST /api/login`):**
```json
{
  "email": "vendor.enc@shop.com",
  "password": "MySuperSecretPassword@2026"
}
```

---
