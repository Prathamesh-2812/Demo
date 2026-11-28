namespace WinFormsApp1
{
    partial class DisconnectedDataTable
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnRetrieve;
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

            this.Text = "Q2: Disconnected Architecture using SqlDataAdapter & DataTable";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q2: Retrieve Records using SqlDataAdapter & DataTable (Disconnected)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Button
            this.btnRetrieve = new System.Windows.Forms.Button();
            this.btnRetrieve.Text = "Retrieve Student Records (Fill DataTable)";
            this.btnRetrieve.Location = new System.Drawing.Point(20, 55);
            this.btnRetrieve.Size = new System.Drawing.Size(300, 35);
            this.btnRetrieve.BackColor = System.Drawing.Color.DodgerBlue;
            this.btnRetrieve.ForeColor = System.Drawing.Color.White;
            this.btnRetrieve.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnRetrieve.Click += new System.EventHandler(this.btnRetrieve_Click);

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
            this.lblNote.Text = "Demonstration of Disconnected Architecture:\n" +
                "1. SqlDataAdapter executes query via adapter.Fill(dt).\n" +
                "2. It automatically opens the connection, loads data into in-memory DataTable, and immediately closes connection.\n" +
                "3. The connection remains CLOSED while the user views and browses data in DataGridView.";
            this.lblNote.Location = new System.Drawing.Point(20, 350);
            this.lblNote.Size = new System.Drawing.Size(690, 70);
            this.lblNote.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblNote.BackColor = System.Drawing.Color.FromArgb(245, 248, 252);
            this.lblNote.Padding = new System.Windows.Forms.Padding(6);
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnRetrieve);
            this.Controls.Add(this.lblStatus);
            this.Controls.Add(this.dgvStudents);
            this.Controls.Add(this.lblNote);
        }
    }
}

