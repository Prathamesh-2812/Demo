# Assignment 12 – CRUD Operations Using MongoDB and Mongoose

**Concepts:** Node.js, Express.js, MongoDB, Mongoose, Schema, Model, CRUD, Postman  
**Default Port:** 3000  
**MongoDB URI:** `mongodb://127.0.0.1:27017/collegeDB` (or `libraryDB`)  

---

## 📌 Project Overview
This project implements complete CRUD REST APIs connected to **MongoDB** using **Mongoose ODM**.
Each question has a dedicated Schema and Model, connecting to local MongoDB Compass / MongoDB Daemon.

---

## 📂 Project Structure
```text
Assignment_12_CRUD_Operations_MongoDB_Mongoose/
├── node_modules/
├── package.json
├── README.md
├── employee.js   # Question 1: Employee Management REST API (collegeDB -> employees)
├── books.js      # Question 2: Book Management REST API (libraryDB -> books)
├── student.js    # Question 3: Student Management REST API (collegeDB -> students)
├── courses.js    # Question 4: Course Management REST API (collegeDB -> courses)
├── inventory.js  # Question 5: Product Inventory REST API (collegeDB -> inventory)
├── faculty.js    # Question 6: Faculty Management REST API (collegeDB -> faculties)
├── exams.js      # Question 7: Exam Schedule Management REST API (collegeDB -> exams)
└── attendance.js # Question 8: Student Attendance Management REST API (collegeDB -> attendance)
```

---

## 🚀 How to Run and Test in Postman

### 1. Start MongoDB
Make sure MongoDB server is running (e.g. through MongoDB Compass or Service).

### 2. Run the Desired Question
```bash
node employee.js   # For Q1
node books.js      # For Q2
node student.js    # For Q3
node courses.js    # For Q4
node inventory.js  # For Q5
node faculty.js    # For Q6
node exams.js      # For Q7
node attendance.js # For Q8
```

---

## 📮 Detailed Postman Testing Guide

### 🔹 Question: Employee REST API (`employee.js`)
* **Database:** `collegeDB`
* **Collection:** `employees`
* **Base Endpoint:** `http://localhost:3000/api/employees`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/employees` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/employees` | Get all records | None | `200 OK` |
| `GET` | `/api/employees/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/employees/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/employees/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/employees`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 101,
  "name": "Rahul Verma",
  "department": "Computer Science",
  "salary": 75000,
  "email": "rahul.verma@college.edu"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/employees`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/employees/101`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/employees/101`
   - Body -> raw -> JSON:
```json
{
  "salary": 82000,
  "department": "IT"
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/employees/101`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Book REST API (`books.js`)
* **Database:** `libraryDB`
* **Collection:** `books`
* **Base Endpoint:** `http://localhost:3000/api/books`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/books` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/books` | Get all records | None | `200 OK` |
| `GET` | `/api/books/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/books/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/books/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/books`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 201,
  "title": "Node.js Fundamentals",
  "author": "John Doe",
  "price": 650,
  "category": "Programming"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/books`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/books/201`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/books/201`
   - Body -> raw -> JSON:
```json
{
  "price": 720
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/books/201`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Student REST API (`student.js`)
* **Database:** `collegeDB`
* **Collection:** `students`
* **Base Endpoint:** `http://localhost:3000/api/students`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/students` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/students` | Get all records | None | `200 OK` |
| `GET` | `/api/students/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/students/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/students/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/students`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 301,
  "name": "Pooja Patil",
  "email": "pooja.patil@student.edu",
  "course": "B.Tech Computer",
  "semester": "Semester 6"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/students`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/students/301`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/students/301`
   - Body -> raw -> JSON:
```json
{
  "semester": "Semester 7"
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/students/301`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Course REST API (`courses.js`)
* **Database:** `collegeDB`
* **Collection:** `courses`
* **Base Endpoint:** `http://localhost:3000/api/courses`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/courses` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/courses` | Get all records | None | `200 OK` |
| `GET` | `/api/courses/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/courses/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/courses/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/courses`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 401,
  "name": "Full Stack Web Development",
  "duration": "6 Months",
  "fees": 45000,
  "instructor": "Prof. S. Joshi"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/courses`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/courses/401`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/courses/401`
   - Body -> raw -> JSON:
```json
{
  "fees": 40000
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/courses/401`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Product Inventory REST API (`inventory.js`)
* **Database:** `collegeDB`
* **Collection:** `inventory`
* **Base Endpoint:** `http://localhost:3000/api/inventory`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/inventory` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/inventory` | Get all records | None | `200 OK` |
| `GET` | `/api/inventory/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/inventory/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/inventory/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/inventory`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 501,
  "name": "Wireless Projector",
  "category": "Electronics",
  "price": 32000,
  "quantity": 12
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/inventory`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/inventory/501`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/inventory/501`
   - Body -> raw -> JSON:
```json
{
  "quantity": 15,
  "price": 30000
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/inventory/501`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Faculty Management REST API (`faculty.js`)
* **Database:** `collegeDB`
* **Collection:** `faculties`
* **Base Endpoint:** `http://localhost:3000/api/faculties`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/faculties` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/faculties` | Get all records | None | `200 OK` |
| `GET` | `/api/faculties/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/faculties/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/faculties/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/faculties`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 601,
  "name": "Dr. Amit Kulkarni",
  "department": "Computer Science",
  "designation": "Associate Professor",
  "email": "amit.kulkarni@college.edu",
  "experience": 10
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/faculties`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/faculties/601`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/faculties/601`
   - Body -> raw -> JSON:
```json
{
  "designation": "Professor",
  "experience": 11
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/faculties/601`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Exam Schedule Management REST API (`exams.js`)
* **Database:** `collegeDB`
* **Collection:** `exams`
* **Base Endpoint:** `http://localhost:3000/api/exams`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/exams` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/exams` | Get all records | None | `200 OK` |
| `GET` | `/api/exams/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/exams/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/exams/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/exams`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 701,
  "subject": "Database Management Systems",
  "course": "MCA",
  "date": "2026-12-15",
  "maxMarks": 100,
  "room": "Lab-204"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/exams`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/exams/701`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/exams/701`
   - Body -> raw -> JSON:
```json
{
  "room": "Hall-101",
  "date": "2026-12-16"
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/exams/701`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---
### 🔹 Question: Student Attendance Management REST API (`attendance.js`)
* **Database:** `collegeDB`
* **Collection:** `attendance`
* **Base Endpoint:** `http://localhost:3000/api/attendance`

| Method | Endpoint | Description | Postman Body | Expected Status |
|---|---|---|---|---|
| `POST` | `/api/attendance` | Add new record | `raw JSON` | `201 Created` |
| `GET` | `/api/attendance` | Get all records | None | `200 OK` |
| `GET` | `/api/attendance/:id` | Get record by ID | None | `200 OK` / `404` |
| `PUT` | `/api/attendance/:id` | Update record | `raw JSON` | `200 OK` / `404` |
| `DELETE` | `/api/attendance/:id` | Delete record | None | `200 OK` / `404` |

#### Postman Request Steps:
1. **POST (Add Record):**
   - Method: `POST`
   - URL: `http://localhost:3000/api/attendance`
   - Headers: `Content-Type: application/json`
   - Body -> raw -> JSON:
```json
{
  "id": 801,
  "studentId": 301,
  "studentName": "Priya Deshmukh",
  "course": "MCA",
  "date": "2026-12-02",
  "status": "Present"
}
```
   - Click **Send** $\rightarrow$ Check Status: `201 Created`.

2. **GET All:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/attendance`
   - Click **Send** $\rightarrow$ Status `200 OK` with JSON array.

3. **GET by ID:**
   - Method: `GET`
   - URL: `http://localhost:3000/api/attendance/801`
   - Click **Send** $\rightarrow$ Status `200 OK`.

4. **PUT (Update):**
   - Method: `PUT`
   - URL: `http://localhost:3000/api/attendance/801`
   - Body -> raw -> JSON:
```json
{
  "status": "Absent"
}
```
   - Click **Send** $\rightarrow$ Status `200 OK`.

5. **DELETE:**
   - Method: `DELETE`
   - URL: `http://localhost:3000/api/attendance/801`
   - Click **Send** $\rightarrow$ Status `200 OK`.

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील

खालीलप्रमाणे प्रत्येक प्रश्नाचा Database, Collection आणि MongoDB मधील Document चा प्रत्यक्ष फॉरमॅट दिला आहे:

### 1. Employee Management (`employee.js`):
* **Database:** `collegeDB`
* **Collection:** `employees`
* **MongoDB Document Structure (Compass मध्ये कसा दिसेल):**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d0"),
  "id": 101,
  "name": "Rahul Verma",
  "department": "Computer Science",
  "salary": 75000,
  "email": "rahul.verma@college.edu",
  "__v": 0
}
```

### 2. Book Management (`books.js`):
* **Database:** `libraryDB`
* **Collection:** `books`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d1"),
  "id": 201,
  "title": "Node.js Fundamentals",
  "author": "John Doe",
  "price": 650,
  "category": "Programming",
  "__v": 0
}
```

### 3. Student Management (`student.js`):
* **Database:** `collegeDB`
* **Collection:** `students`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d2"),
  "id": 301,
  "name": "Pooja Patil",
  "email": "pooja.patil@student.edu",
  "course": "B.Tech Computer",
  "semester": "Semester 6",
  "__v": 0
}
```

### 4. Course Management (`courses.js`):
* **Database:** `collegeDB`
* **Collection:** `courses`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d3"),
  "id": 401,
  "name": "Full Stack Web Development",
  "duration": "6 Months",
  "fees": 45000,
  "instructor": "Prof. S. Joshi",
  "__v": 0
}
```

### 5. Product Inventory (`inventory.js`):
* **Database:** `collegeDB`
* **Collection:** `inventory`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d4"),
  "id": 501,
  "name": "Wireless Projector",
  "category": "Electronics",
  "price": 32000,
  "quantity": 12,
  "__v": 0
}
```

### 6. Faculty Management (`faculty.js`):
* **Database:** `collegeDB`
* **Collection:** `faculties`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d5"),
  "id": 601,
  "name": "Dr. Amit Kulkarni",
  "department": "Computer Science",
  "designation": "Associate Professor",
  "email": "amit.kulkarni@college.edu",
  "experience": 10,
  "__v": 0
}
```

### 7. Exam Schedule Management (`exams.js`):
* **Database:** `collegeDB`
* **Collection:** `exams`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d6"),
  "id": 701,
  "subject": "Database Management Systems",
  "course": "MCA",
  "date": "2026-12-15",
  "maxMarks": 100,
  "room": "Lab-204",
  "__v": 0
}
```

### 8. Student Attendance Management (`attendance.js`):
* **Database:** `collegeDB`
* **Collection:** `attendance`
* **MongoDB Document Structure:**
```json
{
  "_id": ObjectId("6740a1b2c3d4e5f6a7b8c9d7"),
  "id": 801,
  "studentId": 301,
  "studentName": "Priya Deshmukh",
  "course": "MCA",
  "date": "2026-12-02",
  "status": "Present",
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
   - Database मधील **`employees`** कलेक्शनवर क्लिक करा.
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
db.employees.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.employees.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.employees.countDocuments()
```
