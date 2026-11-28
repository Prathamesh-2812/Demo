using System;
using System.Drawing;
using System.Windows.Forms;

namespace WinFormsApp1
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
            txtGlobalConn.Text = DbConfig.ConnectionString;
        }

        private void txtGlobalConn_TextChanged(object sender, EventArgs e)
        {
            DbConfig.ConnectionString = txtGlobalConn.Text.Trim();
        }

        private void btnAutoDetect_Click(object sender, EventArgs e)
        {
            lblGlobalStatus.ForeColor = Color.DarkSlateBlue;
            lblGlobalStatus.Text = "Scanning for available SQL Server instances on this PC...";
            Application.DoEvents();

            if (DbConfig.AutoDetectServer(out string detectedServer, out string message))
            {
                txtGlobalConn.Text = DbConfig.ConnectionString;
                lblGlobalStatus.ForeColor = Color.DarkGreen;
                lblGlobalStatus.Text = "✓ " + message + ". Now click 'Auto Setup DB' to initialize.";
                MessageBox.Show(message, "SQL Server Found", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
            else
            {
                lblGlobalStatus.ForeColor = Color.Red;
                lblGlobalStatus.Text = "✗ " + message;
                MessageBox.Show(message, "Auto-Detection Notice", MessageBoxButtons.OK, MessageBoxIcon.Warning);
            }
        }

        private void btnSetupAll_Click(object sender, EventArgs e)
        {
            lblGlobalStatus.ForeColor = Color.DarkSlateBlue;
            lblGlobalStatus.Text = "Configuring database 'StudentDB', all tables and stored procedures...";
            Application.DoEvents();

            if (DbConfig.EnsureDatabaseAndTable(txtGlobalConn.Text.Trim(), out string message))
            {
                lblGlobalStatus.ForeColor = Color.DarkGreen;
                lblGlobalStatus.Text = "✓ " + message;
                MessageBox.Show(message, "Setup Successful", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
            else
            {
                lblGlobalStatus.ForeColor = Color.Red;
                lblGlobalStatus.Text = "✗ " + message;
                MessageBox.Show(message + "\n\nTip: You can also execute Database_Setup.sql in SQL Server Management Studio (SSMS).", "Setup Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        // ==========================================
        // LAUNCHERS FOR EACH QUESTION
        // ==========================================
        private void btnOpenQ1_Click(object sender, EventArgs e) => new InsertStudent().Show();
        private void btnOpenQ2_Click(object sender, EventArgs e) => new DisconnectedDataTable().Show();
        private void btnOpenQ3_Click(object sender, EventArgs e) => new ExecuteScalarCount().Show();
        private void btnOpenQ4_Click(object sender, EventArgs e) => new DisconnectedDataSet().Show();
        private void btnOpenQ5_Click(object sender, EventArgs e) => new InsertRecord().Show();
        private void btnOpenQ6_Click(object sender, EventArgs e) => new DataReaderConnected().Show();

        private void btnOpenQ7_Click(object sender, EventArgs e) => new UpdateRecord().Show();
        private void btnOpenQ8_Click(object sender, EventArgs e) => new DeleteRecord().Show();
        private void btnOpenQ9_Click(object sender, EventArgs e) => new SearchStudent().Show();
        private void btnOpenQ10_Click(object sender, EventArgs e) => new NavigateRecords().Show();
        private void btnOpenQ11_Click(object sender, EventArgs e) => new SqlCommandBuilderDemo().Show();

        private void btnOpenQ12_Click(object sender, EventArgs e) => new FilterComboBoxDataView().Show();
        private void btnOpenQ13_Click(object sender, EventArgs e) => new AggregateExecuteScalar().Show();
        private void btnOpenQ14_Click(object sender, EventArgs e) => new StoredProcedureInsert().Show();
        private void btnOpenQ15_Click(object sender, EventArgs e) => new StoredProcedureOutput().Show();
        private void btnOpenQ16_Click(object sender, EventArgs e) => new LoginAuthentication().Show();

        private void btnOpenQ17_Click(object sender, EventArgs e) => new TransactionCommitRollback().Show();
        private void btnOpenQ18_Click(object sender, EventArgs e) => new MasterDetailDataRelation().Show();
        private void btnOpenQ19_Click(object sender, EventArgs e) => new MultipleResultSetsNextResult().Show();
        private void btnOpenQ20_Click(object sender, EventArgs e) => new ListViewSqlDataReader().Show();
        private void btnOpenQ21_Click(object sender, EventArgs e) => new ExportCsvStreamWriter().Show();
    }
}
