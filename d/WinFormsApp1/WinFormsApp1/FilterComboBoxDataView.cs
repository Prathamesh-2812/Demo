using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class FilterComboBoxDataView : Form
    {
        private DataTable dtAllStudents = new DataTable();

        public FilterComboBoxDataView()
        {
            InitializeComponent();
            LoadInitialData();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void LoadInitialData()
        {
            try
            {
                dtAllStudents.Clear();
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sql, conn))
                    {
                        adapter.Fill(dtAllStudents);
                    }
                }

                dgvStudents.DataSource = dtAllStudents.DefaultView;

                // Populate distinct classes in ComboBox
                DataTable dtClasses = new DataTable();
                string sqlClasses = "SELECT DISTINCT Class FROM Student";
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sqlClasses, conn))
                    {
                        adapter.Fill(dtClasses);
                    }
                }

                cmbClasses.DataSource = dtClasses;
                cmbClasses.DisplayMember = "Class";
                cmbClasses.ValueMember = "Class";

                lblStatus.Text = $"Showing all {dtAllStudents.Rows.Count} student records.";
            }
            catch
            {
                // Wait for DB setup
            }
        }

        private void cmbClasses_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (cmbClasses.SelectedValue != null && dtAllStudents.Rows.Count > 0)
            {
                string selectedClass = cmbClasses.SelectedValue.ToString() ?? "";
                DataView dv = dtAllStudents.DefaultView;

                // In-memory filtering using DataView.RowFilter
                dv.RowFilter = $"Class = '{selectedClass}'";
                dgvStudents.DataSource = dv;

                lblStatus.Text = $"✓ Filtered: Showing {dv.Count} students in class '{selectedClass}'.";
            }
        }

        private void btnReset_Click(object sender, EventArgs e)
        {
            if (dtAllStudents.Rows.Count > 0)
            {
                dtAllStudents.DefaultView.RowFilter = string.Empty;
                dgvStudents.DataSource = dtAllStudents.DefaultView;
                lblStatus.Text = $"✓ Reset filter: Showing all {dtAllStudents.Rows.Count} students.";
            }
        }
    }
}


