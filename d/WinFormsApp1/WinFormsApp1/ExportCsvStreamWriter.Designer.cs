namespace WinFormsApp1
{
    partial class ExportCsvStreamWriter
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnLoadGrid;
        private System.Windows.Forms.Button btnExportCsv;
        private System.Windows.Forms.DataGridView dgvStudents;
        private System.Windows.Forms.Label lblStatus;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        private void InitializeComponent()
        {
            this.components = new System.ComponentModel.Container();

            this.Text = "Q21: Export DataGridView Data to CSV using StreamWriter";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q21: Export DataGridView Data to Comma-Separated CSV (StreamWriter)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Buttons
            this.btnLoadGrid = new System.Windows.Forms.Button();
            this.btnLoadGrid.Text = "Load Students into Grid";
            this.btnLoadGrid.Location = new System.Drawing.Point(20, 55);
            this.btnLoadGrid.Size = new System.Drawing.Size(200, 35);
            this.btnLoadGrid.BackColor = System.Drawing.Color.DodgerBlue;
            this.btnLoadGrid.ForeColor = System.Drawing.Color.White;
            this.btnLoadGrid.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnLoadGrid.Click += new System.EventHandler(this.btnLoadGrid_Click);

            this.btnExportCsv = new System.Windows.Forms.Button();
            this.btnExportCsv.Text = "Export to CSV File (StreamWriter)";
            this.btnExportCsv.Location = new System.Drawing.Point(235, 55);
            this.btnExportCsv.Size = new System.Drawing.Size(260, 35);
            this.btnExportCsv.BackColor = System.Drawing.Color.ForestGreen;
            this.btnExportCsv.ForeColor = System.Drawing.Color.White;
            this.btnExportCsv.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnExportCsv.Click += new System.EventHandler(this.btnExportCsv_Click);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(20, 105);
            this.dgvStudents.Size = new System.Drawing.Size(690, 270);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 390);
            this.lblStatus.Size = new System.Drawing.Size(690, 40);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkGreen;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnLoadGrid);
            this.Controls.Add(this.btnExportCsv);
            this.Controls.Add(this.dgvStudents);
            this.Controls.Add(this.lblStatus);
        }
    }
}


