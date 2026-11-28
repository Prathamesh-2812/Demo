using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class DataReaderConnected : Form
    {
        public DataReaderConnected()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnRead_Click(object sender, EventArgs e)
        {
            lstRecords.Items.Clear();

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    // Connected Architecture: Live connection MUST stay open!
                    conn.Open();

                    string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            lstRecords.Items.Add(string.Format("{0,-10} | {1,-25} | {2,-15} | {3,-10}", "ROLL NO", "STUDENT NAME", "CLASS", "MARKS"));
                            lstRecords.Items.Add(new string('=', 70));

                            int rowCount = 0;

                            // Read sequentially row by row
                            while (reader.Read())
                            {
                                int rollNo = Convert.ToInt32(reader["RollNo"]);
                                string name = reader["Name"]?.ToString() ?? "";
                                string className = reader["Class"]?.ToString() ?? "";
                                double marks = Convert.ToDouble(reader["Marks"]);

                                lstRecords.Items.Add(string.Format("{0,-10} | {1,-25} | {2,-15} | {3,-10:F2}", rollNo, name, className, marks));
                                rowCount++;
                            }

                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Sequentially read {rowCount} row(s) using SqlDataReader.";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Failed to read sequentially:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}

