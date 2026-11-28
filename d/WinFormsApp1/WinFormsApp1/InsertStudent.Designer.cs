namespace WinFormsApp1
{
    partial class InsertStudent
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblRollNo;
        private System.Windows.Forms.TextBox txtRollNo;
        private System.Windows.Forms.Label lblName;
        private System.Windows.Forms.TextBox txtName;
        private System.Windows.Forms.Label lblClass;
        private System.Windows.Forms.TextBox txtClass;
        private System.Windows.Forms.Label lblMarks;
        private System.Windows.Forms.TextBox txtMarks;

        private System.Windows.Forms.Button btnInsert;
        private System.Windows.Forms.Button btnClear;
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

            this.Text = "Q1: Insert Student Record using ExecuteNonQuery()";
            this.Size = new System.Drawing.Size(680, 610);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q1: Accept Student Details & Insert (ExecuteNonQuery)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Inputs
            this.lblRollNo = new System.Windows.Forms.Label();
            this.lblRollNo.Text = "Roll Number:";
            this.lblRollNo.Location = new System.Drawing.Point(50, 70);
            this.lblRollNo.Size = new System.Drawing.Size(120, 22);

            this.txtRollNo = new System.Windows.Forms.TextBox();
            this.txtRollNo.Location = new System.Drawing.Point(180, 68);
            this.txtRollNo.Size = new System.Drawing.Size(250, 24);

            this.lblName = new System.Windows.Forms.Label();
            this.lblName.Text = "Student Name:";
            this.lblName.Location = new System.Drawing.Point(50, 110);
            this.lblName.Size = new System.Drawing.Size(120, 22);

            this.txtName = new System.Windows.Forms.TextBox();
            this.txtName.Location = new System.Drawing.Point(180, 108);
            this.txtName.Size = new System.Drawing.Size(250, 24);

            this.lblClass = new System.Windows.Forms.Label();
            this.lblClass.Text = "Class / Course:";
            this.lblClass.Location = new System.Drawing.Point(50, 150);
            this.lblClass.Size = new System.Drawing.Size(120, 22);

            this.txtClass = new System.Windows.Forms.TextBox();
            this.txtClass.Location = new System.Drawing.Point(180, 148);
            this.txtClass.Size = new System.Drawing.Size(250, 24);

            this.lblMarks = new System.Windows.Forms.Label();
            this.lblMarks.Text = "Marks (%):";
            this.lblMarks.Location = new System.Drawing.Point(50, 190);
            this.lblMarks.Size = new System.Drawing.Size(120, 22);

            this.txtMarks = new System.Windows.Forms.TextBox();
            this.txtMarks.Location = new System.Drawing.Point(180, 188);
            this.txtMarks.Size = new System.Drawing.Size(250, 24);

            // Buttons
            this.btnInsert = new System.Windows.Forms.Button();
            this.btnInsert.Text = "Insert Record (ExecuteNonQuery)";
            this.btnInsert.Location = new System.Drawing.Point(180, 235);
            this.btnInsert.Size = new System.Drawing.Size(250, 38);
            this.btnInsert.BackColor = System.Drawing.Color.ForestGreen;
            this.btnInsert.ForeColor = System.Drawing.Color.White;
            this.btnInsert.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnInsert.Click += new System.EventHandler(this.btnInsert_Click);

            this.btnClear = new System.Windows.Forms.Button();
            this.btnClear.Text = "Clear";
            this.btnClear.Location = new System.Drawing.Point(440, 235);
            this.btnClear.Size = new System.Drawing.Size(80, 38);
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(50, 295);
            this.lblStatus.Size = new System.Drawing.Size(540, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Database Records (Reflects Inserted Records Immediately):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 350);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 375);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.lblRollNo);
            this.Controls.Add(this.txtRollNo);
            this.Controls.Add(this.lblName);
            this.Controls.Add(this.txtName);
            this.Controls.Add(this.lblClass);
            this.Controls.Add(this.txtClass);
            this.Controls.Add(this.lblMarks);
            this.Controls.Add(this.txtMarks);
            this.Controls.Add(this.btnInsert);
            this.Controls.Add(this.btnClear);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}

