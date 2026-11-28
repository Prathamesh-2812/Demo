using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class AggregateExecuteScalar : Form
    {
        public AggregateExecuteScalar()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnCalculate_Click(object sender, EventArgs e)
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    // 1. Highest Marks
                    using (SqlCommand cmdMax = new SqlCommand("SELECT MAX(Marks) FROM Student", conn))
                    {
                        object res = cmdMax.ExecuteScalar();
                        double maxMarks = (res != DBNull.Value && res != null) ? Convert.ToDouble(res) : 0;
                        lblMax.Text = $"Highest Marks: {maxMarks:F2}%";
                    }

                    // 2. Lowest Marks
                    using (SqlCommand cmdMin = new SqlCommand("SELECT MIN(Marks) FROM Student", conn))
                    {
                        object res = cmdMin.ExecuteScalar();
                        double minMarks = (res != DBNull.Value && res != null) ? Convert.ToDouble(res) : 0;
                        lblMin.Text = $"Lowest Marks: {minMarks:F2}%";
                    }

                    // 3. Average Marks
                    using (SqlCommand cmdAvg = new SqlCommand("SELECT AVG(Marks) FROM Student", conn))
                    {
                        object res = cmdAvg.ExecuteScalar();
                        double avgMarks = (res != DBNull.Value && res != null) ? Convert.ToDouble(res) : 0;
                        lblAvg.Text = $"Average Marks: {avgMarks:F2}%";
                    }

                    lblStatus.ForeColor = Color.DarkGreen;
                    lblStatus.Text = "✓ All 3 scalar calculations completed successfully using ExecuteScalar()!";
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Error calculating statistics:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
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


