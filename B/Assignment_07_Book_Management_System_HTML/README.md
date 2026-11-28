# Assignment 7 – Book Management System

**Topic / Original Level:** Node.js, Express.js, HTML, CRUD and HTTP Status Codes  
**Default Port:** 3000  

---

## 📌 Project Overview
This project contains solutions for all 5 questions of **Assignment 7 – Book Management System**.
All servers run with Node.js and Express.js on Port 3000.

---

## 📂 Files Included
```text
Assignment_07_Book_Management_System_HTML/
├── package.json
├── README.md
├── library.js  # Question 1 – Library Management System
├── product.js  # Question 2 – Product Management System
├── studentBooks.js  # Question 3 – Student Book Management System
├── magazine.js  # Question 4 – Magazine Management System
├── materials.js  # Question 5 – Course Material Management System
```

---

## 🚀 How to Run
```bash
cd Assignment_07_Book_Management_System_HTML
node <filename>.js
```
Example:
```bash
node library.js
```

---

## 📝 Questions & API Specifications

> 🌐 **HTML Interface:** Visit `http://localhost:3000/` in your browser to view the interactive management system with live table, forms, and CRUD operations!

### 🔹 Question 1 – Library Management System (`library.js`)
**Endpoint:** `/api/library`  
**Fields:** ID, Title, Author, Price

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/library` | `200` |
| `GET` | `/api/library/:id` | `200` / `404` |
| `POST` | `/api/library` | `201` |
| `PUT` | `/api/library/:id` | `200` / `404` |
| `PATCH` | `/api/library/:id` | `200` / `404` |
| `DELETE` | `/api/library/:id` | `200` / `404` |

---

### 🔹 Question 2 – Product Management System (`product.js`)
**Endpoint:** `/api/products`  
**Fields:** ID, Name, Category, Price

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/products` | `200` |
| `GET` | `/api/products/:id` | `200` / `404` |
| `POST` | `/api/products` | `201` |
| `PUT` | `/api/products/:id` | `200` / `404` |
| `PATCH` | `/api/products/:id` | `200` / `404` |
| `DELETE` | `/api/products/:id` | `200` / `404` |

---

### 🔹 Question 3 – Student Book Management System (`studentBooks.js`)
**Endpoint:** `/api/books`  
**Fields:** ID, Title, Author, Price

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/books` | `200` |
| `GET` | `/api/books/:id` | `200` / `404` |
| `POST` | `/api/books` | `201` |
| `PUT` | `/api/books/:id` | `200` / `404` |
| `PATCH` | `/api/books/:id` | `200` / `404` |
| `DELETE` | `/api/books/:id` | `200` / `404` |

---

### 🔹 Question 4 – Magazine Management System (`magazine.js`)
**Endpoint:** `/api/magazines`  
**Fields:** ID, Name, Publisher, Price

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/magazines` | `200` |
| `GET` | `/api/magazines/:id` | `200` / `404` |
| `POST` | `/api/magazines` | `201` |
| `PUT` | `/api/magazines/:id` | `200` / `404` |
| `PATCH` | `/api/magazines/:id` | `200` / `404` |
| `DELETE` | `/api/magazines/:id` | `200` / `404` |

---

### 🔹 Question 5 – Course Material Management System (`materials.js`)
**Endpoint:** `/api/materials`  
**Fields:** ID, Title, Subject, Author

| Method | Endpoint | Expected Status Code |
|---|---|---|
| `GET` | `/api/materials` | `200` |
| `GET` | `/api/materials/:id` | `200` / `404` |
| `POST` | `/api/materials` | `201` |
| `PUT` | `/api/materials/:id` | `200` / `404` |
| `PATCH` | `/api/materials/:id` | `200` / `404` |
| `DELETE` | `/api/materials/:id` | `200` / `404` |

---

## 🎯 Exam & Viva Quick Tips
1. **Status Code 200**: Standard response for successful HTTP requests.
2. **Status Code 201**: Request succeeded and led to the creation of a new resource.
3. **Status Code 400**: Client error due to malformed request syntax or validation error.
4. **Status Code 404**: The requested resource was not found on the server.
5. **Middleware**: Function with signature `(req, res, next)` or `(err, req, res, next)` for error handling.