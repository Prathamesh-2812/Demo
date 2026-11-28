using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class SearchStudent : Form
    {
        public SearchStudent()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnSearch_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtSearchRoll.Text.Trim(), out int rollNo))
            {
                MessageBox.Show("Please enter a valid numeric Roll No.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string sql = "SELECT Name, Class, Marks FROM Student WHERE RollNo = @RollNo";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@RollNo", rollNo);

                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                txtName.Text = reader["Name"]?.ToString() ?? "";
                                txtClass.Text = reader["Class"]?.ToString() ?? "";
                                txtMarks.Text = reader["Marks"]?.ToString() ?? "";

                                lblStatus.ForeColor = Color.DarkGreen;
                                lblStatus.Text = $"✓ Student record found for Roll No {rollNo}!";
                            }
                            else
                            {
                                txtName.Clear();
                                txtClass.Clear();
                                txtMarks.Clear();

                                lblStatus.ForeColor = Color.DarkOrange;
                                lblStatus.Text = $"No student found with Roll No {rollNo}.";
                                MessageBox.Show("Student Record Not Found!", "Not Found", MessageBoxButtons.OK, MessageBoxIcon.Information);
                            }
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
                txtSearchRoll.Text = dgvStudents.Rows[e.RowIndex].Cells["RollNo"].Value?.ToString() ?? "";
                btnSearch_Click(this, EventArgs.Empty);
            }
        }
}
}


