# Assignment 17 – Role-Based Access Control (RBAC)

**Topic / Concepts:** User Schema, Role Assignment, JWT, Authentication Middleware, Role-Checking Middleware, 403 Forbidden  
**Default Port:** 3000  

---

## 📌 RBAC Permissions Matrix
- **Admin**: Add, View, Update, Delete
- **Manager / Faculty / Doctor / Librarian**: Add, View, Update
- **Student / Staff / Employee**: View Only (All modifications rejected with **HTTP 403 Forbidden**)

---

## 📂 Project Structure
```text
Assignment_17_Role_Based_Access_Control/
├── node_modules/
├── package.json
├── README.md
├── college.js   # Q1: College RBAC (Admin, Faculty, Student)
├── employee.js  # Q2: Employee RBAC (Admin, Manager, Employee)
├── library.js   # Q3: Library RBAC (Admin, Librarian, Student)
├── hospital.js  # Q4: Hospital RBAC (Admin, Doctor, Staff)
└── course.js    # Q5: Course RBAC (Admin, Faculty, Student)
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – College Management Role-Based Access Control (`college.js`)
* **Base Endpoint:** `http://localhost:3000/api/college/records`

#### Step 1: Register Admin User (`POST /api/register`)
```json
{
  "name": "Admin User",
  "email": "admin_college@test.com",
  "password": "Password123",
  "role": "Admin"
}
```
* **Status:** `201 Created`

#### Step 2: Register Student User (View Only) (`POST /api/register`)
```json
{
  "name": "Student User",
  "email": "user_college@test.com",
  "password": "Password123",
  "role": "Student"
}
```
* **Status:** `201 Created`

#### Step 3: Login as Student User & Obtain Token (`POST /api/login`)
* **Body:**
```json
{
  "email": "user_college@test.com",
  "password": "Password123"
}
```
* Copy the `Student` token.

#### Step 4: Test Allowed View Permission as Student (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/college/records`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `200 OK`

#### Step 5: Test RESTRICTION as Student - Attempt DELETE (Expect 403 Forbidden!)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/college/records/1`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `403 Forbidden`  
* **Response:**
```json
{
  "success": false,
  "statusCode": 403,
  "error": "Forbidden",
  "message": "Access Forbidden: Role 'Student' is not authorized to perform this operation. Required: [Admin]"
}
```

#### Step 6: Login as Admin & Perform DELETE (Expect 200 OK)
* Login as Admin, copy token, send the exact same `DELETE` request with Admin Bearer Token.
* **Expected Status:** `200 OK` ("Record deleted by Admin")!

---
### 🔹 Question 2 – Employee Management Role-Based Access Control (`employee.js`)
* **Base Endpoint:** `http://localhost:3000/api/employee/records`

#### Step 1: Register Admin User (`POST /api/register`)
```json
{
  "name": "Admin User",
  "email": "admin_employee@test.com",
  "password": "Password123",
  "role": "Admin"
}
```
* **Status:** `201 Created`

#### Step 2: Register Employee User (View Only) (`POST /api/register`)
```json
{
  "name": "Employee User",
  "email": "user_employee@test.com",
  "password": "Password123",
  "role": "Employee"
}
```
* **Status:** `201 Created`

#### Step 3: Login as Employee User & Obtain Token (`POST /api/login`)
* **Body:**
```json
{
  "email": "user_employee@test.com",
  "password": "Password123"
}
```
* Copy the `Employee` token.

#### Step 4: Test Allowed View Permission as Employee (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employee/records`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Employee` token.
* **Expected Status:** `200 OK`

#### Step 5: Test RESTRICTION as Employee - Attempt DELETE (Expect 403 Forbidden!)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/employee/records/1`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Employee` token.
* **Expected Status:** `403 Forbidden`  
* **Response:**
```json
{
  "success": false,
  "statusCode": 403,
  "error": "Forbidden",
  "message": "Access Forbidden: Role 'Employee' is not authorized to perform this operation. Required: [Admin]"
}
```

#### Step 6: Login as Admin & Perform DELETE (Expect 200 OK)
* Login as Admin, copy token, send the exact same `DELETE` request with Admin Bearer Token.
* **Expected Status:** `200 OK` ("Record deleted by Admin")!

---
### 🔹 Question 3 – Library Management Role-Based Access Control (`library.js`)
* **Base Endpoint:** `http://localhost:3000/api/library/records`

#### Step 1: Register Admin User (`POST /api/register`)
```json
{
  "name": "Admin User",
  "email": "admin_library@test.com",
  "password": "Password123",
  "role": "Admin"
}
```
* **Status:** `201 Created`

#### Step 2: Register Student User (View Only) (`POST /api/register`)
```json
{
  "name": "Student User",
  "email": "user_library@test.com",
  "password": "Password123",
  "role": "Student"
}
```
* **Status:** `201 Created`

#### Step 3: Login as Student User & Obtain Token (`POST /api/login`)
* **Body:**
```json
{
  "email": "user_library@test.com",
  "password": "Password123"
}
```
* Copy the `Student` token.

#### Step 4: Test Allowed View Permission as Student (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/library/records`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `200 OK`

#### Step 5: Test RESTRICTION as Student - Attempt DELETE (Expect 403 Forbidden!)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/library/records/1`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `403 Forbidden`  
* **Response:**
```json
{
  "success": false,
  "statusCode": 403,
  "error": "Forbidden",
  "message": "Access Forbidden: Role 'Student' is not authorized to perform this operation. Required: [Admin]"
}
```

#### Step 6: Login as Admin & Perform DELETE (Expect 200 OK)
* Login as Admin, copy token, send the exact same `DELETE` request with Admin Bearer Token.
* **Expected Status:** `200 OK` ("Record deleted by Admin")!

---
### 🔹 Question 4 – Hospital Management Role-Based Access Control (`hospital.js`)
* **Base Endpoint:** `http://localhost:3000/api/hospital/records`

#### Step 1: Register Admin User (`POST /api/register`)
```json
{
  "name": "Admin User",
  "email": "admin_hospital@test.com",
  "password": "Password123",
  "role": "Admin"
}
```
* **Status:** `201 Created`

#### Step 2: Register Staff User (View Only) (`POST /api/register`)
```json
{
  "name": "Staff User",
  "email": "user_hospital@test.com",
  "password": "Password123",
  "role": "Staff"
}
```
* **Status:** `201 Created`

#### Step 3: Login as Staff User & Obtain Token (`POST /api/login`)
* **Body:**
```json
{
  "email": "user_hospital@test.com",
  "password": "Password123"
}
```
* Copy the `Staff` token.

#### Step 4: Test Allowed View Permission as Staff (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/hospital/records`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Staff` token.
* **Expected Status:** `200 OK`

#### Step 5: Test RESTRICTION as Staff - Attempt DELETE (Expect 403 Forbidden!)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/hospital/records/1`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Staff` token.
* **Expected Status:** `403 Forbidden`  
* **Response:**
```json
{
  "success": false,
  "statusCode": 403,
  "error": "Forbidden",
  "message": "Access Forbidden: Role 'Staff' is not authorized to perform this operation. Required: [Admin]"
}
```

#### Step 6: Login as Admin & Perform DELETE (Expect 200 OK)
* Login as Admin, copy token, send the exact same `DELETE` request with Admin Bearer Token.
* **Expected Status:** `200 OK` ("Record deleted by Admin")!

---
### 🔹 Question 5 – Course Management Role-Based Access Control (`course.js`)
* **Base Endpoint:** `http://localhost:3000/api/course/records`

#### Step 1: Register Admin User (`POST /api/register`)
```json
{
  "name": "Admin User",
  "email": "admin_course@test.com",
  "password": "Password123",
  "role": "Admin"
}
```
* **Status:** `201 Created`

#### Step 2: Register Student User (View Only) (`POST /api/register`)
```json
{
  "name": "Student User",
  "email": "user_course@test.com",
  "password": "Password123",
  "role": "Student"
}
```
* **Status:** `201 Created`

#### Step 3: Login as Student User & Obtain Token (`POST /api/login`)
* **Body:**
```json
{
  "email": "user_course@test.com",
  "password": "Password123"
}
```
* Copy the `Student` token.

#### Step 4: Test Allowed View Permission as Student (Expect 200 OK)
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/course/records`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `200 OK`

#### Step 5: Test RESTRICTION as Student - Attempt DELETE (Expect 403 Forbidden!)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/course/records/1`
* **Authorization:** Bearer Token $\rightarrow$ Paste `Student` token.
* **Expected Status:** `403 Forbidden`  
* **Response:**
```json
{
  "success": false,
  "statusCode": 403,
  "error": "Forbidden",
  "message": "Access Forbidden: Role 'Student' is not authorized to perform this operation. Required: [Admin]"
}
```

#### Step 6: Login as Admin & Perform DELETE (Expect 200 OK)
* Login as Admin, copy token, send the exact same `DELETE` request with Admin Bearer Token.
* **Expected Status:** `200 OK` ("Record deleted by Admin")!

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील (RBAC Roles)

या असाइनमेंटमध्ये प्रत्येक युजरच्या Document मध्ये **`role`** फील्ड साठवले जाते:

| प्रश्न | फाईल | Database | Collection | Allowed Roles |
|---|---|---|---|---|
| Q1 College | `college.js` | `collegeDB` | `collegemanagementusers` | Admin, Faculty, Student |
| Q2 Employee | `employee.js` | `collegeDB` | `employeemanagementusers` | Admin, Manager, Employee |
| Q3 Library | `library.js` | `collegeDB` | `librarymanagementusers` | Admin, Librarian, Student |
| Q4 Hospital | `hospital.js` | `collegeDB` | `hospitalmanagementusers` | Admin, Doctor, Staff |
| Q5 Course | `course.js` | `collegeDB` | `coursemanagementusers` | Admin, Faculty, Student |

### MongoDB Compass मधील User Document:
```json
{
  "_id": ObjectId("6740a6b7c8d9e0f1a2b3c444"),
  "name": "Super Admin",
  "email": "admin_college@test.com",
  "password": "Password123",
  "role": "Admin",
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
   - Database मधील **`collegemanagementusers`** कलेक्शनवर क्लिक करा.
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
db.collegemanagementusers.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.collegemanagementusers.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.collegemanagementusers.countDocuments()
```

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Ecommerce Management Role-Based Access Control (`ecommerce.js`)
* **Roles:** `Admin` (CRUD) | `Seller` (Add, View, Update) | `Customer` (View only)
* **Endpoint:** `http://localhost:3000/api/ecommerce/records`
* **Register Customer (`POST /api/register`):**
```json
{
  "name": "Customer User",
  "email": "customer_ecommerce@test.com",
  "password": "Password123",
  "role": "Customer"
}
```
* **Test 403 Forbidden:** `DELETE http://localhost:3000/api/ecommerce/records/1` using `Customer` Bearer Token $\rightarrow$ `403 Forbidden`.

---
### 🔹 Question 7 – Banking Management Role-Based Access Control (`banking.js`)
* **Roles:** `Admin` (CRUD) | `Manager` (Add, View, Update) | `Clerk` (View only)
* **Endpoint:** `http://localhost:3000/api/banking/records`
* **Register Clerk (`POST /api/register`):**
```json
{
  "name": "Clerk User",
  "email": "clerk_banking@test.com",
  "password": "Password123",
  "role": "Clerk"
}
```
* **Test 403 Forbidden:** `DELETE http://localhost:3000/api/banking/records/1` using `Clerk` Bearer Token $\rightarrow$ `403 Forbidden`.

---
### 🔹 Question 8 – Hotel Management Role-Based Access Control (`hotel.js`)
* **Roles:** `Admin` (CRUD) | `Receptionist` (Add, View, Update) | `Guest` (View only)
* **Endpoint:** `http://localhost:3000/api/hotel/records`
* **Register Guest (`POST /api/register`):**
```json
{
  "name": "Guest User",
  "email": "guest_hotel@test.com",
  "password": "Password123",
  "role": "Guest"
}
```
* **Test 403 Forbidden:** `DELETE http://localhost:3000/api/hotel/records/1` using `Guest` Bearer Token $\rightarrow$ `403 Forbidden`.

---
