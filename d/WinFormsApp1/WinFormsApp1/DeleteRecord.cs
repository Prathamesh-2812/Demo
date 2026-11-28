using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class DeleteRecord : Form
    {
        public DeleteRecord()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtRollNo.Text.Trim(), out int rollNo))
            {
                MessageBox.Show("Please enter a valid Roll No.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult confirm = MessageBox.Show($"Are you sure you want to permanently delete Roll No {rollNo}?", "Confirm Delete", MessageBoxButtons.YesNo, MessageBoxIcon.Question);
            if (confirm != DialogResult.Yes) return;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string sql = "DELETE FROM Student WHERE RollNo = @RollNo";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@RollNo", rollNo);

                        int rows = cmd.ExecuteNonQuery();

                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Record for Roll No {rollNo} successfully deleted!";
                            MessageBox.Show("Student Record Deleted Successfully!", "Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                            txtRollNo.Clear();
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
            if (e.RowIndex >= 0 && dgvStudents.Rows[e.RowIndex].Cells["RollNo"]?.Value != null)
            {
                txtRollNo.Text = dgvStudents.Rows[e.RowIndex].Cells["RollNo"].Value?.ToString() ?? "";
            }
        }
}
}


