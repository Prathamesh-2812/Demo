-- ======================================================================
-- ASP.NET Practical Exam: SQL Server Database & Table Creation Script
-- Features: Database creation, Auto-Increment (IDENTITY) Primary Keys
-- ======================================================================

-- 1. CREATE DATABASE
CREATE DATABASE CollegeDB;
GO

USE CollegeDB;
GO

-- 2. CREATE TABLE: Students (With Auto-Increment IDENTITY Primary Key)
-- Used for: Student Registration, Student Details & GridView Paging/Search
CREATE TABLE Students
(
    StudentID INT IDENTITY(1,1) PRIMARY KEY, -- Auto-incremented ID (1, 2, 3...)
    RollNo INT NOT NULL,
    StudentName VARCHAR(100) NOT NULL,
    Gender VARCHAR(10),
    Course VARCHAR(50),
    Email VARCHAR(100),
    Mobile VARCHAR(15),
    Age INT,
    Marks DECIMAL(5,2),
    Grade VARCHAR(5),
    Address VARCHAR(255),
    RegistrationDate DATETIME DEFAULT GETDATE()
);
GO

-- 3. CREATE TABLE: Employees (With Auto-Increment IDENTITY Primary Key)
-- Used for: ADO.NET Record Entry & Database Operations
CREATE TABLE Employees
(
    EmpID INT IDENTITY(1,1) PRIMARY KEY,    -- Auto-incremented ID (1, 2, 3...)
    EmpCode VARCHAR(50) NOT NULL,
    EmpName VARCHAR(100) NOT NULL,
    Department VARCHAR(50),
    Salary DECIMAL(10,2),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 4. INSERT SAMPLE DATA INTO Students (Notice: StudentID is omitted because it is AUTO-INCREMENT)
INSERT INTO Students (RollNo, StudentName, Gender, Course, Email, Mobile, Age, Marks, Grade, Address)
VALUES 
(101, 'Sachin Tendulkar', 'Male', 'Computer Engineering', 'sachin@college.edu', '9876543210', 20, 92.50, 'A+', 'Mumbai, Maharashtra'),
(102, 'Rohit Sharma', 'Male', 'Information Technology', 'rohit@college.edu', '9876543211', 21, 85.00, 'A', 'Nagpur, Maharashtra'),
(103, 'Pooja Patil', 'Female', 'Computer Engineering', 'pooja@college.edu', '9876543212', 20, 88.00, 'A', 'Pune, Maharashtra'),
(104, 'MS Dhoni', 'Male', 'Mechanical Engineering', 'dhoni@college.edu', '9876543213', 22, 95.00, 'O', 'Ranchi, Jharkhand');
GO

-- 5. INSERT SAMPLE DATA INTO Employees (EmpID is omitted because it is AUTO-INCREMENT)
INSERT INTO Employees (EmpCode, EmpName, Department, Salary)
VALUES 
('EMP-101', 'Anand Kulkarni', 'Information Technology', 75000.00),
('EMP-102', 'Sneha Deshmukh', 'Human Resources', 58000.00),
('EMP-103', 'Rohan Shinde', 'Finance & Accounts', 62000.00);
GO

-- 6. VERIFY DATA
SELECT * FROM Students;
SELECT * FROM Employees;
GO
