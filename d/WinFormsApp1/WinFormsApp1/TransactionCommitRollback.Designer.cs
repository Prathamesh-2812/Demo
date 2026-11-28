namespace WinFormsApp1
{
    partial class TransactionCommitRollback
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnCommitDemo;
        private System.Windows.Forms.Button btnRollbackDemo;
        private System.Windows.Forms.TextBox txtLog;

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

            this.Text = "Q17: Transaction Management using SqlTransaction (Commit & Rollback)";
            this.Size = new System.Drawing.Size(680, 430);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q17: Database Transaction Management (SqlTransaction)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(640, 25);

            // Buttons
            this.btnCommitDemo = new System.Windows.Forms.Button();
            this.btnCommitDemo.Text = "Execute Transaction (Commit Success)";
            this.btnCommitDemo.Location = new System.Drawing.Point(20, 60);
            this.btnCommitDemo.Size = new System.Drawing.Size(280, 38);
            this.btnCommitDemo.BackColor = System.Drawing.Color.SeaGreen;
            this.btnCommitDemo.ForeColor = System.Drawing.Color.White;
            this.btnCommitDemo.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnCommitDemo.Click += new System.EventHandler(this.btnCommitDemo_Click);

            this.btnRollbackDemo = new System.Windows.Forms.Button();
            this.btnRollbackDemo.Text = "Execute Transaction with Error (Rollback Demo)";
            this.btnRollbackDemo.Location = new System.Drawing.Point(320, 60);
            this.btnRollbackDemo.Size = new System.Drawing.Size(340, 38);
            this.btnRollbackDemo.BackColor = System.Drawing.Color.Firebrick;
            this.btnRollbackDemo.ForeColor = System.Drawing.Color.White;
            this.btnRollbackDemo.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnRollbackDemo.Click += new System.EventHandler(this.btnRollbackDemo_Click);

            // Log
            this.txtLog = new System.Windows.Forms.TextBox();
            this.txtLog.Location = new System.Drawing.Point(20, 115);
            this.txtLog.Size = new System.Drawing.Size(640, 240);
            this.txtLog.Multiline = true;
            this.txtLog.ReadOnly = true;
            this.txtLog.ScrollBars = System.Windows.Forms.ScrollBars.Vertical;
            this.txtLog.Font = new System.Drawing.Font("Consolas", 9.5F);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Student Records (Updated only after Commit):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 170);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 195);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnCommitDemo);
            this.Controls.Add(this.btnRollbackDemo);
            this.Controls.Add(this.txtLog);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


