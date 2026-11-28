using System;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class ListViewSqlDataReader : Form
    {
        public ListViewSqlDataReader()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnLoadListView_Click(object sender, EventArgs e)
        {
            lvStudents.Items.Clear();

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();

                    string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            int count = 0;

                            while (reader.Read())
                            {
                                int rollNo = Convert.ToInt32(reader["RollNo"]);
                                string name = reader["Name"]?.ToString() ?? "";
                                string className = reader["Class"]?.ToString() ?? "";
                                double marks = Convert.ToDouble(reader["Marks"]);

                                // Create ListViewItem (First column: RollNo)
                                ListViewItem item = new ListViewItem(rollNo.ToString());

                                // Add sub-items for remaining columns
                                item.SubItems.Add(name);
                                item.SubItems.Add(className);
                                item.SubItems.Add(marks.ToString("F2"));

                                lvStudents.Items.Add(item);
                                count++;
                            }

                            lblStatus.Text = $"✓ Successfully populated {count} student records in ListView using SqlDataReader!";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error populating ListView:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}


