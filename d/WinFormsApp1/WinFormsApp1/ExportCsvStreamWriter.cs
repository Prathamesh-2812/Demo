using System;
using System.Data;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class ExportCsvStreamWriter : Form
    {
        private DataTable dt = new DataTable();

        public ExportCsvStreamWriter()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnLoadGrid_Click(object sender, EventArgs e)
        {
            try
            {
                dt = new DataTable();
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student ORDER BY RollNo ASC";

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    using (SqlDataAdapter adapter = new SqlDataAdapter(sql, conn))
                    {
                        adapter.Fill(dt);
                    }
                }

                dgvStudents.DataSource = dt;
                lblStatus.Text = $"✓ Loaded {dt.Rows.Count} student records. Ready to export.";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error loading records:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnExportCsv_Click(object sender, EventArgs e)
        {
            if (dgvStudents.Rows.Count == 0)
            {
                MessageBox.Show("Please load records into the grid before exporting.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            using (SaveFileDialog sfd = new SaveFileDialog())
            {
                sfd.Filter = "CSV File (*.csv)|*.csv|All Files (*.*)|*.*";
                sfd.FileName = "Student_Records_Export.csv";

                if (sfd.ShowDialog() == DialogResult.OK)
                {
                    try
                    {
                        using (StreamWriter sw = new StreamWriter(sfd.FileName, false))
                        {
                            // 1. Write Header Column Names
                            for (int i = 0; i < dgvStudents.Columns.Count; i++)
                            {
                                sw.Write(dgvStudents.Columns[i].HeaderText);
                                if (i < dgvStudents.Columns.Count - 1) sw.Write(",");
                            }
                            sw.WriteLine();

                            // 2. Write Data Rows
                            int rowCount = 0;
                            foreach (DataGridViewRow row in dgvStudents.Rows)
                            {
                                if (!row.IsNewRow)
                                {
                                    for (int i = 0; i < dgvStudents.Columns.Count; i++)
                                    {
                                        string cellVal = row.Cells[i].Value?.ToString() ?? "";
                                        if (cellVal.Contains(",")) cellVal = $"\"{cellVal}\"";
                                        sw.Write(cellVal);

                                        if (i < dgvStudents.Columns.Count - 1) sw.Write(",");
                                    }
                                    sw.WriteLine();
                                    rowCount++;
                                }
                            }

                            lblStatus.Text = $"✓ Successfully exported {rowCount} records to: {Path.GetFileName(sfd.FileName)}";
                            MessageBox.Show($"Export Completed Successfully!\nFile saved at:\n{sfd.FileName}", "Export Success", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        }
                    }
                    catch (Exception ex)
                    {
                        MessageBox.Show("Failed to export file:\n" + ex.Message, "Export Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
            }
        }
    }
}

