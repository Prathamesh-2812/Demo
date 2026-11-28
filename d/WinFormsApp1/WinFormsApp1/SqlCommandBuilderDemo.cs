using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class SqlCommandBuilderDemo : Form
    {
        private SqlConnection? connection;
        private SqlDataAdapter? adapter;
        private SqlCommandBuilder? commandBuilder;
        private DataTable dataTable = new DataTable();

        public SqlCommandBuilderDemo()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnLoad_Click(object sender, EventArgs e)
        {
            try
            {
                connection = new SqlConnection(ConnectionString);
                string sql = "SELECT RollNo, Name, Class, Marks FROM Student";

                adapter = new SqlDataAdapter(sql, connection);

                // SqlCommandBuilder automatically creates Insert, Update, and Delete commands
                commandBuilder = new SqlCommandBuilder(adapter);

                dataTable = new DataTable();
                adapter.Fill(dataTable);

                dgvStudents.DataSource = dataTable;

                lblStatus.ForeColor = Color.DarkGreen;
                lblStatus.Text = $"✓ Loaded {dataTable.Rows.Count} record(s). Edit directly in the grid and click 'Save Changes'!";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error loading data:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnSave_Click(object sender, EventArgs e)
        {
            if (adapter == null || dataTable == null)
            {
                MessageBox.Show("Please load data first.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                // Commits any pending edits from the DataGridView into the DataTable
                dgvStudents.EndEdit();

                // Automatically applies all Inserts, Updates, and Deletes to the database
                int rowsAffected = adapter.Update(dataTable);

                lblStatus.ForeColor = Color.DarkGreen;
                lblStatus.Text = $"✓ Database updated successfully! Rows synchronized: {rowsAffected}";
                MessageBox.Show($"All changes saved to database successfully!\nRows affected: {rowsAffected}", "Saved", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error saving changes:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}


