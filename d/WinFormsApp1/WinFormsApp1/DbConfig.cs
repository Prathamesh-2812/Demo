using System;
using System.Data;
using System.Data.SqlClient;

namespace WinFormsApp1
{
    public static class DbConfig
    {
        public static string ConnectionString = @"Data Source=.\SQLEXPRESS;Initial Catalog=StudentDB;Integrated Security=True;TrustServerCertificate=True;";

        public static readonly string[] CommonServerInstances = new string[]
        {
            @".\SQLEXPRESS",
            ".",
            @"localhost\SQLEXPRESS",
            "localhost",
            @"(localdb)\MSSQLLocalDB"
        };

        /// <summary>
        /// Checks .\SQLEXPRESS first, and if not available on another PC,
        /// automatically switches to whichever SQL Server instance has StudentDB.
        /// Does NOT create any database or tables automatically.
        /// </summary>
        public static void ResolveActiveServer()
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString + "Connection Timeout=2;"))
                {
                    conn.Open();
                    return;
                }
            }
            catch { }

            foreach (string server in CommonServerInstances)
            {
                string testConn = $"Data Source={server};Initial Catalog=StudentDB;Integrated Security=True;TrustServerCertificate=True;Connection Timeout=2;";
                try
                {
                    using (SqlConnection conn = new SqlConnection(testConn))
                    {
                        conn.Open();
                        ConnectionString = $"Data Source={server};Initial Catalog=StudentDB;Integrated Security=True;TrustServerCertificate=True;";
                        return;
                    }
                }
                catch { }
            }
        }

        public static bool AutoDetectServer(out string detectedServer, out string message)
        {
            foreach (string server in CommonServerInstances)
            {
                string testMasterConn = $"Data Source={server};Initial Catalog=master;Integrated Security=True;TrustServerCertificate=True;Connection Timeout=3;";
                try
                {
                    using (SqlConnection conn = new SqlConnection(testMasterConn))
                    {
                        conn.Open();
                        detectedServer = server;
                        ConnectionString = $"Data Source={server};Initial Catalog=StudentDB;Integrated Security=True;TrustServerCertificate=True;";
                        message = $"Found active SQL Server at: '{server}'";
                        return true;
                    }
                }
                catch
                {
                    // Next
                }
            }

            detectedServer = ".";
            message = "Could not automatically find running SQL Server. Please check that SQL Server service is running.";
            return false;
        }

        
        private static bool _dbInitialized = false;
        public static void CheckAndInitDb()
        {
            if (_dbInitialized) return;

            // 1. First attempt with current ConnectionString
            if (EnsureDatabaseAndTable(ConnectionString, out _))
            {
                _dbInitialized = true;
                return;
            }

            // 2. If that failed (e.g. running on another PC with different instance name),
            // auto-detect which SQL Server instance exists on that PC!
            if (AutoDetectServer(out string detectedServer, out _))
            {
                if (EnsureDatabaseAndTable(ConnectionString, out _))
                {
                    _dbInitialized = true;
                    return;
                }
            }

            _dbInitialized = true;
        }

        public static bool EnsureDatabaseAndTable(string connString, out string message)
        {
            try
            {
                SqlConnectionStringBuilder builder = new SqlConnectionStringBuilder(connString);
                string server = builder.DataSource;
                bool integrated = builder.IntegratedSecurity;
                string uid = builder.UserID;
                string pwd = builder.Password;

                SqlConnectionStringBuilder masterBuilder = new SqlConnectionStringBuilder
                {
                    DataSource = server,
                    InitialCatalog = "master",
                    IntegratedSecurity = integrated,
                    TrustServerCertificate = true,
                    ConnectTimeout = 5
                };
                if (!integrated)
                {
                    masterBuilder.UserID = uid;
                    masterBuilder.Password = pwd;
                }

                using (SqlConnection masterConn = new SqlConnection(masterBuilder.ConnectionString))
                {
                    masterConn.Open();
                    string checkDbSql = @"
                        IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'StudentDB')
                        BEGIN
                            CREATE DATABASE StudentDB;
                        END";
                    using (SqlCommand cmd = new SqlCommand(checkDbSql, masterConn))
                    {
                        cmd.ExecuteNonQuery();
                    }
                }

                using (SqlConnection studentConn = new SqlConnection(connString))
                {
                    studentConn.Open();
                    string initSql = @"
                        -- Department
                        IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Department' AND xtype='U')
                        BEGIN
                            CREATE TABLE Department (
                                DeptId INT PRIMARY KEY,
                                DeptName NVARCHAR(50) NOT NULL
                            );
                            INSERT INTO Department VALUES 
                            (1, 'Computer Science'),
                            (2, 'Computer Applications'),
                            (3, 'Information Technology');
                        END;

                        -- Student (Auto-Increment with IDENTITY)
                        IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Student' AND xtype='U')
                        BEGIN
                            CREATE TABLE Student (
                                RollNo INT IDENTITY(1,1) PRIMARY KEY,
                                Name NVARCHAR(50) NOT NULL,
                                Class NVARCHAR(50) NOT NULL,
                                Marks FLOAT NOT NULL,
                                DeptId INT DEFAULT 1
                            );
                            SET IDENTITY_INSERT Student ON;
                            INSERT INTO Student (RollNo, Name, Class, Marks, DeptId) VALUES
                            (101, 'Prathamesh Bhosale', 'TYBCS', 88.5, 1),
                            (102, 'Rahul Sharma', 'TYBCA', 76.0, 2),
                            (103, 'Priya Patil', 'SYBCS', 91.2, 1),
                            (104, 'Sneha Deshmukh', 'TYBCA', 82.0, 2),
                            (105, 'Amit Kulkarni', 'FYBCS', 69.5, 1),
                            (106, 'Pooja Jadhav', 'TYBCA', 95.0, 2),
                            (107, 'Vikas Shinde', 'SYBCS', 58.5, 1);
                            SET IDENTITY_INSERT Student OFF;
                        END;

                        -- Users
                        IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Users' AND xtype='U')
                        BEGIN
                            CREATE TABLE Users (
                                Username NVARCHAR(50) PRIMARY KEY,
                                Password NVARCHAR(50) NOT NULL,
                                Role NVARCHAR(50) NOT NULL
                            );
                            INSERT INTO Users VALUES
                            ('admin', 'admin123', 'Administrator'),
                            ('student1', 'pass123', 'Student'),
                            ('teacher', 'teacher123', 'Staff');
                        END;";

                    using (SqlCommand cmd = new SqlCommand(initSql, studentConn))
                    {
                        cmd.ExecuteNonQuery();
                    }

                    // Stored procedure sp_InsertStudent (Supports both Auto-Increment and custom Roll No)
                    string procInsertSql = @"
                        IF EXISTS (SELECT * FROM sys.objects WHERE type = 'P' AND name = 'sp_InsertStudent')
                            DROP PROCEDURE sp_InsertStudent;
                        EXEC('CREATE PROCEDURE sp_InsertStudent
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
                        END');";
                    using (SqlCommand cmd = new SqlCommand(procInsertSql, studentConn))
                    {
                        cmd.ExecuteNonQuery();
                    }

                    // Stored procedure sp_GetStudentCountByClass
                    string procCountSql = @"
                        IF NOT EXISTS (SELECT * FROM sys.objects WHERE type = 'P' AND name = 'sp_GetStudentCountByClass')
                        BEGIN
                            EXEC('CREATE PROCEDURE sp_GetStudentCountByClass
                                @Class NVARCHAR(50),
                                @TotalCount INT OUTPUT
                            AS
                            BEGIN
                                SELECT @TotalCount = COUNT(*) FROM Student WHERE Class = @Class;
                            END');
                        END";
                    using (SqlCommand cmd = new SqlCommand(procCountSql, studentConn))
                    {
                        cmd.ExecuteNonQuery();
                    }
                }

                message = "Database 'StudentDB' and all Tables/Procedures are ready with sample data!";
                return true;
            }
            catch (Exception ex)
            {
                message = "Setup error: " + ex.Message;
                return false;
            }
        }
    }
}
