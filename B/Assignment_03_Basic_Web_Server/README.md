# Assignment 3 – Basic Web Server Using Node.js and Express.js

**Topic / Original Level:** Express Server, GET Routes, Port 3000, Browser Testing  
**Default Port:** 3000  

---

## 📌 Project Overview
This project contains solutions for all 5 questions of **Assignment 3 – Basic Web Server Using Node.js and Express.js**.
All servers run with Node.js and Express.js on Port 3000.

---

## 📂 Files Included
```text
Assignment_03_Basic_Web_Server/
├── package.json
├── README.md
├── college.js  # Question 1 – College Information Web Server
├── student.js  # Question 2 – Student Information Web Server
├── shopping.js  # Question 3 – Shopping Information Web Server
├── company.js  # Question 4 – Company Information Web Server
├── technology.js  # Question 5 – Technology Information Web Server
```

---

## 🚀 How to Run
```bash
cd Assignment_03_Basic_Web_Server
node <filename>.js
```
Example:
```bash
node college.js
```

---

## 📝 Questions & API Specifications

### 🔹 Question 1 – College Information Web Server (`college.js`)
| Method | Endpoint | Expected Response | Browser URL |
|---|---|---|---|
| `GET` | `/` | `Welcome to College` | `http://localhost:3000/` |
| `GET` | `/about` | `About College` | `http://localhost:3000/about` |
| `GET` | `/courses` | `Available Courses` | `http://localhost:3000/courses` |
| `GET` | `/contact` | `Contact Information` | `http://localhost:3000/contact` |

**Terminal Message:** `Server running on port 3000`

---

### 🔹 Question 2 – Student Information Web Server (`student.js`)
| Method | Endpoint | Expected Response | Browser URL |
|---|---|---|---|
| `GET` | `/` | `Welcome to Student Portal` | `http://localhost:3000/` |
| `GET` | `/students` | `Student Information` | `http://localhost:3000/students` |
| `GET` | `/faculty` | `Faculty Information` | `http://localhost:3000/faculty` |
| `GET` | `/department` | `Department Information` | `http://localhost:3000/department` |

**Terminal Message:** `Server running on port 3000`

---

### 🔹 Question 3 – Shopping Information Web Server (`shopping.js`)
| Method | Endpoint | Expected Response | Browser URL |
|---|---|---|---|
| `GET` | `/` | `Welcome to Shopping` | `http://localhost:3000/` |
| `GET` | `/electronics` | `Electronics Products` | `http://localhost:3000/electronics` |
| `GET` | `/clothing` | `Clothing Products` | `http://localhost:3000/clothing` |
| `GET` | `/books` | `Available Books` | `http://localhost:3000/books` |

**Terminal Message:** `Server running on port 3000`

---

### 🔹 Question 4 – Company Information Web Server (`company.js`)
| Method | Endpoint | Expected Response | Browser URL |
|---|---|---|---|
| `GET` | `/` | `Welcome to Company` | `http://localhost:3000/` |
| `GET` | `/services` | `Company Services` | `http://localhost:3000/services` |
| `GET` | `/team` | `Team Information` | `http://localhost:3000/team` |
| `GET` | `/contact` | `Contact Details` | `http://localhost:3000/contact` |

**Terminal Message:** `Server running on port 3000`

---

### 🔹 Question 5 – Technology Information Web Server (`technology.js`)
| Method | Endpoint | Expected Response | Browser URL |
|---|---|---|---|
| `GET` | `/` | `Hello World` | `http://localhost:3000/` |
| `GET` | `/node` | `Welcome to Node.js` | `http://localhost:3000/node` |
| `GET` | `/express` | `Welcome to Express.js` | `http://localhost:3000/express` |
| `GET` | `/mongodb` | `Welcome to MongoDB` | `http://localhost:3000/mongodb` |

**Terminal Message:** `Server running on port 3000`

---

## 🎯 Exam & Viva Quick Tips
1. **Status Code 200**: Standard response for successful HTTP requests.
2. **Status Code 201**: Request succeeded and led to the creation of a new resource.
3. **Status Code 400**: Client error due to malformed request syntax or validation error.
4. **Status Code 404**: The requested resource was not found on the server.
5. **Middleware**: Function with signature `(req, res, next)` or `(err, req, res, next)` for error handling.