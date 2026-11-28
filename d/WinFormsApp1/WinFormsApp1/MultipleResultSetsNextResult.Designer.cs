namespace WinFormsApp1
{
    partial class MultipleResultSetsNextResult
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnExecuteBatch;

        private System.Windows.Forms.Label lblSet1;
        private System.Windows.Forms.ListBox lstSet1;

        private System.Windows.Forms.Label lblSet2;
        private System.Windows.Forms.ListBox lstSet2;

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

            this.Text = "Q19: Multiple Result Sets using SqlDataReader.NextResult()";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q19: Read Multiple Result Sets in Single Command (reader.NextResult)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Button
            this.btnExecuteBatch = new System.Windows.Forms.Button();
            this.btnExecuteBatch.Text = "Execute SQL Batch & Read Multiple Result Sets";
            this.btnExecuteBatch.Location = new System.Drawing.Point(20, 55);
            this.btnExecuteBatch.Size = new System.Drawing.Size(350, 35);
            this.btnExecuteBatch.BackColor = System.Drawing.Color.Purple;
            this.btnExecuteBatch.ForeColor = System.Drawing.Color.White;
            this.btnExecuteBatch.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnExecuteBatch.Click += new System.EventHandler(this.btnExecuteBatch_Click);

            // Result Set 1
            this.lblSet1 = new System.Windows.Forms.Label();
            this.lblSet1.Text = "Result Set 1: Department Records";
            this.lblSet1.Location = new System.Drawing.Point(20, 100);
            this.lblSet1.Size = new System.Drawing.Size(330, 20);
            this.lblSet1.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);

            this.lstSet1 = new System.Windows.Forms.ListBox();
            this.lstSet1.Location = new System.Drawing.Point(20, 125);
            this.lstSet1.Size = new System.Drawing.Size(330, 230);
            this.lstSet1.Font = new System.Drawing.Font("Consolas", 9.5F);

            // Result Set 2
            this.lblSet2 = new System.Windows.Forms.Label();
            this.lblSet2.Text = "Result Set 2: Student Records";
            this.lblSet2.Location = new System.Drawing.Point(375, 100);
            this.lblSet2.Size = new System.Drawing.Size(335, 20);
            this.lblSet2.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);

            this.lstSet2 = new System.Windows.Forms.ListBox();
            this.lstSet2.Location = new System.Drawing.Point(375, 125);
            this.lstSet2.Size = new System.Drawing.Size(335, 230);
            this.lstSet2.Font = new System.Drawing.Font("Consolas", 9.5F);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 375);
            this.lblStatus.Size = new System.Drawing.Size(690, 40);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkGreen;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnExecuteBatch);
            this.Controls.Add(this.lblSet1);
            this.Controls.Add(this.lstSet1);
            this.Controls.Add(this.lblSet2);
            this.Controls.Add(this.lstSet2);
            this.Controls.Add(this.lblStatus);
        }
    }
}

