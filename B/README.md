# 📚 Node.js, Express.js & MongoDB Lab Assignments Repository

This workspace contains **17 distinct project folders** covering Assignments 3 through 10 and 12 through 20. Each project is **100% standalone and self-contained** with its own dedicated `node_modules`, `package.json`, `package-lock.json`, and comprehensive `README.md` guide with full Postman testing steps.

---

## 📁 Complete Projects Index

| No. | Project Folder | Topic / Original Concepts | Key Implementations |
|:---:|:---|:---|:---|
| **3** | [**Assignment_03_Basic_Web_Server**](./Assignment_03_Basic_Web_Server/) | Express Server, GET Routes, Port 3000 | 5 Servers (`college.js`, `student.js`, etc.) |
| **4** | [**Assignment_04_Products_Management_REST_API**](./Assignment_04_Products_Management_REST_API/) | REST API, GET, POST, PUT, PATCH, DELETE | Mobile, Book, Laptop, Grocery, Sports API |
| **5** | [**Assignment_05_Employee_Management_REST_API**](./Assignment_05_Employee_Management_REST_API/) | Min 5 Array Records, Express CRUD API | Faculty, Customer, Department, Staff API |
| **6** | [**Assignment_06_Student_Management_System_HTML**](./Assignment_06_Student_Management_System_HTML/) | Node.js, Express.js, HTML, CRUD, Status Codes | Interactive Web UI Dashboard + REST API |
| **7** | [**Assignment_07_Book_Management_System_HTML**](./Assignment_07_Book_Management_System_HTML/) | Node.js, Express.js, HTML, CRUD, Status Codes | Library, Product, Magazine, Materials UI |
| **8** | [**Assignment_08_Product_Management_Validation_Middleware**](./Assignment_08_Product_Management_Validation_Middleware/) | HTML, Express, Validation & Error Middleware | Centralized `(err, req, res, next)` Handler |
| **9** | [**Assignment_09_Employee_Management_Validation_Middleware**](./Assignment_09_Employee_Management_Validation_Middleware/) | HTML, Express, Validation & Error Middleware | Input validation, 400 Bad Request handling |
| **10** | [**Assignment_10_Course_Management_REST_API**](./Assignment_10_Course_Management_REST_API/) | Express, Postman CRUD, 404/400 Handling | Status codes (200, 201, 400, 404) |
| **12** | [**Assignment_12_CRUD_Operations_MongoDB_Mongoose**](./Assignment_12_CRUD_Operations_MongoDB_Mongoose/) | MongoDB, Mongoose, Schema, Model, CRUD | `collegeDB`, `libraryDB`, MongoDB Compass |
| **13** | [**Assignment_13_Student_Database_Schema_Mongoose**](./Assignment_13_Student_Database_Schema_Mongoose/) | Mongoose Schema, Required & Unique Validation | Unique email / code, Mongoose Validation Errors |
| **14** | [**Assignment_14_User_Registration_Login_System**](./Assignment_14_User_Registration_Login_System/) | User Schema, Registration, Login, Email Validation | `/api/register`, `/api/login`, duplicate checks |
| **15** | [**Assignment_15_JWT_Authentication_Token_Validation**](./Assignment_15_JWT_Authentication_Token_Validation/) | JWT Auth, 1-hour Expiry, Bearer Token | Auth middleware, protected profile routes |
| **16** | [**Assignment_16_Password_Encryption_Bcrypt**](./Assignment_16_Password_Encryption_Bcrypt/) | Password Hashing, `bcrypt`, Login Comparison | `bcrypt.hash()`, `bcrypt.compare()` |
| **17** | [**Assignment_17_Role_Based_Access_Control**](./Assignment_17_Role_Based_Access_Control/) | RBAC, Roles (Admin, Faculty, Student), 403 Forbidden | Role-checking middleware, 403 Forbidden handling |
| **18** | [**Assignment_18_MVC_Architecture_Node_Express_MongoDB**](./Assignment_18_MVC_Architecture_Node_Express_MongoDB/) | MVC Architecture (Models, Views, Controllers, Routes) | Modular `/models`, `/controllers`, `/routes`, `/views` |
| **19** | [**Assignment_19_File_Upload_Multer**](./Assignment_19_File_Upload_Multer/) | File Upload, Multer, PDF, JPG, PNG, DOCX, 5MB Limit | `multer.diskStorage()`, single/multiple uploads |
| **20** | [**Assignment_20_Secure_Backend_JWT_CORS_RateLimit**](./Assignment_20_Secure_Backend_JWT_CORS_RateLimit/) | Backend Security: CORS, Rate Limiting, JWT | `cors()`, `express-rate-limit` (HTTP 429) |

---

## 🚀 How to Run Any Assignment
1. Open terminal and navigate into the desired project folder:
   ```bash
   cd Assignment_12_CRUD_Operations_MongoDB_Mongoose
   ```
2. Run any question script:
   ```bash
   node employee.js
   ```
3. Open **Postman** or Web Browser and follow the step-by-step instructions in that project's **`README.md`**!
