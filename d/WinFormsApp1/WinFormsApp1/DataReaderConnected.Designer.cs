namespace WinFormsApp1
{
    partial class DataReaderConnected
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnRead;
        private System.Windows.Forms.ListBox lstRecords;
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

            this.Text = "Q6: Connected Architecture using SqlDataReader";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q6: Read Student Records Sequentially using SqlDataReader (Connected)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Button
            this.btnRead = new System.Windows.Forms.Button();
            this.btnRead.Text = "Read Sequentially (SqlDataReader)";
            this.btnRead.Location = new System.Drawing.Point(20, 55);
            this.btnRead.Size = new System.Drawing.Size(300, 35);
            this.btnRead.BackColor = System.Drawing.Color.Purple;
            this.btnRead.ForeColor = System.Drawing.Color.White;
            this.btnRead.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnRead.Click += new System.EventHandler(this.btnRead_Click);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(335, 62);
            this.lblStatus.Size = new System.Drawing.Size(375, 25);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);

            // ListBox
            this.lstRecords = new System.Windows.Forms.ListBox();
            this.lstRecords.Location = new System.Drawing.Point(20, 105);
            this.lstRecords.Size = new System.Drawing.Size(690, 230);
            this.lstRecords.Font = new System.Drawing.Font("Consolas", 10F);

            // Note
            this.lblNote = new System.Windows.Forms.Label();
            this.lblNote.Text = "Demonstration of Connected Architecture:\n" +
                "1. SqlDataReader provides a fast, forward-only, read-only stream directly from SQL Server.\n" +
                "2. The live SqlConnection MUST remain OPEN while executing: while (reader.Read()) { ... }\n" +
                "3. Connection cannot be closed until all rows have been read or reader.Close() is called.\n" +
                "4. Very low memory consumption as rows are processed one by one without caching the whole table.";
            this.lblNote.Location = new System.Drawing.Point(20, 350);
            this.lblNote.Size = new System.Drawing.Size(690, 75);
            this.lblNote.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lblNote.BackColor = System.Drawing.Color.FromArgb(245, 248, 252);
            this.lblNote.Padding = new System.Windows.Forms.Padding(6);
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnRead);
            this.Controls.Add(this.lblStatus);
            this.Controls.Add(this.lstRecords);
            this.Controls.Add(this.lblNote);
        }
    }
}

