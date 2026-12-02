# Assignment 19 – File Upload API Using Multer

**Concepts:** Node.js, Express.js, Multer, HTTP POST, PDF, JPG, PNG, DOCX, File Validation, Uploads Folder  
**Default Port:** 3000  

---

## 📌 Project Overview
This project implements **secure file uploading using Multer middleware**.
Features:
- Validates file extensions (`.pdf`, `.jpg`, `.png`, `.docx`).
- Enforces a 5MB maximum file size limit.
- Automatically creates storage folders (`studentUploads/`, `profileUploads/`, `resumes/`, `assignments/`, `uploads/`).
- Standardized error handling for invalid or oversized files.

---

## 📂 Project Structure
```text
Assignment_19_File_Upload_Multer/
├── node_modules/
├── package.json
├── README.md
├── studentUpload.js     # Q1: Student Document Upload -> studentUploads/ (PDF, JPG, PNG, DOCX)
├── profileUpload.js     # Q2: Profile Picture Upload -> profileUploads/ (JPG, PNG)
├── resumeUpload.js      # Q3: Resume Upload -> resumes/ (PDF, DOCX)
├── assignmentUpload.js  # Q4: College Assignment Upload -> assignments/ (PDF, DOCX, JPG)
└── multipleUpload.js    # Q5: Multiple Image Upload -> uploads/ (JPG, PNG)
```

---

## 📮 How to Test in Postman (Important for Exams)

### 1. Testing Single File Upload (e.g. `studentUpload.js`):
1. Start server: `node studentUpload.js`
2. Open Postman:
   - Method: **`POST`**
   - URL: `http://localhost:3000/api/upload/student-document`
   - Go to **Body** tab $\rightarrow$ select **form-data**
   - Under **Key**, enter: `file`
   - Change the Key dropdown from *Text* to **File**
   - Under **Value**, click *Select Files* and pick any PDF, JPG, or PNG file.
   - Click **Send**.
3. **Expected Status:** `200 OK`
```json
{
  "success": true,
  "message": "File uploaded successfully to studentUploads/",
  "file": {
    "originalName": "notes.pdf",
    "filename": "file-17111223344.pdf",
    "size": "45210 bytes"
  }
}
```

### 2. Testing Multiple File Upload (`multipleUpload.js`):
1. Start server: `node multipleUpload.js`
2. Postman:
   - Method: `POST`
   - URL: `http://localhost:3000/api/upload/multiple-images`
   - Body $\rightarrow$ **form-data**
   - Key: `images` (Set type to **File**)
   - Select multiple images.
   - Status: `200 OK`

## 🆕 Additional Exam Practice Questions (Q6 – Q8)

### 🔹 Question 6 – Student/Employee ID Card Upload API (`idCardUpload.js`)
* **Method:** `POST` | **URL:** `http://localhost:3000/api/upload/id-card`
* **Upload Folder:** `idCardUploads/` | **Allowed:** `pdf, jpg, jpeg, png`
* **Postman:** Body $\rightarrow$ `form-data` $\rightarrow$ Key: `file` (Type: **File**) $\rightarrow$ Send $\rightarrow$ `200 OK`.

---
### 🔹 Question 7 – Marksheet / Certificate Upload API (`certificateUpload.js`)
* **Method:** `POST` | **URL:** `http://localhost:3000/api/upload/certificate`
* **Upload Folder:** `certificateUploads/` | **Allowed:** `pdf, jpg, jpeg, png`
* **Postman:** Body $\rightarrow$ `form-data` $\rightarrow$ Key: `file` (Type: **File**) $\rightarrow$ Send $\rightarrow$ `200 OK`.

---
### 🔹 Question 8 – Product Gallery Multiple Image Upload API (`productImageUpload.js`)
* **Method:** `POST` | **URL:** `http://localhost:3000/api/upload/product-images`
* **Upload Folder:** `productImages/` | **Allowed:** `jpg, jpeg, png`
* **Postman:** Body $\rightarrow$ `form-data` $\rightarrow$ Key: `images` (Type: **File**) $\rightarrow$ Send $\rightarrow$ `200 OK`.

---
