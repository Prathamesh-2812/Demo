using System.Data;
using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class ExecuteScalarCount : Form
    {
        public ExecuteScalarCount()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnCount_Click(object sender, EventArgs e)
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string query = "SELECT COUNT(*) FROM Student";

                    using (SqlCommand cmd = new SqlCommand(query, conn))
                    {
                        // ExecuteScalar() executes query and returns single scalar value
                        object scalarResult = cmd.ExecuteScalar();

                        int count = (scalarResult != null) ? Convert.ToInt32(scalarResult) : 0;

                        lblResult.Text = $"Total Students: {count}";
                        lblStatus.ForeColor = Color.DarkGreen;
                        lblStatus.Text = $"✓ ExecuteScalar() successfully executed! Count = {count}";
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Failed to count records:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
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

