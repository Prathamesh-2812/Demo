# Complete ADO.NET Practical Examination Suite (21 Questions)

A complete university-grade C# Windows Forms application suite covering all 21 practical exam questions for ADO.NET and Database Programming. Every question is an independent, self-contained Form featuring live database interaction with a live DataGridView.

---

## 🗄️ Database & Table Creation (डेटाबेस आणि टेबल निर्मिती)

You can set up the database in **two ways**:
1. **Automatic (स्वयंचलित):** The application automatically creates the database, tables, and sample data on startup.
2. **Manual (SSMS द्वारे मॅन्युअल):** You can execute the full SQL script below in SQL Server Management Studio (SSMS).

---

### Method 1: Automatic Setup (सर्वात सोपे - आपोआप तयार होते)
- The application includes an auto-initializer in `DbConfig.cs` and `Program.cs`.
- When you press **F5** (or run `dotnet run`), it detects the active SQL Server instance (`.\SQLEXPRESS`, `.`, `localhost`, etc.) and automatically creates `StudentDB`, all tables, sample data, and stored procedures in the background without needing any manual SQL execution!

---

### Method 2: Manual SQL Script for SSMS (SQL Server Management Studio)

If your college professor or examiner asks you to create the database and tables manually in SSMS, copy and run the complete SQL script below:

```sql
-- ========================================================================
-- STEP 1: CREATE DATABASE
-- ========================================================================
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'StudentDB')
BEGIN
    CREATE DATABASE StudentDB;
    PRINT 'Database StudentDB created successfully.';
END
GO

USE StudentDB;
GO

-- ========================================================================
-- STEP 2: CREATE DEPARTMENT TABLE (For Master-Detail Relations)
-- ========================================================================
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Department' AND xtype='U')
BEGIN
    CREATE TABLE Department (
        DeptId INT PRIMARY KEY,
        DeptName NVARCHAR(50) NOT NULL
    );

    INSERT INTO Department (DeptId, DeptName) VALUES 
    (1, 'Computer Science'),
    (2, 'Computer Applications'),
    (3, 'Information Technology');

    PRINT 'Table Department created with sample records.';
END
GO

-- ========================================================================
-- STEP 3: CREATE STUDENT TABLE (With IDENTITY / Auto-Increment)
-- ========================================================================
-- IDENTITY(1,1) = Auto-Increment Primary Key
-- (पहिला नंबर 1 पासून सुरू होतो आणि प्रत्येक नवीन विद्यार्थ्याला आपोआप पुढचा नंबर मिळतो)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Student' AND xtype='U')
BEGIN
    CREATE TABLE Student (
        RollNo INT IDENTITY(1,1) PRIMARY KEY,  -- << Auto-Incremented Primary Key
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

    PRINT 'Table Student created with IDENTITY(1,1) Auto-Increment.';
END
GO

-- ========================================================================
-- STEP 4: CREATE USERS TABLE (For Login Authentication Practical)
-- ========================================================================
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Users' AND xtype='U')
BEGIN
    CREATE TABLE Users (
        Username NVARCHAR(50) PRIMARY KEY,
        Password NVARCHAR(50) NOT NULL,
        Role NVARCHAR(50) NOT NULL
    );

    INSERT INTO Users (Username, Password, Role) VALUES
    ('admin',    'admin123',   'Administrator'),
    ('student1', 'pass123',    'Student'),
    ('teacher',  'teacher123', 'Staff');

    PRINT 'Table Users created with sample credentials.';
END
GO

-- ========================================================================
-- STEP 5: STORED PROCEDURE 1 - INSERT STUDENT (Supports Auto-Increment)
-- ========================================================================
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

-- ========================================================================
-- STEP 6: STORED PROCEDURE 2 - COUNT BY CLASS (OUTPUT Parameter)
-- ========================================================================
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

PRINT '=======================================================';
PRINT 'ALL DATABASE OBJECTS INITIALIZED AND READY TO USE!';
PRINT '=======================================================';
```

---

### 💡 Auto-Increment (IDENTITY) कसे काम करते?

SQL Server मध्ये **Auto-Increment** करण्यासाठी `IDENTITY(seed, increment)` वापरले जाते:
- `seed = 1`: पहिला नंबर 1 पासून सुरू होतो.
- `increment = 1`: प्रत्येक नवीन रेकॉर्डसोबत नंबर 1 ने वाढतो (1, 2, 3, 4...).

#### १. Auto-Increment Insert (रोल नंबर न देता आपोआप नंबर येण्यासाठी):
```sql
-- RollNo देण्याची गरज नाही, SQL Server स्वतः पुढचा RollNo देईल
INSERT INTO Student (Name, Class, Marks, DeptId)
VALUES ('Kiran Rao', 'TYBCS', 87.5, 1);
```

#### २. Custom RollNo Insert (स्वतःचा रोल नंबर टाकायचा असल्यास):
```sql
-- IDENTITY_INSERT चालू करून स्वतःचा RollNo टाकू शकता
SET IDENTITY_INSERT Student ON;
INSERT INTO Student (RollNo, Name, Class, Marks, DeptId)
VALUES (108, 'Neha Kadam', 'TYBCS', 91.0, 1);
SET IDENTITY_INSERT Student OFF;
```

> **टीप:** आपल्या C# ॲप्लिकेशनमधील सर्व Forms ([InsertStudent.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/InsertStudent.cs), [InsertRecord.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/InsertRecord.cs)) मध्ये हे दोन्ही प्रकार सपोर्टेड आहेत. तुम्ही Roll Number रिकामा ठेवला तरी आपोआप नंबर मिळतो, किंवा स्वतःचा नंबर टाकला तरी सेव्ह होतो!

---

## 📋 Complete 21 Practical Questions Index

All forms have clean, descriptive names (no `Form_Q` prefix) matching the exact practical topic:

| No | Question Title | Core ADO.NET Class / Method | File Name |
|---|---|---|---|
| **Q1** | Insert Student Record | `SqlCommand.ExecuteNonQuery()` | [InsertStudent.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/InsertStudent.cs) |
| **Q2** | Retrieve Records via DataTable (Disconnected) | `SqlDataAdapter.Fill(DataTable)` | [DisconnectedDataTable.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/DisconnectedDataTable.cs) |
| **Q3** | Retrieve Total Student Count | `SqlCommand.ExecuteScalar()` | [ExecuteScalarCount.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/ExecuteScalarCount.cs) |
| **Q4** | Retrieve Records via DataSet (Disconnected) | `SqlDataAdapter.Fill(DataSet)` | [DisconnectedDataSet.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/DisconnectedDataSet.cs) |
| **Q5** | Accept & Insert Student Details | `SqlCommand.ExecuteNonQuery()` | [InsertRecord.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/InsertRecord.cs) |
| **Q6** | Sequential Read Row-by-Row | `SqlDataReader.Read()` (Connected) | [DataReaderConnected.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/DataReaderConnected.cs) |
| **Q7** | Update Student Details by Roll No | `UPDATE ... ExecuteNonQuery()` | [UpdateRecord.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/UpdateRecord.cs) |
| **Q8** | Delete Student Record by Roll No | `DELETE ... ExecuteNonQuery()` | [DeleteRecord.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/DeleteRecord.cs) |
| **Q9** | Search Student by Roll No | `SqlDataReader.Read()` | [SearchStudent.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/SearchStudent.cs) |
| **Q10**| Navigate Records (First, Prev, Next, Last) | `DataTable.Rows[index]` | [NavigateRecords.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/NavigateRecords.cs) |
| **Q11**| Auto-Save Grid Edits to Database | `SqlCommandBuilder`, `adapter.Update()` | [SqlCommandBuilderDemo.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/SqlCommandBuilderDemo.cs) |
| **Q12**| Filter Grid using Dropdown Selection | `ComboBox`, `DataView.RowFilter` | [FilterComboBoxDataView.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/FilterComboBoxDataView.cs) |
| **Q13**| Statistics - Highest, Lowest, Average Marks | `ExecuteScalar()`, `MAX`, `MIN`, `AVG` | [AggregateExecuteScalar.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/AggregateExecuteScalar.cs) |
| **Q14**| Insert via Stored Procedure | `CommandType.StoredProcedure` | [StoredProcedureInsert.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/StoredProcedureInsert.cs) |
| **Q15**| Stored Procedure with OUTPUT Parameter | `ParameterDirection.Output` | [StoredProcedureOutput.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/StoredProcedureOutput.cs) |
| **Q16**| User Login Authentication System | `Users` Table, `ExecuteScalar()` | [LoginAuthentication.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/LoginAuthentication.cs) |
| **Q17**| Transaction Management | `SqlTransaction` (`Commit` & `Rollback`)| [TransactionCommitRollback.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/TransactionCommitRollback.cs) |
| **Q18**| Master-Detail Relationship | `DataSet`, `DataRelation` (Dept -> Student)| [MasterDetailDataRelation.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/MasterDetailDataRelation.cs) |
| **Q19**| Multiple Result Sets in Single Command | `SqlDataReader.NextResult()` | [MultipleResultSetsNextResult.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/MultipleResultSetsNextResult.cs) |
| **Q20**| Details View in ListView Control | `ListView`, `SqlDataReader` | [ListViewSqlDataReader.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/ListViewSqlDataReader.cs) |
| **Q21**| Export Grid Data to CSV File | `StreamWriter`, `DataGridViewRow` loop | [ExportCsvStreamWriter.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/ExportCsvStreamWriter.cs) |

---

## 🎯 How to Run ONLY ONE Single Question Directly (परीक्षेत फक्त १ च फॉर्म कसा चालवायचा)

If your practical slip asks for only one specific question (e.g. "Insert student details" or "Delete student record"), you do not need the dashboard. 

Open **[Program.cs](file:///d:/Songs/d/WinFormsApp1/WinFormsApp1/Program.cs)** and change line 15:

```csharp
// To run Insert Student:
Application.Run(new InsertStudent());

// To run Delete Student:
Application.Run(new DeleteRecord());

// To run Update Student:
Application.Run(new UpdateRecord());

// To run Search Student:
Application.Run(new SearchStudent());

// To run All 21 questions dashboard:
Application.Run(new Form1());
```

Press **F5** to run directly!

---

## 💾 How to Copy & Run on Another PC (दुसऱ्या PC वर चालवण्यासाठी)

1. **Copy:** Copy the entire `WinFormsApp1` project folder to your Pen Drive.
2. **Paste:** Paste the folder on the other computer (e.g. `Desktop` or `D:\`).
3. **Open:** Double-click **`WinFormsApp1.sln`** to open in Visual Studio.
4. **Run:** Press **F5** (or green Play button ▶ `WinFormsApp1`).
5. **Auto-Configuration:** The application automatically finds the active SQL Server on that PC and initializes all tables and procedures.

---

## 💡 Viva Questions & Quick Concepts (तोंडी परीक्षेसाठी महत्त्वाचे मुद्दे)

1. **Connected vs Disconnected Architecture:**
   - **Connected (`SqlDataReader`):** Maintains an open, active database connection while reading records row-by-row in a forward-only, read-only stream. Fast and uses minimal memory.
   - **Disconnected (`SqlDataAdapter` + `DataTable`/`DataSet`):** Opens the connection, fills data into local in-memory tables (`adapter.Fill(dt)`), and immediately closes the connection. Users browse and edit data offline.

2. **ExecuteNonQuery vs ExecuteScalar vs ExecuteReader:**
   - `ExecuteNonQuery()`: For `INSERT`, `UPDATE`, `DELETE`, `DDL`. Returns the number of affected rows (integer).
   - `ExecuteScalar()`: For aggregate queries (`COUNT(*)`, `MAX()`, `MIN()`, `AVG()`). Returns the first column of the first row (object).
   - `ExecuteReader()`: For `SELECT` queries returning multiple rows and columns. Returns a `SqlDataReader` object.

3. **SqlCommandBuilder:**
   - Automatically generates `INSERT`, `UPDATE`, and `DELETE` commands for a `SqlDataAdapter` based on a `SELECT` query, allowing one-line database updates via `adapter.Update(dataTable)`.

4. **SqlTransaction:**
   - Ensures ACID properties. Operations within the transaction are made permanent using `tran.Commit()`, or undone if any error occurs using `tran.Rollback()`.
