using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class InsertRecord : Form
    {
        public InsertRecord()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnInsert_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtName.Text) ||
                string.IsNullOrWhiteSpace(txtClass.Text) ||
                string.IsNullOrWhiteSpace(txtMarks.Text))
            {
                MessageBox.Show("Please fill Name, Class and Marks.", "Validation Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (!double.TryParse(txtMarks.Text.Trim(), out double marks))
            {
                MessageBox.Show("Marks must be numeric.", "Validation Error", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            bool hasCustomRoll = int.TryParse(txtRollNo.Text.Trim(), out int rollNo);

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string insertQuery;
                    if (hasCustomRoll)
                    {
                        insertQuery = @"
                            SET IDENTITY_INSERT Student ON;
                            INSERT INTO Student (RollNo, Name, Class, Marks) VALUES (@RollNo, @Name, @Class, @Marks);
                            SET IDENTITY_INSERT Student OFF;";
                    }
                    else
                    {
                        insertQuery = "INSERT INTO Student (Name, Class, Marks) VALUES (@Name, @Class, @Marks);";
                    }

                    using (SqlCommand cmd = new SqlCommand(insertQuery, conn))
                    {
                        if (hasCustomRoll) cmd.Parameters.AddWithValue("@RollNo", rollNo);
                        cmd.Parameters.AddWithValue("@Name", txtName.Text.Trim());
                        cmd.Parameters.AddWithValue("@Class", txtClass.Text.Trim());
                        cmd.Parameters.AddWithValue("@Marks", marks);

                        int result = cmd.ExecuteNonQuery();

                        if (result > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Record inserted successfully! Rows affected: {result}";
                            MessageBox.Show("Student Record Saved Successfully!", "Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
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

        private void InsertRecord_Load(object sender, EventArgs e)
        {

        }
    }
}

