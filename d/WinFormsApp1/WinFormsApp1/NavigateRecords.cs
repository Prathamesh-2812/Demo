using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class NavigateRecords : Form
    {
        private DataTable dtStudents = new DataTable();
        private int currentRow = -1;

        public NavigateRecords()
        {
            InitializeComponent();
            btnLoad_Click(this, EventArgs.Empty);
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnLoad_Click(object sender, EventArgs e)
        {
            try
            {
                dtStudents.Clear();
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sql, conn))
                    {
                        adapter.Fill(dtStudents);
                        dgvStudents.DataSource = dtStudents;
                    }
                }

                if (dtStudents.Rows.Count > 0)
                {
                    ShowRecord(0);
                }
                else
                {
                    lblPosition.Text = "No student records found.";
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error loading records:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void ShowRecord(int index)
        {
            if (dtStudents.Rows.Count == 0 || index < 0 || index >= dtStudents.Rows.Count) return;

            currentRow = index;
            DataRow row = dtStudents.Rows[currentRow];

            txtRollNo.Text = row["RollNo"].ToString();
            txtName.Text = row["Name"].ToString();
            txtClass.Text = row["Class"].ToString();
            txtMarks.Text = row["Marks"].ToString();
            if (dgvStudents.Rows.Count > currentRow) { dgvStudents.ClearSelection(); dgvStudents.Rows[currentRow].Selected = true; }

            lblPosition.Text = $"Record: {currentRow + 1} of {dtStudents.Rows.Count}";
        }

        private void btnFirst_Click(object sender, EventArgs e)
        {
            ShowRecord(0);
        }

        private void btnPrev_Click(object sender, EventArgs e)
        {
            if (currentRow > 0)
            {
                ShowRecord(currentRow - 1);
            }
            else
            {
                MessageBox.Show("Already at the First record!", "Info", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private void btnNext_Click(object sender, EventArgs e)
        {
            if (currentRow < dtStudents.Rows.Count - 1)
            {
                ShowRecord(currentRow + 1);
            }
            else
            {
                MessageBox.Show("Already at the Last record!", "Info", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
        }

        private void btnLast_Click(object sender, EventArgs e)
        {
            ShowRecord(dtStudents.Rows.Count - 1);
        }
    }
}


