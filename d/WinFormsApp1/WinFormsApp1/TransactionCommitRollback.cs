using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using System.Data.SqlClient;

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
                    string sql1 = "INSERT INTO Student (Name, Class, Marks) VALUES ('Tran User A', 'TYBCS', 80.0)";
                    using (SqlCommand cmd1 = new SqlCommand(sql1, conn, tran))
                    {
                        cmd1.ExecuteNonQuery();
                        txtLog.AppendText("[Step 1] Inserted 'Tran User A' (Auto-Increment RollNo)\r\n");
                    }

                    string sql2 = "INSERT INTO Student (Name, Class, Marks) VALUES ('Tran User B', 'TYBCS', 85.0)";
                    using (SqlCommand cmd2 = new SqlCommand(sql2, conn, tran))
                    {
                        cmd2.ExecuteNonQuery();
                        txtLog.AppendText("[Step 2] Inserted 'Tran User B' (Auto-Increment RollNo)\r\n");
                    }

                    tran.Commit();
                    txtLog.AppendText(">>> [SUCCESS] tran.Commit() executed! Both records permanently saved to database.\r\n");
                    MessageBox.Show("Transaction successfully committed!", "Commit Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                    LoadGrid();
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
                    // Step 1: Valid insert
                    string sql1 = "INSERT INTO Student (Name, Class, Marks) VALUES ('Valid Student', 'TYBCS', 75.0)";
                    using (SqlCommand cmd1 = new SqlCommand(sql1, conn, tran))
                    {
                        cmd1.ExecuteNonQuery();
                        txtLog.AppendText("[Step 1] Inserted 'Valid Student' successfully in transaction.\r\n");
                    }

                    // Step 2: Intentional NOT NULL constraint failure (Name cannot be NULL!)
                    txtLog.AppendText("[Step 2] Attempting invalid insert (Name = NULL) to trigger Rollback...\r\n");
                    string sql2 = "INSERT INTO Student (Name, Class, Marks) VALUES (NULL, 'TYBCS', 90.0)";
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


