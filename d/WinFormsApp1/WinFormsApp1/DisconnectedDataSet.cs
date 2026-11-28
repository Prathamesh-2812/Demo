using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class DisconnectedDataSet : Form
    {
        public DisconnectedDataSet()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnRetrieveDataSet_Click(object sender, EventArgs e)
        {
            try
            {
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                // In-memory DataSet (Disconnected architecture)
                DataSet ds = new DataSet();

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sql, conn))
                    {
                        // Fills the DataSet with table name "Students"
                        adapter.Fill(ds, "Students");
                    }
                }

                // Bind the table from DataSet to DataGridView
                dgvStudents.DataSource = ds.Tables["Students"];

                int count = ds.Tables["Students"]?.Rows.Count ?? 0;
                lblStatus.ForeColor = Color.DarkGreen;
                lblStatus.Text = $"✓ Retrieved {count} record(s) into DataSet.Tables[\"Students\"].";
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Failed to retrieve records:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}

