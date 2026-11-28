namespace WinFormsApp1
{
    partial class ListViewSqlDataReader
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnLoadListView;
        private System.Windows.Forms.ListView lvStudents;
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

            this.Text = "Q20: Display Records in ListView Control using SqlDataReader";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q20: Populate ListView in Details View using SqlDataReader";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Button
            this.btnLoadListView = new System.Windows.Forms.Button();
            this.btnLoadListView.Text = "Populate ListView (Details View)";
            this.btnLoadListView.Location = new System.Drawing.Point(20, 55);
            this.btnLoadListView.Size = new System.Drawing.Size(260, 35);
            this.btnLoadListView.BackColor = System.Drawing.Color.Teal;
            this.btnLoadListView.ForeColor = System.Drawing.Color.White;
            this.btnLoadListView.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnLoadListView.Click += new System.EventHandler(this.btnLoadListView_Click);

            // ListView
            this.lvStudents = new System.Windows.Forms.ListView();
            this.lvStudents.Location = new System.Drawing.Point(20, 105);
            this.lvStudents.Size = new System.Drawing.Size(690, 270);
            this.lvStudents.View = System.Windows.Forms.View.Details;
            this.lvStudents.FullRowSelect = true;
            this.lvStudents.GridLines = true;

            // Columns
            this.lvStudents.Columns.Add("Roll No", 100);
            this.lvStudents.Columns.Add("Student Name", 230);
            this.lvStudents.Columns.Add("Class", 160);
            this.lvStudents.Columns.Add("Marks (%)", 140);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 390);
            this.lblStatus.Size = new System.Drawing.Size(690, 30);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkGreen;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnLoadListView);
            this.Controls.Add(this.lvStudents);
            this.Controls.Add(this.lblStatus);
        }
    }
}


