namespace WinFormsApp1
{
    partial class DisconnectedDataSet
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnRetrieveDataSet;
        private System.Windows.Forms.DataGridView dgvStudents;
        private System.Windows.Forms.Label lblStatus;
        private System.Windows.Forms.Label lblNote;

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

            this.Text = "Q4: Disconnected Architecture using SqlDataAdapter & DataSet";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q4: Retrieve Records using SqlDataAdapter & DataSet (Disconnected)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Button
            this.btnRetrieveDataSet = new System.Windows.Forms.Button();
            this.btnRetrieveDataSet.Text = "Retrieve Student Records (Fill DataSet)";
            this.btnRetrieveDataSet.Location = new System.Drawing.Point(20, 55);
            this.btnRetrieveDataSet.Size = new System.Drawing.Size(300, 35);
            this.btnRetrieveDataSet.BackColor = System.Drawing.Color.SteelBlue;
            this.btnRetrieveDataSet.ForeColor = System.Drawing.Color.White;
            this.btnRetrieveDataSet.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnRetrieveDataSet.Click += new System.EventHandler(this.btnRetrieveDataSet_Click);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(335, 62);
            this.lblStatus.Size = new System.Drawing.Size(375, 25);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(20, 105);
            this.dgvStudents.Size = new System.Drawing.Size(690, 230);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Note
            this.lblNote = new System.Windows.Forms.Label();
            this.lblNote.Text = "Why use DataSet in Disconnected Architecture?\n" +
                "• A DataSet is an in-memory database that can contain multiple DataTable objects, relations, and constraints.\n" +
                "• Syntax: adapter.Fill(ds, \"Students\");\n" +
                "• Binding: dgvStudents.DataSource = ds.Tables[\"Students\"];\n" +
                "• The physical database connection is closed immediately after Fill() finishes.";
            this.lblNote.Location = new System.Drawing.Point(20, 350);
            this.lblNote.Size = new System.Drawing.Size(690, 75);
            this.lblNote.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblNote.BackColor = System.Drawing.Color.FromArgb(245, 248, 252);
            this.lblNote.Padding = new System.Windows.Forms.Padding(6);
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnRetrieveDataSet);
            this.Controls.Add(this.lblStatus);
            this.Controls.Add(this.dgvStudents);
            this.Controls.Add(this.lblNote);
        }
    }
}

