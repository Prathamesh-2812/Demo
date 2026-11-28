namespace WinFormsApp1
{
    partial class DeleteRecord
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblRollNo;
        private System.Windows.Forms.TextBox txtRollNo;
        private System.Windows.Forms.Button btnDelete;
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

            this.Text = "Q8: Delete Student Record using ExecuteNonQuery()";
            this.Size = new System.Drawing.Size(680, 505);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q8: Delete Student by Roll Number (ExecuteNonQuery)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.Firebrick;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Inputs
            this.lblRollNo = new System.Windows.Forms.Label();
            this.lblRollNo.Text = "Enter Roll No to Delete:";
            this.lblRollNo.Location = new System.Drawing.Point(50, 80);
            this.lblRollNo.Size = new System.Drawing.Size(160, 22);

            this.txtRollNo = new System.Windows.Forms.TextBox();
            this.txtRollNo.Location = new System.Drawing.Point(220, 78);
            this.txtRollNo.Size = new System.Drawing.Size(220, 24);

            // Button
            this.btnDelete = new System.Windows.Forms.Button();
            this.btnDelete.Text = "Delete Student Record";
            this.btnDelete.Location = new System.Drawing.Point(220, 125);
            this.btnDelete.Size = new System.Drawing.Size(220, 38);
            this.btnDelete.BackColor = System.Drawing.Color.Crimson;
            this.btnDelete.ForeColor = System.Drawing.Color.White;
            this.btnDelete.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnDelete.Click += new System.EventHandler(this.btnDelete_Click);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(50, 190);
            this.lblStatus.Size = new System.Drawing.Size(540, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Database Records (Click row to select Roll No to Delete):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 245);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 270);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;
            this.dgvStudents.CellClick += new System.Windows.Forms.DataGridViewCellEventHandler(this.dgvStudents_CellClick);


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.lblRollNo);
            this.Controls.Add(this.txtRollNo);
            this.Controls.Add(this.btnDelete);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


