# Assignment 13 – Student Database Schema Using Mongoose

**Topic / Concepts:** Mongoose Schema, Required Validation, Unique Email / Key, POST and GET  
**Default Port:** 3000  

---

## 📌 Project Overview
Demonstrates **Mongoose Schema Design**:
- `required: [true, '...']`: Rejects payloads missing mandatory fields with **HTTP 400 Validation Error**.
- `unique: true`: Rejects duplicate entries with **HTTP 400 Duplicate Key Error**.

---

## 📂 Project Structure
```text
Assignment_13_Student_Database_Schema_Mongoose/
├── node_modules/
├── package.json
├── README.md
├── employee.js  # Q1: Employee Schema (Name, Email unique, Mobile, etc.)
├── faculty.js   # Q2: Faculty Schema (Name, Email unique, Mobile, etc.)
├── product.js   # Q3: Product Schema (Product Code unique, Price, etc.)
├── book.js       # Q4: Book Schema (ISBN unique, Title, Author, etc.)
├── course.js     # Q5: Course Schema (Course Code unique, Name, etc.)
├── student.js    # Q6: Student Schema (Roll Number unique, Name, Email, etc.)
├── department.js # Q7: Department Schema (Department Code unique, HOD, etc.)
└── exam.js       # Q8: Exam Schema (Exam Code unique, Course Code, Date, etc.)
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Employee Database Schema Using Mongoose (`employee.js`)
* **Base Endpoint:** `http://localhost:3000/api/employees`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Tanmay Deshmukh",
  "email": "tanmay.deshmukh@company.com",
  "mobile": "9812345678",
  "department": "R&D",
  "salary": 92000,
  "designation": "Tech Lead",
  "address": "Baner, Pune"
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/employees`
* **Body (raw JSON):**
```json
{
  "department": "R&D",
  "salary": 92000
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/employees`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Faculty Database Schema Using Mongoose (`faculty.js`)
* **Base Endpoint:** `http://localhost:3000/api/faculty`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Dr. Sunita Kulkarni",
  "email": "sunita.kulkarni@college.edu",
  "mobile": "9823456781",
  "department": "Computer Science",
  "designation": "Professor",
  "qualification": "Ph.D Computer Engineering",
  "experience": "15 Years"
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Body (raw JSON):**
```json
{
  "department": "Computer Science"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/faculty`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Product Database Schema Using Mongoose (`product.js`)
* **Base Endpoint:** `http://localhost:3000/api/products`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "productName": "Wireless Mechanical Keyboard",
  "productCode": "KB-WL-901",
  "category": "Electronics",
  "price": 3800,
  "quantity": 50,
  "description": "RGB Backlit Bluetooth Mechanical Keyboard"
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Body (raw JSON):**
```json
{
  "category": "Electronics"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/products`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Book Database Schema Using Mongoose (`book.js`)
* **Base Endpoint:** `http://localhost:3000/api/books`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "title": "Designing Data-Intensive Applications",
  "isbn": "978-1449373320",
  "author": "Martin Kleppmann",
  "publisher": "O'Reilly Media",
  "category": "Software Architecture",
  "price": 1450
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Body (raw JSON):**
```json
{
  "publisher": "O'Reilly Media"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Course Database Schema Using Mongoose (`course.js`)
* **Base Endpoint:** `http://localhost:3000/api/courses`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/courses`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "courseName": "Cloud Architecture & DevOps",
  "courseCode": "CS-CLD-601",
  "duration": "1 Semester",
  "fees": 30000,
  "instructor": "Dr. Vikas Thorat",
  "semester": "Semester 6"
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/courses`
* **Body (raw JSON):**
```json
{
  "duration": "1 Semester"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/courses`
* **Expected Status:** `200 OK`

---
### 🔹 Question 6 – Student Database Schema Using Mongoose (`student.js`)
* **Base Endpoint:** `http://localhost:3000/api/students`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Aarav Patil",
  "rollNumber": "CS-2026-101",
  "email": "aarav.patil@college.edu",
  "mobile": "9876543210",
  "department": "Computer Science",
  "semester": "Semester 6",
  "cgpa": 8.9
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Body (raw JSON):**
```json
{
  "department": "Computer Science"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students`
* **Expected Status:** `200 OK`

---
### 🔹 Question 7 – Department Database Schema Using Mongoose (`department.js`)
* **Base Endpoint:** `http://localhost:3000/api/departments`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/departments`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "departmentName": "Computer Science & Engineering",
  "departmentCode": "DEPT-CSE",
  "hodName": "Dr. Sunita Kulkarni",
  "building": "Academic Block A",
  "totalSeats": 120,
  "establishedYear": 2005
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/departments`
* **Body (raw JSON):**
```json
{
  "building": "Academic Block A"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/departments`
* **Expected Status:** `200 OK`

---
### 🔹 Question 8 – Exam Database Schema Using Mongoose (`exam.js`)
* **Base Endpoint:** `http://localhost:3000/api/exams`

#### Test 1: POST Valid Record (Expect 201 Created)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/exams`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "examName": "End Semester Examination",
  "examCode": "EXM-CS601-2026",
  "courseCode": "CS-CLD-601",
  "examDate": "2026-12-15",
  "maxMarks": 100,
  "roomNumber": "Hall-204"
}
```
* **Expected Status:** `201 Created`

#### Test 2: Validation Failure Test - Missing Required Fields (Expect 400 Bad Request)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/exams`
* **Body (raw JSON):**
```json
{
  "roomNumber": "Hall-204"
}
```
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Validation Error: Path is required."`

#### Test 3: Unique Constraint Test - Duplicate Key (Expect 400 Bad Request)
* Click **Send** on Test 1's valid payload a second time.
* **Expected Status:** `400 Bad Request`  
* **Error Response:** `"Duplicate Key Error: A record with this unique field already exists."`

#### Test 4: GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/exams`
* **Expected Status:** `200 OK`

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील

### 1. Employee Schema (`employee.js`):
* **Database:** `collegeDB`
* **Collection:** `employees_schema`
* **Unique Key:** `email` (Duplicate email टाकल्यास Compass मध्ये इन्सर्ट होत नाही आणि Mongoose Error देईल)
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d001"),
  "name": "Tanmay Deshmukh",
  "email": "tanmay.deshmukh@company.com",
  "mobile": "9812345678",
  "department": "R&D",
  "salary": 92000,
  "designation": "Tech Lead",
  "address": "Baner, Pune",
  "__v": 0
}
```

### 2. Faculty Schema (`faculty.js`):
* **Database:** `collegeDB`
* **Collection:** `faculty_schema`
* **Unique Key:** `email`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d002"),
  "name": "Dr. Sunita Kulkarni",
  "email": "sunita.kulkarni@college.edu",
  "mobile": "9823456781",
  "department": "Computer Science",
  "designation": "Professor",
  "qualification": "Ph.D Computer Engineering",
  "experience": "15 Years",
  "__v": 0
}
```

### 3. Product Schema (`product.js`):
* **Database:** `collegeDB`
* **Collection:** `products_schema`
* **Unique Key:** `productCode`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d003"),
  "productName": "Wireless Mechanical Keyboard",
  "productCode": "KB-WL-901",
  "category": "Electronics",
  "price": 3800,
  "quantity": 50,
  "description": "RGB Backlit Bluetooth Mechanical Keyboard",
  "__v": 0
}
```

### 4. Book Schema (`book.js`):
* **Database:** `libraryDB`
* **Collection:** `books_schema`
* **Unique Key:** `isbn`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d004"),
  "title": "Designing Data-Intensive Applications",
  "isbn": "978-1449373320",
  "author": "Martin Kleppmann",
  "publisher": "O'Reilly Media",
  "category": "Software Architecture",
  "price": 1450,
  "__v": 0
}
```

### 5. Course Schema (`course.js`):
* **Database:** `collegeDB`
* **Collection:** `courses_schema`
* **Unique Key:** `courseCode`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d005"),
  "courseName": "Cloud Architecture & DevOps",
  "courseCode": "CS-CLD-601",
  "duration": "1 Semester",
  "fees": 30000,
  "instructor": "Dr. Vikas Thorat",
  "semester": "Semester 6",
  "__v": 0
}
```

### 6. Student Schema (`student.js`):
* **Database:** `collegeDB`
* **Collection:** `students_schema`
* **Unique Key:** `rollNumber`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d006"),
  "name": "Aarav Patil",
  "rollNumber": "CS-2026-101",
  "email": "aarav.patil@college.edu",
  "mobile": "9876543210",
  "department": "Computer Science",
  "semester": "Semester 6",
  "cgpa": 8.9,
  "__v": 0
}
```

### 7. Department Schema (`department.js`):
* **Database:** `collegeDB`
* **Collection:** `departments_schema`
* **Unique Key:** `departmentCode`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d007"),
  "departmentName": "Computer Science & Engineering",
  "departmentCode": "DEPT-CSE",
  "hodName": "Dr. Sunita Kulkarni",
  "building": "Academic Block A",
  "totalSeats": 120,
  "establishedYear": 2005,
  "__v": 0
}
```

### 8. Exam Schema (`exam.js`):
* **Database:** `collegeDB`
* **Collection:** `exams_schema`
* **Unique Key:** `examCode`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a2c3d4e5f6a7b8c9d008"),
  "examName": "End Semester Examination",
  "examCode": "EXM-CS601-2026",
  "courseCode": "CS-CLD-601",
  "examDate": "2026-12-15",
  "maxMarks": 100,
  "roomNumber": "Hall-204",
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
   - Database मधील **`employees_schema`** कलेक्शनवर क्लिक करा.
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
db.employees_schema.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.employees_schema.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.employees_schema.countDocuments()
```
