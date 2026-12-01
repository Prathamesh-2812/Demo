-- ======================================================================
-- ASP.NET Practical Exam: Complete SQL Server Database & Tables Script
-- Features: Single-click setup for ALL 17 Questions with Auto-Increment (IDENTITY)
-- ======================================================================

IF DB_ID('CollegeDB') IS NULL
BEGIN
    CREATE DATABASE CollegeDB;
END
GO

USE CollegeDB;
GO

-- 1. Q1: StudentDetails.aspx
IF OBJECT_ID('StudentDetailsTbl', 'U') IS NULL
CREATE TABLE StudentDetailsTbl
(
    ID INT IDENTITY(1,1) PRIMARY KEY,
    RollNo VARCHAR(50),
    StudentName VARCHAR(100),
    Gender VARCHAR(20),
    Course VARCHAR(100),
    Hobbies VARCHAR(200),
    Skills VARCHAR(200),
    Address VARCHAR(255),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 2. Q2: StudentRegistration.aspx
IF OBJECT_ID('StudentRegistrationTbl', 'U') IS NULL
CREATE TABLE StudentRegistrationTbl
(
    RegID INT IDENTITY(1,1) PRIMARY KEY,
    StudentName VARCHAR(100),
    RollNo INT,
    Age INT,
    Email VARCHAR(100),
    Mobile VARCHAR(20),
    Status VARCHAR(50),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 3. Q3: ContentPage1.aspx / ContentPage2.aspx
IF OBJECT_ID('MasterPageLogsTbl', 'U') IS NULL
CREATE TABLE MasterPageLogsTbl
(
    LogID INT IDENTITY(1,1) PRIMARY KEY,
    PageName VARCHAR(100),
    BannerText VARCHAR(255),
    UpdatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 4. Q4: DateDifference.aspx
IF OBJECT_ID('DateCalculationsTbl', 'U') IS NULL
CREATE TABLE DateCalculationsTbl
(
    CalcID INT IDENTITY(1,1) PRIMARY KEY,
    FromDate VARCHAR(50),
    ToDate VARCHAR(50),
    TotalDays INT,
    CalculatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 5. Q5: AdRotatorDemo.aspx
IF OBJECT_ID('AdImpressionsTbl', 'U') IS NULL
CREATE TABLE AdImpressionsTbl
(
    AdID INT IDENTITY(1,1) PRIMARY KEY,
    AlternateText VARCHAR(200),
    NavigateUrl VARCHAR(255),
    KeywordFilter VARCHAR(50),
    ViewedAt DATETIME DEFAULT GETDATE()
);
GO

-- 6. Q6: FileUploadDemo.aspx
IF OBJECT_ID('UploadedFilesTbl', 'U') IS NULL
CREATE TABLE UploadedFilesTbl
(
    FileID INT IDENTITY(1,1) PRIMARY KEY,
    Title VARCHAR(150),
    FileName VARCHAR(200),
    FileSizeKB DECIMAL(10,2),
    ContentType VARCHAR(100),
    UploadedAt DATETIME DEFAULT GETDATE()
);
GO

-- 7. Q7: MultiViewWizard.aspx
IF OBJECT_ID('MultiViewRegistrationsTbl', 'U') IS NULL
CREATE TABLE MultiViewRegistrationsTbl
(
    WizID INT IDENTITY(1,1) PRIMARY KEY,
    CandidateName VARCHAR(100),
    Gender VARCHAR(20),
    Email VARCHAR(100),
    College VARCHAR(150),
    Degree VARCHAR(100),
    Percentage VARCHAR(20),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 8. Q8: ValidationCompareCustom.aspx
IF OBJECT_ID('ValidatedUsersTbl', 'U') IS NULL
CREATE TABLE ValidatedUsersTbl
(
    UserID INT IDENTITY(1,1) PRIMARY KEY,
    Username VARCHAR(100),
    SecurityPin INT,
    Status VARCHAR(100),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 9. Q9: LoginSession.aspx
IF OBJECT_ID('UserSessionsTbl', 'U') IS NULL
CREATE TABLE UserSessionsTbl
(
    ID INT IDENTITY(1,1) PRIMARY KEY,
    Username VARCHAR(100),
    UserRole VARCHAR(50),
    SessionID VARCHAR(100),
    LoginTime VARCHAR(50)
);
GO

-- 10. Q10: CookiePreferences.aspx
IF OBJECT_ID('CookiePreferencesTbl', 'U') IS NULL
CREATE TABLE CookiePreferencesTbl
(
    PrefID INT IDENTITY(1,1) PRIMARY KEY,
    UserName VARCHAR(100),
    ThemeColor VARCHAR(30),
    ExpiryDays INT,
    SavedAt DATETIME DEFAULT GETDATE()
);
GO

-- 11. Q11: StateQueryView.aspx
IF OBJECT_ID('QueryStateLogsTbl', 'U') IS NULL
CREATE TABLE QueryStateLogsTbl
(
    LogID INT IDENTITY(1,1) PRIMARY KEY,
    ItemID VARCHAR(50),
    ItemName VARCHAR(100),
    ViewStateCount INT,
    LoggedAt DATETIME DEFAULT GETDATE()
);
GO

-- 12. Q12: EmployeeDatabase.aspx
IF OBJECT_ID('Employees', 'U') IS NULL
BEGIN
    CREATE TABLE Employees
    (
        EmpID INT IDENTITY(1,1) PRIMARY KEY,
        EmpCode VARCHAR(50) NOT NULL,
        EmpName VARCHAR(100) NOT NULL,
        Department VARCHAR(50),
        Salary DECIMAL(10,2),
        CreatedAt DATETIME DEFAULT GETDATE()
    );

    INSERT INTO Employees (EmpCode, EmpName, Department, Salary)
    VALUES 
    ('EMP-101', 'Anand Kulkarni', 'Information Technology', 75000.00),
    ('EMP-102', 'Sneha Deshmukh', 'Human Resources', 58000.00),
    ('EMP-103', 'Rohan Shinde', 'Finance & Accounts', 62000.00);
END
GO

-- 13. Q13: GridViewPagingSearch.aspx
IF OBJECT_ID('Students', 'U') IS NULL
BEGIN
    CREATE TABLE Students
    (
        StudentID INT IDENTITY(1,1) PRIMARY KEY,
        RollNo INT NOT NULL,
        StudentName VARCHAR(100) NOT NULL,
        Course VARCHAR(100),
        Marks DECIMAL(5,2),
        Grade VARCHAR(5)
    );

    INSERT INTO Students (RollNo, StudentName, Course, Marks, Grade)
    VALUES 
    (101, 'Sachin Tendulkar', 'Computer Engineering', 92.50, 'A+'),
    (102, 'Rohit Sharma', 'Information Technology', 85.00, 'A'),
    (103, 'Virat Kohli', 'Computer Engineering', 88.00, 'A'),
    (104, 'MS Dhoni', 'Mechanical Engineering', 95.00, 'O'),
    (105, 'Hardik Pandya', 'Electronics', 76.50, 'B+'),
    (106, 'Jasprit Bumrah', 'Information Technology', 89.00, 'A'),
    (107, 'Ravindra Jadeja', 'Civil Engineering', 81.00, 'A'),
    (108, 'Shubman Gill', 'Computer Engineering', 87.50, 'A');
END
GO

-- 14. Q14: UserControlDemo.aspx
IF OBJECT_ID('UserControlLoginsTbl', 'U') IS NULL
CREATE TABLE UserControlLoginsTbl
(
    LoginID INT IDENTITY(1,1) PRIMARY KEY,
    Username VARCHAR(100),
    PasswordLength INT,
    SubmittedAt DATETIME DEFAULT GETDATE()
);
GO

-- 15. Q15: AjaxDigitalClock.aspx
IF OBJECT_ID('AjaxClockLogsTbl', 'U') IS NULL
CREATE TABLE AjaxClockLogsTbl
(
    LogID INT IDENTITY(1,1) PRIMARY KEY,
    Note VARCHAR(200),
    Timezone VARCHAR(100),
    LoggedTime DATETIME DEFAULT GETDATE()
);
GO

-- 16. Q16: StudentAdmission.aspx
IF OBJECT_ID('StudentAdmissionsTbl', 'U') IS NULL
CREATE TABLE StudentAdmissionsTbl
(
    AdmissionID INT IDENTITY(1,1) PRIMARY KEY,
    StudentName VARCHAR(100),
    Age INT,
    Email VARCHAR(100),
    Course VARCHAR(100),
    Marks VARCHAR(20),
    Status VARCHAR(50),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

-- 17. Q17: College Portal (StudentProfile, Courses, Results, Contact)
IF OBJECT_ID('PortalProfilesTbl', 'U') IS NULL
CREATE TABLE PortalProfilesTbl
(
    ProfileID INT IDENTITY(1,1) PRIMARY KEY,
    RollNo VARCHAR(50),
    StudentName VARCHAR(100),
    Department VARCHAR(100),
    AcademicYear VARCHAR(20),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO

IF OBJECT_ID('PortalCoursesTbl', 'U') IS NULL
CREATE TABLE PortalCoursesTbl
(
    EnrollID INT IDENTITY(1,1) PRIMARY KEY,
    StudentName VARCHAR(100),
    CourseCode VARCHAR(30),
    CourseTitle VARCHAR(150),
    Credits VARCHAR(30),
    EnrolledAt DATETIME DEFAULT GETDATE()
);
GO

IF OBJECT_ID('PortalResultsTbl', 'U') IS NULL
BEGIN
    CREATE TABLE PortalResultsTbl
    (
        ResultID INT IDENTITY(1,1) PRIMARY KEY,
        RollNo VARCHAR(20),
        StudentName VARCHAR(100),
        Subject VARCHAR(100),
        Marks INT,
        Grade VARCHAR(5)
    );

    INSERT INTO PortalResultsTbl (RollNo, StudentName, Subject, Marks, Grade)
    VALUES
    ('101', 'Sachin Tendulkar', 'ASP.NET Web Forms', 92, 'A+'),
    ('102', 'Rohit Sharma', 'ASP.NET Web Forms', 85, 'A'),
    ('103', 'Pooja Patil', 'ASP.NET Web Forms', 88, 'A');
END
GO

IF OBJECT_ID('PortalContactsTbl', 'U') IS NULL
CREATE TABLE PortalContactsTbl
(
    InquiryID INT IDENTITY(1,1) PRIMARY KEY,
    SenderName VARCHAR(100),
    Email VARCHAR(100),
    Message VARCHAR(500),
    SentAt DATETIME DEFAULT GETDATE()
);
GO
