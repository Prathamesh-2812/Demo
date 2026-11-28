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
        DeptId INT DEFAULT 1 FOREIGN KEY REFERENCES Department(DeptId)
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

PRINT '============================================================================';
PRINT 'DATABASE & ALL OBJECTS CREATED SUCCESSFULLY WITH AUTO-INCREMENT (IDENTITY)!';
PRINT '============================================================================';
