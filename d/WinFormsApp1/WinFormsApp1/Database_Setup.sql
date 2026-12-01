-- ============================================================================
-- SQL Server Complete Database, Tables & Procedures Setup Script
-- With IDENTITY (Auto-Increment) on Primary Keys
-- Covers all 21 ADO.NET Practical Questions
-- ============================================================================

IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'StudentDB')
BEGIN
    CREATE DATABASE StudentDB;
    PRINT 'Database StudentDB created successfully.';
END
GO

USE StudentDB;
GO

-- 1. Department Table (Master table for DataRelation)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Department' AND xtype = 'U')
BEGIN
    CREATE TABLE Department (
        DeptId INT PRIMARY KEY,
        DeptName NVARCHAR(50) NOT NULL
    );

    INSERT INTO Department (DeptId, DeptName) VALUES
    (1, 'Computer Science'),
    (2, 'Computer Applications'),
    (3, 'Information Technology');
    
    PRINT 'Department table created with sample records.';
END
GO

-- 2. Student Table (WITH IDENTITY(1,1) AUTO-INCREMENT ON RollNo)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Student' AND xtype = 'U')
BEGIN
    CREATE TABLE Student (
        RollNo INT IDENTITY(1,1) PRIMARY KEY,
        Name NVARCHAR(50) NOT NULL,
        Class NVARCHAR(50) NOT NULL,
        Marks FLOAT NOT NULL,
        DeptId INT DEFAULT 1
    );

    -- Insert Initial Seed Records using IDENTITY_INSERT
    SET IDENTITY_INSERT Student ON;
    INSERT INTO Student (RollNo, Name, Class, Marks, DeptId) VALUES
    (101, 'Prathamesh Bhosale', 'TYBCS', 88.5, 1),
    (102, 'Rahul Sharma',       'TYBCA', 76.0, 2),
    (103, 'Priya Patil',        'SYBCS', 91.2, 1),
    (104, 'Sneha Deshmukh',     'TYBCA', 82.0, 2),
    (105, 'Amit Kulkarni',      'FYBCS', 69.5, 1),
    (106, 'Pooja Jadhav',       'TYBCA', 95.0, 2),
    (107, 'Vikas Shinde',       'SYBCS', 58.5, 1);
    SET IDENTITY_INSERT Student OFF;

    PRINT 'Student table created with IDENTITY(1,1) auto-increment!';
END
GO

-- 3. Users Table (For Login Authentication)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Users' AND xtype = 'U')
BEGIN
    CREATE TABLE Users (
        Username NVARCHAR(50) PRIMARY KEY,
        Password NVARCHAR(50) NOT NULL,
        Role NVARCHAR(50) NOT NULL
    );

    INSERT INTO Users (Username, Password, Role) VALUES
    ('admin', 'admin123', 'Administrator'),
    ('student1', 'pass123', 'Student'),
    ('teacher', 'teacher123', 'Staff');

    PRINT 'Users table created with sample accounts.';
END
GO

-- 4. Stored Procedure for Insert (Supports both Auto-Increment and Explicit Roll No)
IF EXISTS (SELECT * FROM sys.objects WHERE type = 'P' AND name = 'sp_InsertStudent')
    DROP PROCEDURE sp_InsertStudent;
GO
CREATE PROCEDURE sp_InsertStudent
    @Name NVARCHAR(50),
    @Class NVARCHAR(50),
    @Marks FLOAT,
    @RollNo INT = NULL,
    @DeptId INT = 1
AS
BEGIN
    IF @RollNo IS NOT NULL AND @RollNo > 0
    BEGIN
        SET IDENTITY_INSERT Student ON;
        INSERT INTO Student (RollNo, Name, Class, Marks, DeptId)
        VALUES (@RollNo, @Name, @Class, @Marks, @DeptId);
        SET IDENTITY_INSERT Student OFF;
    END
    ELSE
    BEGIN
        INSERT INTO Student (Name, Class, Marks, DeptId)
        VALUES (@Name, @Class, @Marks, @DeptId);
    END
END
GO
PRINT 'Stored procedure sp_InsertStudent created.';
GO

-- 5. Stored Procedure with OUTPUT parameter
IF EXISTS (SELECT * FROM sys.objects WHERE type = 'P' AND name = 'sp_GetStudentCountByClass')
    DROP PROCEDURE sp_GetStudentCountByClass;
GO
CREATE PROCEDURE sp_GetStudentCountByClass
    @Class NVARCHAR(50),
    @TotalCount INT OUTPUT
AS
BEGIN
    SELECT @TotalCount = COUNT(*) FROM Student WHERE Class = @Class;
END
GO
PRINT 'Stored procedure sp_GetStudentCountByClass created.';
GO

-- 6. Employee Table (For Employee Management)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Employee' AND xtype = 'U')
BEGIN
    CREATE TABLE Employee (
        EmpId INT IDENTITY(1,1) PRIMARY KEY,
        EmpName NVARCHAR(100) NOT NULL,
        Address NVARCHAR(200) NOT NULL,
        DOB DATE NOT NULL,
        Gender NVARCHAR(20) NOT NULL,
        DeptId INT DEFAULT 1
    );

    INSERT INTO Employee (EmpName, Address, DOB, Gender, DeptId) VALUES
    ('Sagar Patil', 'Pune', '1998-05-14', 'Male', 1),
    ('Snehal Joshi', 'Mumbai', '1999-08-22', 'Female', 2),
    ('Rohan Kulkarni', 'Nashik', '1997-11-10', 'Male', 3);

    PRINT 'Employee table created with sample records.';
END
GO

-- 7. Category & Product Tables (For Product Management)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Category' AND xtype = 'U')
BEGIN
    CREATE TABLE Category (
        CategoryId INT PRIMARY KEY,
        CategoryName NVARCHAR(50) NOT NULL
    );

    INSERT INTO Category (CategoryId, CategoryName) VALUES
    (1, 'Electronics'),
    (2, 'Stationery'),
    (3, 'Accessories');

    PRINT 'Category table created with sample records.';
END
GO

IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'Product' AND xtype = 'U')
BEGIN
    CREATE TABLE Product (
        ProductId INT IDENTITY(1,1) PRIMARY KEY,
        ProductName NVARCHAR(100) NOT NULL,
        CategoryId INT DEFAULT 1,
        Price DECIMAL(10,2) NOT NULL,
        StockQty INT NOT NULL
    );

    INSERT INTO Product (ProductName, CategoryId, Price, StockQty) VALUES
    ('Wireless Mouse', 1, 550.00, 40),
    ('USB Keyboard', 1, 850.00, 25),
    ('A4 Notebook', 2, 60.00, 120),
    ('Laptop Bag', 3, 1200.00, 15);

    PRINT 'Product table created with sample records.';
END
GO

PRINT '============================================================================';
PRINT 'DATABASE & ALL OBJECTS CREATED SUCCESSFULLY WITH AUTO-INCREMENT (IDENTITY)!';
PRINT '============================================================================';
