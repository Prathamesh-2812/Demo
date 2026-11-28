namespace WinFormsApp1
{
    partial class AggregateExecuteScalar
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnCalculate;
        private System.Windows.Forms.Label lblMax;
        private System.Windows.Forms.Label lblMin;
        private System.Windows.Forms.Label lblAvg;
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

            this.Text = "Q13: Aggregate Functions (MAX, MIN, AVG) using ExecuteScalar()";
            this.Size = new System.Drawing.Size(680, 610);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q13: Aggregate Marks Analysis using ExecuteScalar()";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Button
            this.btnCalculate = new System.Windows.Forms.Button();
            this.btnCalculate.Text = "Calculate Statistics (ExecuteScalar)";
            this.btnCalculate.Location = new System.Drawing.Point(20, 65);
            this.btnCalculate.Size = new System.Drawing.Size(260, 38);
            this.btnCalculate.BackColor = System.Drawing.Color.DarkOrange;
            this.btnCalculate.ForeColor = System.Drawing.Color.White;
            this.btnCalculate.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnCalculate.Click += new System.EventHandler(this.btnCalculate_Click);

            // Cards
            this.lblMax = new System.Windows.Forms.Label();
            this.lblMax.Text = "Highest Marks: --";
            this.lblMax.Location = new System.Drawing.Point(20, 120);
            this.lblMax.Size = new System.Drawing.Size(590, 45);
            this.lblMax.BackColor = System.Drawing.Color.Honeydew;
            this.lblMax.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblMax.Font = new System.Drawing.Font("Segoe UI", 12F, System.Drawing.FontStyle.Bold);
            this.lblMax.ForeColor = System.Drawing.Color.DarkGreen;
            this.lblMax.TextAlign = System.Drawing.ContentAlignment.MiddleLeft;
            this.lblMax.Padding = new System.Windows.Forms.Padding(10, 0, 0, 0);

            this.lblMin = new System.Windows.Forms.Label();
            this.lblMin.Text = "Lowest Marks: --";
            this.lblMin.Location = new System.Drawing.Point(20, 175);
            this.lblMin.Size = new System.Drawing.Size(590, 45);
            this.lblMin.BackColor = System.Drawing.Color.MistyRose;
            this.lblMin.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblMin.Font = new System.Drawing.Font("Segoe UI", 12F, System.Drawing.FontStyle.Bold);
            this.lblMin.ForeColor = System.Drawing.Color.DarkRed;
            this.lblMin.TextAlign = System.Drawing.ContentAlignment.MiddleLeft;
            this.lblMin.Padding = new System.Windows.Forms.Padding(10, 0, 0, 0);

            this.lblAvg = new System.Windows.Forms.Label();
            this.lblAvg.Text = "Average Marks: --";
            this.lblAvg.Location = new System.Drawing.Point(20, 230);
            this.lblAvg.Size = new System.Drawing.Size(590, 45);
            this.lblAvg.BackColor = System.Drawing.Color.AliceBlue;
            this.lblAvg.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblAvg.Font = new System.Drawing.Font("Segoe UI", 12F, System.Drawing.FontStyle.Bold);
            this.lblAvg.ForeColor = System.Drawing.Color.DarkBlue;
            this.lblAvg.TextAlign = System.Drawing.ContentAlignment.MiddleLeft;
            this.lblAvg.Padding = new System.Windows.Forms.Padding(10, 0, 0, 0);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 295);
            this.lblStatus.Size = new System.Drawing.Size(590, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Student Records (Verify MAX, MIN, AVG Marks with Records):";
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
            this.Controls.Add(this.btnCalculate);
            this.Controls.Add(this.lblMax);
            this.Controls.Add(this.lblMin);
            this.Controls.Add(this.lblAvg);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


