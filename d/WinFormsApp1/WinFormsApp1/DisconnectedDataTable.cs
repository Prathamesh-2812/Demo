using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class DisconnectedDataTable : Form
    {
        public DisconnectedDataTable()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnRetrieve_Click(object sender, EventArgs e)
        {
            try
            {
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                // In-memory DataTable (Disconnected container)
                DataTable dt = new DataTable();

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    // SqlDataAdapter manages the connection lifecycle automatically
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sql, conn))
                    {
                        adapter.Fill(dt); // Opens conn -> fetches records into RAM -> closes conn!
                    }
                }

                // Bind in-memory table to DataGridView
                dgvStudents.DataSource = dt;

                lblStatus.ForeColor = Color.DarkGreen;
                lblStatus.Text = $"✓ Retrieved {dt.Rows.Count} student record(s) into DataTable.";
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

