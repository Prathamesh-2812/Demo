namespace WinFormsApp1
{
    partial class InsertRecord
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
            lblTitle = new Label();
            lblRollNo = new Label();
            txtRollNo = new TextBox();
            lblName = new Label();
            txtName = new TextBox();
            lblClass = new Label();
            txtClass = new TextBox();
            lblMarks = new Label();
            txtMarks = new TextBox();
            btnInsert = new Button();
            btnClear = new Button();
            lblStatus = new Label();
            lblGridTitle = new Label();
            dgvStudents = new DataGridView();
            ((System.ComponentModel.ISupportInitialize)dgvStudents).BeginInit();
            SuspendLayout();
            // 
            // lblTitle
            // 
            lblTitle.Font = new Font("Segoe UI", 11F, FontStyle.Bold);
            lblTitle.ForeColor = Color.DarkSlateBlue;
            lblTitle.Location = new Point(20, 25);
            lblTitle.Name = "lblTitle";
            lblTitle.Size = new Size(590, 25);
            lblTitle.TabIndex = 0;
            lblTitle.Text = "Q5: Connect & Insert Student Record (ExecuteNonQuery)";
            // 
            // lblRollNo
            // 
            lblRollNo.Location = new Point(50, 70);
            lblRollNo.Name = "lblRollNo";
            lblRollNo.Size = new Size(120, 22);
            lblRollNo.TabIndex = 1;
            lblRollNo.Text = "Roll Number:";
            // 
            // txtRollNo
            // 
            txtRollNo.Location = new Point(180, 68);
            txtRollNo.Name = "txtRollNo";
            txtRollNo.Size = new Size(250, 29);
            txtRollNo.TabIndex = 2;
            // 
            // lblName
            // 
            lblName.Location = new Point(50, 110);
            lblName.Name = "lblName";
            lblName.Size = new Size(120, 22);
            lblName.TabIndex = 3;
            lblName.Text = "Student Name:";
            // 
            // txtName
            // 
            txtName.Location = new Point(180, 108);
            txtName.Name = "txtName";
            txtName.Size = new Size(250, 29);
            txtName.TabIndex = 4;
            // 
            // lblClass
            // 
            lblClass.Location = new Point(50, 150);
            lblClass.Name = "lblClass";
            lblClass.Size = new Size(120, 22);
            lblClass.TabIndex = 5;
            lblClass.Text = "Class / Course:";
            // 
            // txtClass
            // 
            txtClass.Location = new Point(180, 148);
            txtClass.Name = "txtClass";
            txtClass.Size = new Size(250, 29);
            txtClass.TabIndex = 6;
            // 
            // lblMarks
            // 
            lblMarks.Location = new Point(50, 190);
            lblMarks.Name = "lblMarks";
            lblMarks.Size = new Size(120, 22);
            lblMarks.TabIndex = 7;
            lblMarks.Text = "Marks (%):";
            // 
            // txtMarks
            // 
            txtMarks.Location = new Point(180, 188);
            txtMarks.Name = "txtMarks";
            txtMarks.Size = new Size(250, 29);
            txtMarks.TabIndex = 8;
            // 
            // btnInsert
            // 
            btnInsert.BackColor = Color.DarkGreen;
            btnInsert.Font = new Font("Segoe UI", 9.5F, FontStyle.Bold);
            btnInsert.ForeColor = Color.White;
            btnInsert.Location = new Point(180, 235);
            btnInsert.Name = "btnInsert";
            btnInsert.Size = new Size(250, 38);
            btnInsert.TabIndex = 9;
            btnInsert.Text = "ExecuteNonQuery() -> Insert";
            btnInsert.UseVisualStyleBackColor = false;
            btnInsert.Click += btnInsert_Click;
            // 
            // btnClear
            // 
            btnClear.Location = new Point(440, 235);
            btnClear.Name = "btnClear";
            btnClear.Size = new Size(80, 38);
            btnClear.TabIndex = 10;
            btnClear.Text = "Clear";
            btnClear.Click += btnClear_Click;
            // 
            // lblStatus
            // 
            lblStatus.Font = new Font("Segoe UI", 9.5F, FontStyle.Bold);
            lblStatus.Location = new Point(50, 295);
            lblStatus.Name = "lblStatus";
            lblStatus.Size = new Size(540, 45);
            lblStatus.TabIndex = 11;
            // 
            // lblGridTitle
            // 
            lblGridTitle.Font = new Font("Segoe UI", 9.5F, FontStyle.Bold);
            lblGridTitle.ForeColor = Color.DarkSlateBlue;
            lblGridTitle.Location = new Point(40, 350);
            lblGridTitle.Name = "lblGridTitle";
            lblGridTitle.Size = new Size(600, 22);
            lblGridTitle.TabIndex = 12;
            lblGridTitle.Text = "Live Database Records (Reflects Inserted Records Immediately):";
            // 
            // dgvStudents
            // 
            dgvStudents.AllowUserToAddRows = false;
            dgvStudents.AutoSizeColumnsMode = DataGridViewAutoSizeColumnsMode.Fill;
            dgvStudents.BackgroundColor = Color.White;
            dgvStudents.ColumnHeadersHeight = 29;
            dgvStudents.Location = new Point(40, 375);
            dgvStudents.Name = "dgvStudents";
            dgvStudents.ReadOnly = true;
            dgvStudents.RowHeadersVisible = false;
            dgvStudents.RowHeadersWidth = 51;
            dgvStudents.Size = new Size(600, 175);
            dgvStudents.TabIndex = 13;
            // 
            // InsertRecord
            // 
            ClientSize = new Size(662, 563);
            Controls.Add(lblTitle);
            Controls.Add(lblRollNo);
            Controls.Add(txtRollNo);
            Controls.Add(lblName);
            Controls.Add(txtName);
            Controls.Add(lblClass);
            Controls.Add(txtClass);
            Controls.Add(lblMarks);
            Controls.Add(txtMarks);
            Controls.Add(btnInsert);
            Controls.Add(btnClear);
            Controls.Add(lblStatus);
            Controls.Add(lblGridTitle);
            Controls.Add(dgvStudents);
            Font = new Font("Segoe UI", 9.5F);
            Name = "InsertRecord";
            StartPosition = FormStartPosition.CenterScreen;
            Text = "Q5: Accept Details & Insert using ExecuteNonQuery()";
            Load += InsertRecord_Load;
            ((System.ComponentModel.ISupportInitialize)dgvStudents).EndInit();
            ResumeLayout(false);
            PerformLayout();
        }
    }
}

