# ASP.NET Web Forms Practical Examination Solutions (All 17 Questions)

This repository contains **17 standalone, fully functional ASP.NET Web Forms applications** tailored for university practical examinations. Each form accepts user inputs and **displays the submitted data immediately below the form on the same page** in a clean, formatted card/table.

---

## 📑 Complete Index of Practical Questions & Files

| No | Topic / Concept | Web Form (.aspx) | Code-Behind (.aspx.cs) | What is Displayed Below the Form |
| :---: | :--- | :--- | :--- | :--- |
| **1** | Basic Controls | `StudentDetails.aspx` | `StudentDetails.aspx.cs` | Submitted student details table (Roll, Name, Gender, Branch, Hobbies, Skills, Address) |
| **2** | Validation Controls | `StudentRegistration.aspx` | `StudentRegistration.aspx.cs` | Verified registration confirmation with validated inputs |
| **3** | Master & Content Pages | `Site.Master`<br/>`ContentPage1.aspx`<br/>`ContentPage2.aspx` | `Site.Master.cs`<br/>`ContentPage1.aspx.cs`<br/>`ContentPage2.aspx.cs` | Updates / reads Master Page header label dynamically via `MasterType` & `FindControl()` |
| **4** | Calendar Controls | `DateDifference.aspx` | `DateDifference.aspx.cs` | Selected From Date, To Date, and calculated duration in days |
| **5** | AdRotator & XML | `AdRotatorDemo.aspx`<br/>*(Data: `Ads.xml`)* | `AdRotatorDemo.aspx.cs` | Current ad image, alternate text, navigate URL, and active keyword filter |
| **6** | FileUpload Control | `FileUploadDemo.aspx` | `FileUploadDemo.aspx.cs` | Uploaded document title, original file name, size (KB), content type, and image preview |
| **7** | MultiView & View | `MultiViewWizard.aspx` | `MultiViewWizard.aspx.cs` | Complete 3-step consolidated candidate registration profile |
| **8** | Compare & Custom Validator | `ValidationCompareCustom.aspx` | `ValidationCompareCustom.aspx.cs` | Validated credentials (password match confirmation & even security pin check) |
| **9** | Session State | `LoginSession.aspx`<br/>`WelcomeSession.aspx` | `LoginSession.aspx.cs`<br/>`WelcomeSession.aspx.cs` | Active user session metadata (Username, Role, Login Time, Session ID) |
| **10** | Cookie State Management | `CookiePreferences.aspx` | `CookiePreferences.aspx.cs` | Saved cookie details, expiration type, and applied background color |
| **11** | ViewState & QueryString | `StateQueryView.aspx` | `StateQueryView.aspx.cs` | ViewState counter hits across postbacks & parsed QueryString parameters |
| **12** | ADO.NET Record Insert | `EmployeeDatabase.aspx` | `EmployeeDatabase.aspx.cs` | Insert confirmation message & full database records table |
| **13** | GridView Paging & Search | `GridViewPagingSearch.aspx` | `GridViewPagingSearch.aspx.cs` | Filtered records counter, paginated GridView, & selected student details card |
| **14** | Web User Control (.ascx) | `UserControlDemo.aspx`<br/>*(Control: `LoginControl.ascx`)* | `UserControlDemo.aspx.cs`<br/>`LoginControl.ascx.cs` | User Control extracted properties (Username, masked Password, event timestamp) |
| **15** | AJAX Extensions & Timer | `AjaxDigitalClock.aspx` | `AjaxDigitalClock.aspx.cs` | Live digital clock (updating every second), timezone info, & logged timestamps |
| **16** | Student Admission Form (All Validators) | `StudentAdmission.aspx` | `StudentAdmission.aspx.cs` | Validated Admission table (Name, Age, Email, Password/Compare, Course, Marks) |
| **17** | College Portal (Master & 4 Content Pages) | `CollegePortal.Master`<br/>`StudentProfile.aspx`<br/>`Courses.aspx`<br/>`Results.aspx`<br/>`Contact.aspx` | `CollegePortal.Master.cs`<br/>`StudentProfile.aspx.cs`<br/>`Courses.aspx.cs`<br/>`Results.aspx.cs`<br/>`Contact.aspx.cs` | Common Header, Nav, Footer; Content pages modify Master Page controls & show data tables |

---

## 🗄️ Database Creation & Table Creation SQL Commands (With Auto-Increment)

The complete SQL script is also available in the project file: **`DatabaseScript.sql`**.

### 1. Database Creation Command
```sql
-- Step 1: Create a new Database
CREATE DATABASE CollegeDB;
GO

-- Step 2: Select and switch to the database
USE CollegeDB;
GO
```

---

### 2. Table Creation: `Students` (Auto-Increment Primary Key)
Used for: Student Registration, Student Details, and GridView Search/Paging practicals.
```sql
CREATE TABLE Students
(
    -- IDENTITY(1,1) generates AUTO-INCREMENT values starting at 1, increasing by 1
    StudentID INT IDENTITY(1,1) PRIMARY KEY,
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
```

---

### 3. Table Creation: `Employees` (Auto-Increment Primary Key)
Used for: ADO.NET Record Entry (`EmployeeDatabase.aspx`).
```sql
CREATE TABLE Employees
(
    -- IDENTITY(1,1) generates AUTO-INCREMENT values starting at 1, increasing by 1
    EmpID INT IDENTITY(1,1) PRIMARY KEY,
    EmpCode VARCHAR(50) NOT NULL,
    EmpName VARCHAR(100) NOT NULL,
    Department VARCHAR(50),
    Salary DECIMAL(10,2),
    CreatedAt DATETIME DEFAULT GETDATE()
);
GO
```

---

### 4. Sample INSERT Statements (Auto-Increment in Action)
> **Important Exam Note:** When inserting records into tables with `IDENTITY(1,1)`, do **NOT** specify `StudentID` or `EmpID` in the column list; SQL Server automatically assigns `1`, `2`, `3`... sequentially.

```sql
-- Insert into Students
INSERT INTO Students (RollNo, StudentName, Gender, Course, Email, Mobile, Age, Marks, Grade, Address)
VALUES 
(101, 'Sachin Tendulkar', 'Male', 'Computer Engineering', 'sachin@college.edu', '9876543210', 20, 92.50, 'A+', 'Mumbai'),
(102, 'Rohit Sharma', 'Male', 'Information Technology', 'rohit@college.edu', '9876543211', 21, 85.00, 'A', 'Nagpur'),
(103, 'Pooja Patil', 'Female', 'Computer Engineering', 'pooja@college.edu', '9876543212', 20, 88.00, 'A', 'Pune');

-- Insert into Employees
INSERT INTO Employees (EmpCode, EmpName, Department, Salary)
VALUES 
('EMP-101', 'Anand Kulkarni', 'Information Technology', 75000.00),
('EMP-102', 'Sneha Deshmukh', 'Human Resources', 58000.00),
('EMP-103', 'Rohan Shinde', 'Finance & Accounts', 62000.00);

-- Verify records
SELECT * FROM Students;
SELECT * FROM Employees;
GO
```

---

### 5. ASP.NET `Web.config` Connection String
In `Web.config`, connect to SQL Server inside the `<configuration>` section:
```xml
<connectionStrings>
  <add name="CollegeDBConnectionString" 
       connectionString="Data Source=.;Initial Catalog=CollegeDB;Integrated Security=True" 
       providerName="System.Data.SqlClient" />
</connectionStrings>
```

---

### 📌 How to Run SQL Commands in the Exam Lab
1. **Using SQL Server Management Studio (SSMS):**
   - Open SSMS &rarr; Connect to Server (`.` or `localhost` or `SQLEXPRESS`).
   - Click **New Query** (or press `Ctrl + N`).
   - Paste the commands from above and click **Execute** (`F5`).
2. **Using Visual Studio directly (No SSMS needed):**
   - In Visual Studio, go to **View &rarr; Server Explorer** (or **SQL Server Object Explorer**).
   - Right-click **Data Connections &rarr; Add Connection...**
   - Server Name: `.` or `(localdb)\MSSQLLocalDB`.
   - Once connected, right-click the database &rarr; **New Query** &rarr; paste & press **Execute** (`Ctrl + Shift + E`).

---

## 🚀 How to Run Any Single Question in Visual Studio

You can run whichever question the examiner asks for:

### Option 1: Right-Click "View in Browser" (Fastest - Recommended)
1. Open Visual Studio.
2. In **Solution Explorer**, find and **Right-click** the desired `.aspx` file (e.g. `DateDifference.aspx` or `FileUploadDemo.aspx`).
3. Click **"View in Browser"** (Shortcut: `Ctrl + Shift + W`).
4. **Only that specific practical question opens directly in the browser!**

### Option 2: Set as Start Page
1. In **Solution Explorer**, right-click the `.aspx` file you want to execute.
2. Click **"Set As Start Page"**.
3. Press **`F5`** or click the green **Play (IIS Express)** button.

### Option 3: Direct URL in Browser
Type the file name at the end of your IIS Express URL:
- `https://localhost:44322/StudentDetails.aspx`
- `https://localhost:44322/StudentRegistration.aspx`
- `https://localhost:44322/ContentPage1.aspx`
- `https://localhost:44322/DateDifference.aspx`
- `https://localhost:44322/AdRotatorDemo.aspx`
- `https://localhost:44322/FileUploadDemo.aspx`
- `https://localhost:44322/MultiViewWizard.aspx`
- `https://localhost:44322/ValidationCompareCustom.aspx`
- `https://localhost:44322/LoginSession.aspx`
- `https://localhost:44322/CookiePreferences.aspx`
- `https://localhost:44322/StateQueryView.aspx`
- `https://localhost:44322/EmployeeDatabase.aspx`
- `https://localhost:44322/GridViewPagingSearch.aspx`
- `https://localhost:44322/UserControlDemo.aspx`
- `https://localhost:44322/AjaxDigitalClock.aspx`
- `https://localhost:44322/StudentAdmission.aspx`
- `https://localhost:44322/StudentProfile.aspx` (`Courses.aspx`, `Results.aspx`, `Contact.aspx`)

---

## 💡 Practical Examination Notes & Concepts

1. **Displaying Data on the Same Page:**
   - Every page features an `asp:Panel ID="pnlResult" Visible="false"` containing an `asp:Label ID="lblResult"`.
   - On the Button `Click` event handler in the code-behind (`.aspx.cs`), values from all controls are gathered, formatted into HTML (`<table>` / `<div>`), assigned to `lblResult.Text`, and `pnlResult.Visible = true;` makes the output visible below the form.

2. **No HTTP 403.14 Error:**
   - `Web.config` is pre-configured with `<defaultDocument>` and `<directoryBrowse enabled="true" />` so root URL requests always work cleanly without forbidden errors.
