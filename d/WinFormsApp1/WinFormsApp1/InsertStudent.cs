using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class InsertStudent : Form
    {
        public InsertStudent()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnInsert_Click(object sender, EventArgs e)
        {
            // 1. Validation
            if (string.IsNullOrWhiteSpace(txtName.Text) ||
                string.IsNullOrWhiteSpace(txtClass.Text) ||
                string.IsNullOrWhiteSpace(txtMarks.Text))
            {
                MessageBox.Show("Please enter Student Name, Class and Marks.", "Validation Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (!double.TryParse(txtMarks.Text.Trim(), out double marks))
            {
                MessageBox.Show("Marks must be a valid number.", "Validation Error", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            string studentName = txtName.Text.Trim();
            string studentClass = txtClass.Text.Trim();
            bool hasCustomRoll = int.TryParse(txtRollNo.Text.Trim(), out int rollNo);

            // 2. ADO.NET Connection & Command with ExecuteNonQuery()
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string sql;
                    if (hasCustomRoll)
                    {
                        sql = @"
                            SET IDENTITY_INSERT Student ON;
                            INSERT INTO Student (RollNo, Name, Class, Marks) VALUES (@RollNo, @Name, @Class, @Marks);
                            SET IDENTITY_INSERT Student OFF;";
                    }
                    else
                    {
                        sql = "INSERT INTO Student (Name, Class, Marks) VALUES (@Name, @Class, @Marks);";
                    }

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        if (hasCustomRoll) cmd.Parameters.AddWithValue("@RollNo", rollNo);
                        cmd.Parameters.AddWithValue("@Name", studentName);
                        cmd.Parameters.AddWithValue("@Class", studentClass);
                        cmd.Parameters.AddWithValue("@Marks", marks);

                        int rowsAffected = cmd.ExecuteNonQuery();

                        if (rowsAffected > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Success! {rowsAffected} student record inserted successfully using ExecuteNonQuery().";
                            MessageBox.Show("Student Record Successfully Inserted!", "Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                            btnClear_Click(sender, e);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Database Error:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnClear_Click(object sender, EventArgs e)
        {
            txtRollNo.Clear();
            txtName.Clear();
            txtClass.Clear();
            txtMarks.Clear();
            txtRollNo.Focus();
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

