# Complete ADO.NET Practical Examination Solutions (All 21 Questions)

This repository contains **21 standalone, fully functional C# Windows Forms applications** tailored for university ADO.NET practical examinations. Each question has its own dedicated Form and **displays live database records immediately below the form** in a `DataGridView` (so Insert, Update, and Delete reflect instantly).

---

## 🗄️ Database Creation & Separate Table Creation SQL Commands (Lab Guide)

तुम्ही Lab मध्ये गेल्यावर **SSMS (SQL Server Management Studio)** मध्ये खालीलपैकी तुम्हाला ज्या प्रश्नासाठी जे Table लागते ते **वेगवेगळे (Separate)** तयार करू शकता.
*(सर्व scripts Database_Setup.sql मध्येही एकत्र दिलेले आहेत.)*

### 1. Database Creation Command (सर्व प्रश्नांसाठी एकदाच Run करा)
```sql
CREATE DATABASE StudentDB;
GO

USE StudentDB;
GO
```

---

### 2. Separate Table: `Student` (Q1–Q15, Q17, Q20, Q21 साठी)
हे Table पूर्णपणे स्वतंत्र आहे (कोणतीही Foreign Key dependency नाही, त्यामुळे एकटे Create केले तरी कोणतीही Error येत नाही).
`RollNo` ला `IDENTITY(1,1)` लावलेले आहे म्हणजे **Auto-Increment** आहे.

```sql
CREATE TABLE Student
(
    RollNo INT IDENTITY(1,1) PRIMARY KEY,
    Name NVARCHAR(50) NOT NULL,
    Class NVARCHAR(50) NOT NULL,
    Marks FLOAT NOT NULL,
    DeptId INT DEFAULT 1
);
GO

-- Sample Data Insert (Auto-Increment ने RollNo 1, 2, 3, 4, 5 आपोआप मिळतील)
INSERT INTO Student (Name, Class, Marks, DeptId)
VALUES 
('Prathamesh Bhosale', 'TYBCS', 88.5, 1),
('Rahul Sharma',       'TYBCA', 76.0, 2),
('Priya Patil',        'SYBCS', 91.2, 1),
('Sneha Deshmukh',     'TYBCA', 82.0, 2),
('Amit Kulkarni',      'FYBCS', 69.5, 1);
GO

SELECT * FROM Student;
```

---

### 3. Separate Table: `Users` (फक्त Q16 - Login Authentication साठी)
```sql
CREATE TABLE Users
(
    Username NVARCHAR(50) PRIMARY KEY,
    Password NVARCHAR(50) NOT NULL,
    Role NVARCHAR(50) NOT NULL
);
GO

INSERT INTO Users (Username, Password, Role)
VALUES 
('admin',    'admin123',   'Administrator'),
('student1', 'pass123',    'Student'),
('teacher',  'teacher123', 'Staff');
GO

SELECT * FROM Users;
```

---

### 4. Separate Table: `Department` (फक्त Q18 Master-Detail & Q19 Multiple Result Sets साठी)
```sql
CREATE TABLE Department
(
    DeptId INT PRIMARY KEY,
    DeptName NVARCHAR(50) NOT NULL
);
GO

INSERT INTO Department (DeptId, DeptName)
VALUES 
(1, 'Computer Science'),
(2, 'Computer Applications'),
(3, 'Information Technology');
GO

SELECT * FROM Department;
```

---

### 5. Separate Stored Procedures (फक्त Q14 & Q15 साठी)
```sql
-- Q14: Insert via Stored Procedure (Auto-Increment किंवा Custom RollNo दोन्ही सपोर्ट करतो)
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

-- Q15: Stored Procedure with OUTPUT Parameter
CREATE PROCEDURE sp_GetStudentCountByClass
    @Class NVARCHAR(50),
    @TotalCount INT OUTPUT
AS
BEGIN
    SELECT @TotalCount = COUNT(*) FROM Student WHERE Class = @Class;
END
GO
```

---

### 6. Separate Table: `Employee` (फक्त Employee Management साठी — `Department` सोबत)
```sql
CREATE TABLE Employee
(
    EmpId INT IDENTITY(1,1) PRIMARY KEY,
    EmpName NVARCHAR(100) NOT NULL,
    Address NVARCHAR(200) NOT NULL,
    DOB DATE NOT NULL,
    Gender NVARCHAR(20) NOT NULL,
    DeptId INT DEFAULT 1
);
GO

INSERT INTO Employee (EmpName, Address, DOB, Gender, DeptId)
VALUES 
('Sagar Patil',    'Pune',   '1998-05-14', 'Male',   1),
('Snehal Joshi',   'Mumbai', '1999-08-22', 'Female', 2),
('Rohan Kulkarni', 'Nashik', '1997-11-10', 'Male',   3);
GO

SELECT * FROM Employee;
```

---

### 7. Separate Tables: `Category` & `Product` (फक्त Product Management साठी)
```sql
CREATE TABLE Category
(
    CategoryId INT PRIMARY KEY,
    CategoryName NVARCHAR(50) NOT NULL
);
GO

INSERT INTO Category (CategoryId, CategoryName)
VALUES 
(1, 'Electronics'),
(2, 'Stationery'),
(3, 'Accessories');
GO

CREATE TABLE Product
(
    ProductId INT IDENTITY(1,1) PRIMARY KEY,
    ProductName NVARCHAR(100) NOT NULL,
    CategoryId INT DEFAULT 1,
    Price DECIMAL(10,2) NOT NULL,
    StockQty INT NOT NULL
);
GO

INSERT INTO Product (ProductName, CategoryId, Price, StockQty)
VALUES 
('Wireless Mouse', 1, 550.00,  40),
('USB Keyboard',   1, 850.00,  25),
('A4 Notebook',    2, 60.00,   120),
('Laptop Bag',     3, 1200.00, 15);
GO

SELECT * FROM Category;
SELECT * FROM Product;
```

---

### 6. Connection String (Lab मधल्या `.\SQLEXPRESS` आणि कोणत्याही PC वर चालण्यासाठी)
**DbConfig.cs** मध्ये Default Connection String ही **`.\SQLEXPRESS`** ठेवलेली आहे:
```csharp
public static string ConnectionString = @"Data Source=.\SQLEXPRESS;Initial Catalog=StudentDB;Integrated Security=True;TrustServerCertificate=True;";
```
- तसेच `Program.cs` मध्ये `DbConfig.ResolveActiveServer()` असल्यामुळे जर तुम्ही हा प्रोजेक्ट दुसऱ्या PC वर नेला जिथे `.` किंवा `(localdb)\MSSQLLocalDB` किंवा `localhost\SQLEXPRESS` असेल, तरी तो **आपोआप त्या PC चा SQL Server शोधून कनेक्ट होईल!**

---

### 📌 How to Run SQL Commands in the Exam Lab
1. **Using SQL Server Management Studio (SSMS):**
   - Open SSMS &rarr; Server Name: `.\SQLEXPRESS` (किंवा `.`).
   - Click **New Query** (`Ctrl + N`) &rarr; वरील हव्या त्या Table ची Query Paste करून **Execute (`F5`)** करा.
2. **Using Visual Studio directly (No SSMS needed):**
   - **View &rarr; Server Explorer** &rarr; Right-click **Data Connections &rarr; Add Connection...**
   - Server Name: `.\SQLEXPRESS` (किंवा `.`), Database: `StudentDB`.

---

## 🎯 परीक्षेत फक्त १ च Question Run कसा करायचा?

1. **Program.cs** उघडा.
2. `Application.Run(...)` मध्ये तुम्हाला हवा तो Form लिहा:
   ```csharp
   Application.Run(new InsertStudent());   // फक्त Q1
   // Application.Run(new DeleteRecord()); // फक्त Delete Student
   // Application.Run(new EmployeeManagement()); // फक्त Employee Management
   // Application.Run(new ProductManagement());  // फक्त Product Management
   ```
3. **`F5`** दाबा!

---

## 📑 Complete Index of Practical Questions & Tables Needed

| No | Topic / Concept | Core ADO.NET Class / Method | Required Table / SP | Form File |
| :---: | :--- | :--- | :--- | :--- |
| **Q1** | Insert Student Record | `SqlCommand.ExecuteNonQuery()` | `Student` | InsertStudent.cs |
| **Q2** | Retrieve Records via DataTable | `SqlDataAdapter.Fill(DataTable)` | `Student` | DisconnectedDataTable.cs |
| **Q3** | Retrieve Total Student Count | `SqlCommand.ExecuteScalar()` | `Student` | ExecuteScalarCount.cs |
| **Q4** | Retrieve Records via DataSet | `SqlDataAdapter.Fill(DataSet)` | `Student` | DisconnectedDataSet.cs |
| **Q5** | Accept & Insert Student Details | `SqlCommand.ExecuteNonQuery()` | `Student` | InsertRecord.cs |
| **Q6** | Sequential Read Row-by-Row | `SqlDataReader.Read()` | `Student` | DataReaderConnected.cs |
| **Q7** | Update Student Details by Roll No | `UPDATE ... ExecuteNonQuery()` | `Student` | UpdateRecord.cs |
| **Q8** | Delete Student Record by Roll No | `DELETE ... ExecuteNonQuery()` | `Student` | DeleteRecord.cs |
| **Q9** | Search Student by Roll No | `SqlDataReader.Read()` | `Student` | SearchStudent.cs |
| **Q10** | Navigate Records (First, Prev, Next, Last) | `DataTable.Rows[index]` | `Student` | NavigateRecords.cs |
| **Q11** | Auto-Save Grid Edits to Database | `SqlCommandBuilder`, `adapter.Update()` | `Student` | SqlCommandBuilderDemo.cs |
| **Q12** | Filter Grid using Dropdown Selection | `ComboBox`, `DataView.RowFilter` | `Student` | FilterComboBoxDataView.cs |
| **Q13** | Statistics - MAX, MIN, AVG Marks | `ExecuteScalar()` | `Student` | AggregateExecuteScalar.cs |
| **Q14** | Insert via Stored Procedure | `CommandType.StoredProcedure` | `Student` + `sp_InsertStudent` | StoredProcedureInsert.cs |
| **Q15** | Stored Procedure with OUTPUT | `ParameterDirection.Output` | `Student` + `sp_GetStudentCountByClass` | StoredProcedureOutput.cs |
| **Q16** | User Login Authentication System | `ExecuteScalar()` | `Users` | LoginAuthentication.cs |
| **Q17** | Transaction Management | `SqlTransaction` (`Commit`/`Rollback`) | `Student` | TransactionCommitRollback.cs |
| **Q18** | Master-Detail Relationship | `DataSet`, `DataRelation` | `Department` + `Student` | MasterDetailDataRelation.cs |
| **Q19** | Multiple Result Sets | `SqlDataReader.NextResult()` | `Department` + `Student` | MultipleResultSetsNextResult.cs |
| **Q20** | Details View in ListView Control | `ListView`, `SqlDataReader` | `Student` | ListViewSqlDataReader.cs |
| **Q21** | Export Grid Data to CSV File | `StreamWriter`, `DataGridViewRow` | `Student` | ExportCsvStreamWriter.cs |
| **Q22** | Employee Management (Connected + Disconnected) | `ExecuteNonQuery`, `ExecuteScalar`, `SqlDataReader`, `DataSet` | `Department` + `Employee` | EmployeeManagement.cs |
| **Q23** | Product Management & Category Stock (Auto-Suggest) | `ExecuteNonQuery`, `ExecuteScalar`, `SqlDataReader`, `DataView` | `Category` + `Product` | ProductManagement.cs |
