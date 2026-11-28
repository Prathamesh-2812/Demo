namespace WinFormsApp1
{
    partial class ExecuteScalarCount
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnCount;
        private System.Windows.Forms.Label lblResult;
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

            this.Text = "Q3: Retrieve Total Records using ExecuteScalar()";
            this.Size = new System.Drawing.Size(680, 560);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q3: Retrieve Total Student Records using ExecuteScalar()";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Count Button
            this.btnCount = new System.Windows.Forms.Button();
            this.btnCount.Text = "Get Total Student Count (ExecuteScalar)";
            this.btnCount.Location = new System.Drawing.Point(20, 65);
            this.btnCount.Size = new System.Drawing.Size(300, 40);
            this.btnCount.BackColor = System.Drawing.Color.DarkOrange;
            this.btnCount.ForeColor = System.Drawing.Color.White;
            this.btnCount.Font = new System.Drawing.Font("Segoe UI", 10F, System.Drawing.FontStyle.Bold);
            this.btnCount.Click += new System.EventHandler(this.btnCount_Click);

            // Result Display
            this.lblResult = new System.Windows.Forms.Label();
            this.lblResult.Text = "Total Students: --";
            this.lblResult.Location = new System.Drawing.Point(20, 120);
            this.lblResult.Size = new System.Drawing.Size(590, 80);
            this.lblResult.BackColor = System.Drawing.Color.FloralWhite;
            this.lblResult.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblResult.Font = new System.Drawing.Font("Segoe UI", 20F, System.Drawing.FontStyle.Bold);
            this.lblResult.ForeColor = System.Drawing.Color.DarkGreen;
            this.lblResult.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 210);
            this.lblStatus.Size = new System.Drawing.Size(590, 25);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);

            // Note
            this.lblNote = new System.Windows.Forms.Label();
            this.lblNote.Text = "Concept of ExecuteScalar():\n" +
                "• Executes the SQL statement and returns the first column of the first row (scalar object).\n" +
                "• Query: SELECT COUNT(*) FROM Student\n" +
                "• Result is cast to int using: Convert.ToInt32(cmd.ExecuteScalar());\n" +
                "• Most efficient method for aggregate queries (COUNT, SUM, AVG, MAX, MIN).";
            this.lblNote.Location = new System.Drawing.Point(20, 245);
            this.lblNote.Size = new System.Drawing.Size(590, 95);
            this.lblNote.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblNote.BackColor = System.Drawing.Color.FromArgb(245, 248, 252);
            this.lblNote.Padding = new System.Windows.Forms.Padding(8);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Student Records (Verify Total Count with Table Records):";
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
            this.Controls.Add(this.btnCount);
            this.Controls.Add(this.lblResult);
            this.Controls.Add(this.lblStatus);
            this.Controls.Add(this.lblNote);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}

