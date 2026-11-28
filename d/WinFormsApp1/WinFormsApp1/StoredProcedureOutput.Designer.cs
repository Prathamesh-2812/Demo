namespace WinFormsApp1
{
    partial class StoredProcedureOutput
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblClass;
        private System.Windows.Forms.TextBox txtClass;
        private System.Windows.Forms.Button btnExecute;
        private System.Windows.Forms.Label lblResult;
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

            this.Text = "Q15: Stored Procedure with OUTPUT Parameter";
            this.Size = new System.Drawing.Size(680, 560);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q15: Retrieve Total Students via Stored Procedure OUTPUT Parameter";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Inputs
            this.lblClass = new System.Windows.Forms.Label();
            this.lblClass.Text = "Enter Class (e.g. TYBCS, TYBCA):";
            this.lblClass.Location = new System.Drawing.Point(50, 70);
            this.lblClass.Size = new System.Drawing.Size(200, 22);

            this.txtClass = new System.Windows.Forms.TextBox();
            this.txtClass.Text = "TYBCS";
            this.txtClass.Location = new System.Drawing.Point(260, 68);
            this.txtClass.Size = new System.Drawing.Size(150, 24);

            this.btnExecute = new System.Windows.Forms.Button();
            this.btnExecute.Text = "Get Student Count (OUTPUT Param)";
            this.btnExecute.Location = new System.Drawing.Point(50, 115);
            this.btnExecute.Size = new System.Drawing.Size(360, 35);
            this.btnExecute.BackColor = System.Drawing.Color.DarkSlateBlue;
            this.btnExecute.ForeColor = System.Drawing.Color.White;
            this.btnExecute.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnExecute.Click += new System.EventHandler(this.btnExecute_Click);

            // Result
            this.lblResult = new System.Windows.Forms.Label();
            this.lblResult.Text = "OUTPUT Count: --";
            this.lblResult.Location = new System.Drawing.Point(50, 170);
            this.lblResult.Size = new System.Drawing.Size(530, 60);
            this.lblResult.BackColor = System.Drawing.Color.FloralWhite;
            this.lblResult.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblResult.Font = new System.Drawing.Font("Segoe UI", 16F, System.Drawing.FontStyle.Bold);
            this.lblResult.ForeColor = System.Drawing.Color.DarkGreen;
            this.lblResult.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(50, 245);
            this.lblStatus.Size = new System.Drawing.Size(530, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Student Records (Verify Count of Selected Class):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 300);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 325);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.lblClass);
            this.Controls.Add(this.txtClass);
            this.Controls.Add(this.btnExecute);
            this.Controls.Add(this.lblResult);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


