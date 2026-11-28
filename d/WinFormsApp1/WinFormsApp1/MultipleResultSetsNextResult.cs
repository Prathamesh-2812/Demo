using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class MultipleResultSetsNextResult : Form
    {
        public MultipleResultSetsNextResult()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnExecuteBatch_Click(object sender, EventArgs e)
        {
            lstSet1.Items.Clear();
            lstSet2.Items.Clear();

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    // Multiple queries combined in a single batch command
                    string batchSql = "SELECT DeptId, DeptName FROM Department; SELECT RollNo, Name, Class FROM Student;";

                    using (SqlCommand cmd = new SqlCommand(batchSql, conn))
                    {
                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            // 1. Read Result Set 1 (Department)
                            lstSet1.Items.Add(string.Format("{0,-8} | {1,-20}", "DEPT ID", "DEPARTMENT"));
                            lstSet1.Items.Add(new string('-', 30));

                            int set1Count = 0;
                            while (reader.Read())
                            {
                                int id = Convert.ToInt32(reader["DeptId"]);
                                string name = reader["DeptName"].ToString() ?? "";
                                lstSet1.Items.Add(string.Format("{0,-8} | {1,-20}", id, name));
                                set1Count++;
                            }

                            // 2. Move to Result Set 2 using NextResult()
                            if (reader.NextResult())
                            {
                                lstSet2.Items.Add(string.Format("{0,-8} | {1,-18} | {2,-8}", "ROLL", "NAME", "CLASS"));
                                lstSet2.Items.Add(new string('-', 35));

                                int set2Count = 0;
                                while (reader.Read())
                                {
                                    int roll = Convert.ToInt32(reader["RollNo"]);
                                    string sName = reader["Name"].ToString() ?? "";
                                    string sClass = reader["Class"].ToString() ?? "";
                                    lstSet2.Items.Add(string.Format("{0,-8} | {1,-18} | {2,-8}", roll, sName, sClass));
                                    set2Count++;
                                }

                                lblStatus.ForeColor = Color.DarkGreen;
                                lblStatus.Text = $"✓ Read {set1Count} department(s) and {set2Count} student(s) sequentially using reader.NextResult()!";
                            }
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Error reading multiple result sets:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}


