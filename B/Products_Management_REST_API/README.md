# Assignment 4 – Products Management REST API

**Topic / Concepts:** Express, REST API, GET, POST, PUT, PATCH and DELETE  
**Port:** 3000  

---

## 📌 Project Overview
This project contains complete RESTful API solutions for all 5 questions.
Below is the **exact JSON payload** to copy-paste into **Postman** for each question.

---

## 📂 Project Structure
```text
Assignment_04_Products_Management_REST_API/
├── node_modules/
├── package.json
├── README.md
├── mobiles.js   # Question 1: Mobile Management REST API
├── books.js     # Question 2: Book Management REST API
├── laptops.js   # Question 3: Laptop Management REST API
├── grocery.js   # Question 4: Grocery Management REST API
└── sports.js    # Question 5: Sports Equipment Management REST API
```

---

## 📮 Postman Testing Guide (With Exact JSON Code)

### 🔹 Question 1 – Mobile Management REST API (`mobiles.js`)
* **Base Endpoint:** `http://localhost:3000/api/mobiles`

#### 1. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/mobiles`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "OnePlus 12",
  "brand": "OnePlus",
  "price": 64999,
  "ram": "16GB",
  "storage": "256GB"
}
```
* **Expected Status:** `201 Created`

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/mobiles`
* **Expected Status:** `200 OK`

#### 3. GET Single Record By ID
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/mobiles/1`
* **Expected Status:** `200 OK`

#### 4. PUT (Full Update / Replace)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/mobiles/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "OnePlus 12 Pro",
  "brand": "OnePlus",
  "price": 69999,
  "ram": "16GB",
  "storage": "512GB"
}
```
* **Expected Status:** `200 OK`

#### 5. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/mobiles/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 62999
}
```
* **Expected Status:** `200 OK`

#### 6. DELETE (Remove Record)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/mobiles/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 2 – Book Management REST API (`books.js`)
* **Base Endpoint:** `http://localhost:3000/api/books`

#### 1. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/books`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "title": "Mastering Node.js",
  "author": "David Mark",
  "price": 650,
  "genre": "Web Development"
}
```
* **Expected Status:** `201 Created`

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books`
* **Expected Status:** `200 OK`

#### 3. GET Single Record By ID
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/books/1`
* **Expected Status:** `200 OK`

#### 4. PUT (Full Update / Replace)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/books/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "title": "Mastering Node.js & Express",
  "author": "David Mark",
  "price": 720,
  "genre": "Web Development"
}
```
* **Expected Status:** `200 OK`

#### 5. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/books/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 599
}
```
* **Expected Status:** `200 OK`

#### 6. DELETE (Remove Record)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/books/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 3 – Laptop Management REST API (`laptops.js`)
* **Base Endpoint:** `http://localhost:3000/api/laptops`

#### 1. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/laptops`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "brand": "Lenovo",
  "model": "ThinkPad E14",
  "price": 68000,
  "processor": "Intel Core i5",
  "ram": "16GB"
}
```
* **Expected Status:** `201 Created`

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/laptops`
* **Expected Status:** `200 OK`

#### 3. GET Single Record By ID
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/laptops/1`
* **Expected Status:** `200 OK`

#### 4. PUT (Full Update / Replace)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/laptops/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "brand": "Lenovo",
  "model": "ThinkPad E14 Gen 5",
  "price": 74000,
  "processor": "Intel Core i7",
  "ram": "16GB"
}
```
* **Expected Status:** `200 OK`

#### 5. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/laptops/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 66500
}
```
* **Expected Status:** `200 OK`

#### 6. DELETE (Remove Record)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/laptops/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 4 – Grocery Management REST API (`grocery.js`)
* **Base Endpoint:** `http://localhost:3000/api/grocery`

#### 1. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/grocery`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Almonds",
  "category": "Dry Fruits",
  "price": 850,
  "quantity": "1 kg"
}
```
* **Expected Status:** `201 Created`

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/grocery`
* **Expected Status:** `200 OK`

#### 3. GET Single Record By ID
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/grocery/1`
* **Expected Status:** `200 OK`

#### 4. PUT (Full Update / Replace)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/grocery/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "California Almonds",
  "category": "Dry Fruits",
  "price": 920,
  "quantity": "1 kg"
}
```
* **Expected Status:** `200 OK`

#### 5. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/grocery/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 800
}
```
* **Expected Status:** `200 OK`

#### 6. DELETE (Remove Record)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/grocery/1`
* **Expected Status:** `200 OK`

---
### 🔹 Question 5 – Sports Equipment Management REST API (`sports.js`)
* **Base Endpoint:** `http://localhost:3000/api/sports`

#### 1. POST (Add New Record)
* **Method:** `POST`
* **URL:** `http://localhost:3000/api/sports`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Tennis Racket",
  "category": "Tennis",
  "price": 4500,
  "brand": "Wilson"
}
```
* **Expected Status:** `201 Created`

#### 2. GET All Records
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/sports`
* **Expected Status:** `200 OK`

#### 3. GET Single Record By ID
* **Method:** `GET`
* **URL:** `http://localhost:3000/api/sports/1`
* **Expected Status:** `200 OK`

#### 4. PUT (Full Update / Replace)
* **Method:** `PUT`
* **URL:** `http://localhost:3000/api/sports/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "name": "Pro Tennis Racket",
  "category": "Tennis",
  "price": 5200,
  "brand": "Wilson"
}
```
* **Expected Status:** `200 OK`

#### 5. PATCH (Partial Update)
* **Method:** `PATCH`
* **URL:** `http://localhost:3000/api/sports/1`
* **Headers:** `Content-Type: application/json`
* **Body (raw JSON):**
```json
{
  "price": 4200
}
```
* **Expected Status:** `200 OK`

#### 6. DELETE (Remove Record)
* **Method:** `DELETE`
* **URL:** `http://localhost:3000/api/sports/1`
* **Expected Status:** `200 OK`

---
