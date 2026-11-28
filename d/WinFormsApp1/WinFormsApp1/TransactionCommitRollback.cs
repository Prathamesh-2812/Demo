using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class TransactionCommitRollback : Form
    {
        public TransactionCommitRollback()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnCommitDemo_Click(object sender, EventArgs e)
        {
            txtLog.Clear();
            txtLog.AppendText(">>> Starting Successful Transaction...\r\n");

            using (SqlConnection conn = new SqlConnection(ConnectionString))
            {
                conn.Open();
                SqlTransaction tran = conn.BeginTransaction();

                try
                {
                    int rollA = new Random().Next(500, 700);
                    int rollB = rollA + 1;

                    string sql1 = $"INSERT INTO Student (RollNo, Name, Class, Marks) VALUES ({rollA}, 'Tran User A', 'TYBCS', 80.0)";
                    using (SqlCommand cmd1 = new SqlCommand(sql1, conn, tran))
                    {
                        cmd1.ExecuteNonQuery();
                        txtLog.AppendText($"[Step 1] Inserted Student {rollA} (Tran User A)\r\n");
                    }

                    string sql2 = $"INSERT INTO Student (RollNo, Name, Class, Marks) VALUES ({rollB}, 'Tran User B', 'TYBCS', 85.0)";
                    using (SqlCommand cmd2 = new SqlCommand(sql2, conn, tran))
                    {
                        cmd2.ExecuteNonQuery();
                        txtLog.AppendText($"[Step 2] Inserted Student {rollB} (Tran User B)\r\n");
                    }

                    tran.Commit();
                    txtLog.AppendText(">>> [SUCCESS] tran.Commit() executed! Both records permanently saved to database.\r\n");
                    MessageBox.Show("Transaction successfully committed!", "Commit Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
                catch (Exception ex)
                {
                    tran.Rollback();
                    txtLog.AppendText(">>> [FAILED] Exception occurred: " + ex.Message + "\r\n");
                }
            }
        }

        private void btnRollbackDemo_Click(object sender, EventArgs e)
        {
            txtLog.Clear();
            txtLog.AppendText(">>> Starting Failing Transaction (Duplicate Key Error Test)...\r\n");

            using (SqlConnection conn = new SqlConnection(ConnectionString))
            {
                conn.Open();
                SqlTransaction tran = conn.BeginTransaction();

                try
                {
                    int rollUnique = new Random().Next(800, 999);

                    // Step 1: Valid insert
                    string sql1 = $"INSERT INTO Student (RollNo, Name, Class, Marks) VALUES ({rollUnique}, 'Valid Student', 'TYBCS', 75.0)";
                    using (SqlCommand cmd1 = new SqlCommand(sql1, conn, tran))
                    {
                        cmd1.ExecuteNonQuery();
                        txtLog.AppendText($"[Step 1] Inserted Student {rollUnique} successfully in memory.\r\n");
                    }

                    // Step 2: Intentional duplicate key insert (will fail because 101 already exists!)
                    txtLog.AppendText("[Step 2] Attempting to insert duplicate Primary Key (RollNo 101)...\r\n");
                    string sql2 = "INSERT INTO Student (RollNo, Name, Class, Marks) VALUES (101, 'Duplicate Person', 'TYBCS', 90.0)";
                    using (SqlCommand cmd2 = new SqlCommand(sql2, conn, tran))
                    {
                        cmd2.ExecuteNonQuery();
                    }

                    tran.Commit();
                }
                catch (Exception ex)
                {
                    // Rollback cancels EVERYTHING in this transaction (even Step 1)!
                    tran.Rollback();
                    txtLog.AppendText(">>> [ROLLBACK] Error occurred: " + ex.Message + "\r\n");
                    txtLog.AppendText(">>> [ROLLBACK] tran.Rollback() executed! All operations undone (Step 1 was reverted).\r\n");
                    MessageBox.Show("Transaction Rolled Back! No data was inserted because Step 2 failed.", "Rollback Demo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                }
            }
        }
    
        private void LoadGrid()
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";
                    SqlDataAdapter da = new SqlDataAdapter(sql, conn);
                    DataTable dt = new DataTable();
                    da.Fill(dt);
                    dgvStudents.DataSource = dt;
                }
            }
            catch { }
        }
}
}


