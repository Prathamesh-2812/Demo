using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class StoredProcedureOutput : Form
    {
        public StoredProcedureOutput()
        {
            InitializeComponent();
            LoadGrid();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnExecute_Click(object sender, EventArgs e)
        {
            string targetClass = txtClass.Text.Trim();
            if (string.IsNullOrWhiteSpace(targetClass))
            {
                MessageBox.Show("Please enter a class name.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    using (SqlCommand cmd = new SqlCommand("sp_GetStudentCountByClass", conn))
                    {
                        cmd.CommandType = CommandType.StoredProcedure;

                        // Input parameter
                        cmd.Parameters.AddWithValue("@Class", targetClass);

                        // OUTPUT parameter
                        SqlParameter outParam = new SqlParameter("@TotalCount", SqlDbType.Int);
                        outParam.Direction = ParameterDirection.Output;
                        cmd.Parameters.Add(outParam);

                        cmd.ExecuteNonQuery();

                        // Read the returned OUTPUT value
                        int totalCount = Convert.ToInt32(cmd.Parameters["@TotalCount"].Value);

                        lblResult.Text = $"Total {targetClass} Students: {totalCount}";
                        lblStatus.ForeColor = Color.DarkGreen;
                        lblStatus.Text = $"✓ Stored procedure executed successfully! OUTPUT @TotalCount = {totalCount}";
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Error executing procedure with OUTPUT parameter:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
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


