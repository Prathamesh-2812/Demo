# Assignment 18 – MVC Architecture Using Node.js, Express.js and MongoDB

**Topic / Concepts:** Mongoose Model, Controller Functions, CRUD Routes, Model/View/Controller Folders, Postman  
**Default Port:** 3000  

---

## 📌 MVC Design:
- **`models/`**: Mongoose Data Schema & Model
- **`controllers/`**: Logic for getAll, getById, create, update, delete
- **`routes/`**: Express Router endpoints
- **`views/`**: Front-end templates

---

## 📂 Project Structure
```text
Assignment_18_MVC_Architecture_Node_Express_MongoDB/
├── models/
│   ├── Student.js
│   ├── Product.js
│   ├── Book.js
│   ├── Faculty.js
│   └── Course.js
├── controllers/
│   ├── studentController.js
│   ├── productController.js
│   ├── bookController.js
│   ├── facultyController.js
│   └── courseController.js
├── routes/
│   ├── studentRoutes.js
│   ├── productRoutes.js
│   ├── bookRoutes.js
│   ├── facultyRoutes.js
│   └── courseRoutes.js
├── views/
│   └── index.html
├── student.js   # Question 1: Student MVC Server -> /api/students
├── product.js   # Question 2: Product MVC Server -> /api/products
├── book.js      # Question 3: Book MVC Server -> /api/books
├── faculty.js   # Question 4: Faculty MVC Server -> /api/faculty
└── course.js    # Question 5: Course MVC Server -> /api/courses
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Student Management System Using MVC Architecture (`student.js`)
* **Base Endpoint:** `http://localhost:3000/api/students`

#### 1. POST (Create Record via Controller)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/students`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Gaurav More",
  "rollNo": 105,
  "course": "Information Technology",
  "marks": 87
}
```
* **Expected Status:** `201 Created`
* *Copy the `_id` from the returned JSON response.*

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/students`
* **Expected Status:** `200 OK`

#### 3. PUT (Update Record via Controller)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/students/<INSERT_COPIED_ID>`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "marks": 94,
  "course": "AI & Data Science"
}
```
* **Expected Status:** `200 OK`

#### 4. DELETE (Delete Record via Controller)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/students/<INSERT_COPIED_ID>`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Product Management System Using MVC Architecture (`product.js`)
* **Base Endpoint:** `http://localhost:3000/api/products`

#### 1. POST (Create Record via Controller)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/products`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "4K Ultra HD Monitor",
  "category": "Electronics",
  "price": 28500,
  "stock": 15
}
```
* **Expected Status:** `201 Created`
* *Copy the `_id` from the returned JSON response.*

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/products`
* **Expected Status:** `200 OK`

#### 3. PUT (Update Record via Controller)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/products/<INSERT_COPIED_ID>`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 26999,
  "stock": 18
}
```
* **Expected Status:** `200 OK`

#### 4. DELETE (Delete Record via Controller)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/products/<INSERT_COPIED_ID>`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Book Management System Using MVC Architecture (`book.js`)
* **Base Endpoint:** `http://localhost:3000/api/books`

#### 1. POST (Create Record via Controller)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "title": "Refactoring",
  "author": "Martin Fowler",
  "price": 850,
  "isbn": "978-0201485677"
}
```
* **Expected Status:** `201 Created`
* *Copy the `_id` from the returned JSON response.*

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books`
* **Expected Status:** `200 OK`

#### 3. PUT (Update Record via Controller)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/books/<INSERT_COPIED_ID>`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 920
}
```
* **Expected Status:** `200 OK`

#### 4. DELETE (Delete Record via Controller)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/books/<INSERT_COPIED_ID>`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Faculty Management System Using MVC Architecture (`faculty.js`)
* **Base Endpoint:** `http://localhost:3000/api/faculty`

#### 1. POST (Create Record via Controller)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/faculty`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Dr. Snehal Kulkarni",
  "department": "Electronics",
  "designation": "Professor",
  "salary": 96000
}
```
* **Expected Status:** `201 Created`
* *Copy the `_id` from the returned JSON response.*

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/faculty`
* **Expected Status:** `200 OK`

#### 3. PUT (Update Record via Controller)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/faculty/<INSERT_COPIED_ID>`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "salary": 105000
}
```
* **Expected Status:** `200 OK`

#### 4. DELETE (Delete Record via Controller)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/faculty/<INSERT_COPIED_ID>`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Course Management System Using MVC Architecture (`course.js`)
* **Base Endpoint:** `http://localhost:3000/api/courses`

#### 1. POST (Create Record via Controller)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/courses`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Mastering Full Stack Development",
  "duration": "6 Months",
  "fees": 45000,
  "instructor": "Prof. Shinde"
}
```
* **Expected Status:** `201 Created`
* *Copy the `_id` from the returned JSON response.*

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/courses`
* **Expected Status:** `200 OK`

#### 3. PUT (Update Record via Controller)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/courses/<INSERT_COPIED_ID>`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "fees": 40000
}
```
* **Expected Status:** `200 OK`

#### 4. DELETE (Delete Record via Controller)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/courses/<INSERT_COPIED_ID>`
* **Expected Status:** `200 OK`

---


---

## 🍃 MongoDB Databases, Collections आणि Documents तपशील (MVC Mongoose Models)

MVC आर्किटेक्चरमध्ये Mongoose मॉडेलनुसार Collections तयार होतात:

| प्रश्न | Model | Database | Collection |
|---|---|---|---|
| Q1 Student | `models/Student.js` | `collegeDB` | `students` |
| Q2 Product | `models/Product.js` | `collegeDB` | `products` |
| Q3 Book | `models/Book.js` | `collegeDB` | `books` |
| Q4 Faculty | `models/Faculty.js` | `collegeDB` | `faculties` |
| Q5 Course | `models/Course.js` | `collegeDB` | `courses` |

### MongoDB Document चे स्वरूप (उदा. Student):
```json
{
  "_id": ObjectId("6740a7c8d9e0f1a2b3c4d555"),
  "name": "Gaurav More",
  "rollNo": 105,
  "course": "Information Technology",
  "marks": 87,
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
   - Database मधील **`students`** कलेक्शनवर क्लिक करा.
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
db.students.find().pretty()

# 6. विशिष्ट ID चे Document शोधण्यासाठी:
db.students.find({ id: 101 })

# 7. Document मोजण्यासाठी:
db.students.countDocuments()
```

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Employee Management System Using MVC (`employee.js`)
* **Files:** `models/Employee.js`, `controllers/employeeController.js`, `routes/employeeRoutes.js`
* **Endpoint:** `http://localhost:3000/api/employees`
* **POST Body:**
```json
{
  "name": "Rohan Deshmukh",
  "empId": 201,
  "department": "Engineering",
  "salary": 78000
}
```
* **PUT Body:**
```json
{
  "salary": 85000,
  "department": "Cloud"
}
```

---
### 🔹 Question 7 – Customer Management System Using MVC (`customer.js`)
* **Files:** `models/Customer.js`, `controllers/customerController.js`, `routes/customerRoutes.js`
* **Endpoint:** `http://localhost:3000/api/customers`
* **POST Body:**
```json
{
  "name": "Priya Nair",
  "email": "priya@example.com",
  "mobile": "9820112233",
  "city": "Pune"
}
```
* **PUT Body:**
```json
{
  "city": "Mumbai"
}
```

---
### 🔹 Question 8 – Doctor Management System Using MVC (`doctor.js`)
* **Files:** `models/Doctor.js`, `controllers/doctorController.js`, `routes/doctorRoutes.js`
* **Endpoint:** `http://localhost:3000/api/doctors`
* **POST Body:**
```json
{
  "name": "Dr. Rajesh Kadam",
  "specialization": "Cardiology",
  "experience": "14 Years",
  "fees": 1000
}
```
* **PUT Body:**
```json
{
  "fees": 1200
}
```

---
