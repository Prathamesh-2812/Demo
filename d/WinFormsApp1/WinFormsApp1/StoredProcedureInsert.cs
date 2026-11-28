using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class StoredProcedureInsert : Form
    {
        public StoredProcedureInsert()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnExecuteProc_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtRollNo.Text.Trim(), out int rollNo))
            {
                MessageBox.Show("Please enter valid Roll No.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (string.IsNullOrWhiteSpace(txtName.Text) ||
                string.IsNullOrWhiteSpace(txtClass.Text) ||
                !double.TryParse(txtMarks.Text.Trim(), out double marks))
            {
                MessageBox.Show("Please enter all student fields correctly.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    // Using Stored Procedure
                    using (SqlCommand cmd = new SqlCommand("sp_InsertStudent", conn))
                    {
                        cmd.CommandType = CommandType.StoredProcedure;

                        cmd.Parameters.AddWithValue("@RollNo", rollNo);
                        cmd.Parameters.AddWithValue("@Name", txtName.Text.Trim());
                        cmd.Parameters.AddWithValue("@Class", txtClass.Text.Trim());
                        cmd.Parameters.AddWithValue("@Marks", marks);
                        cmd.Parameters.AddWithValue("@DeptId", 1);

                        int rows = cmd.ExecuteNonQuery();

                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Stored procedure 'sp_InsertStudent' executed successfully! Record inserted.";
                            MessageBox.Show("Student Record Inserted via Stored Procedure!", "Success", MessageBoxButtons.OK, MessageBoxIcon.Information);

                            txtRollNo.Clear();
                            txtName.Clear();
                            txtClass.Clear();
                            txtMarks.Clear();
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Stored Procedure Execution Failed:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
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


