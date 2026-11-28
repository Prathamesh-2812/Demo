using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class UpdateRecord : Form
    {
        public UpdateRecord()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnUpdate_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtRollNo.Text.Trim(), out int rollNo))
            {
                MessageBox.Show("Please enter a valid Roll No.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (string.IsNullOrWhiteSpace(txtClass.Text) || !double.TryParse(txtMarks.Text.Trim(), out double marks))
            {
                MessageBox.Show("Please enter valid Class and Marks.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string sql = "UPDATE Student SET Class = @Class, Marks = @Marks WHERE RollNo = @RollNo";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@Class", txtClass.Text.Trim());
                        cmd.Parameters.AddWithValue("@Marks", marks);
                        cmd.Parameters.AddWithValue("@RollNo", rollNo);

                        int rows = cmd.ExecuteNonQuery();

                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Record for Roll No {rollNo} updated successfully! Rows affected: {rows}";
                            MessageBox.Show("Record Updated Successfully!", "Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                            LoadGrid();
                        }
                        else
                        {
                            lblStatus.ForeColor = Color.DarkOrange;
                            lblStatus.Text = $"No student found with Roll No {rollNo}.";
                            MessageBox.Show("Student Record Not Found!", "Notice", MessageBoxButtons.OK, MessageBoxIcon.Warning);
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

        private void dgvStudents_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                var row = dgvStudents.Rows[e.RowIndex];
                if (row.Cells["RollNo"]?.Value != null) txtRollNo.Text = row.Cells["RollNo"].Value?.ToString() ?? "";
                if (row.Cells["Class"]?.Value != null) txtClass.Text = row.Cells["Class"].Value?.ToString() ?? "";
                if (row.Cells["Marks"]?.Value != null) txtMarks.Text = row.Cells["Marks"].Value?.ToString() ?? "";
            }
        }
}
}


