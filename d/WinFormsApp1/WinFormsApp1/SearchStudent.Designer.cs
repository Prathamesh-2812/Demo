namespace WinFormsApp1
{
    partial class SearchStudent
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblSearchRoll;
        private System.Windows.Forms.TextBox txtSearchRoll;
        private System.Windows.Forms.Button btnSearch;

        private System.Windows.Forms.Label lblName;
        private System.Windows.Forms.TextBox txtName;
        private System.Windows.Forms.Label lblClass;
        private System.Windows.Forms.TextBox txtClass;
        private System.Windows.Forms.Label lblMarks;
        private System.Windows.Forms.TextBox txtMarks;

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

            this.Text = "Q9: Search Student Record using SqlDataReader";
            this.Size = new System.Drawing.Size(680, 565);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q9: Search Student by Roll No (SqlDataReader - Connected)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Search Bar
            this.lblSearchRoll = new System.Windows.Forms.Label();
            this.lblSearchRoll.Text = "Enter Roll No:";
            this.lblSearchRoll.Location = new System.Drawing.Point(50, 70);
            this.lblSearchRoll.Size = new System.Drawing.Size(110, 22);

            this.txtSearchRoll = new System.Windows.Forms.TextBox();
            this.txtSearchRoll.Location = new System.Drawing.Point(170, 68);
            this.txtSearchRoll.Size = new System.Drawing.Size(160, 24);

            this.btnSearch = new System.Windows.Forms.Button();
            this.btnSearch.Text = "Search Student";
            this.btnSearch.Location = new System.Drawing.Point(340, 65);
            this.btnSearch.Size = new System.Drawing.Size(130, 30);
            this.btnSearch.BackColor = System.Drawing.Color.MediumSeaGreen;
            this.btnSearch.ForeColor = System.Drawing.Color.White;
            this.btnSearch.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Bold);
            this.btnSearch.Click += new System.EventHandler(this.btnSearch_Click);

            // Details Display
            this.lblName = new System.Windows.Forms.Label();
            this.lblName.Text = "Student Name:";
            this.lblName.Location = new System.Drawing.Point(50, 120);
            this.lblName.Size = new System.Drawing.Size(110, 22);

            this.txtName = new System.Windows.Forms.TextBox();
            this.txtName.Location = new System.Drawing.Point(170, 118);
            this.txtName.Size = new System.Drawing.Size(300, 24);
            this.txtName.ReadOnly = true;

            this.lblClass = new System.Windows.Forms.Label();
            this.lblClass.Text = "Class / Course:";
            this.lblClass.Location = new System.Drawing.Point(50, 160);
            this.lblClass.Size = new System.Drawing.Size(110, 22);

            this.txtClass = new System.Windows.Forms.TextBox();
            this.txtClass.Location = new System.Drawing.Point(170, 158);
            this.txtClass.Size = new System.Drawing.Size(300, 24);
            this.txtClass.ReadOnly = true;

            this.lblMarks = new System.Windows.Forms.Label();
            this.lblMarks.Text = "Marks (%):";
            this.lblMarks.Location = new System.Drawing.Point(50, 200);
            this.lblMarks.Size = new System.Drawing.Size(110, 22);

            this.txtMarks = new System.Windows.Forms.TextBox();
            this.txtMarks.Location = new System.Drawing.Point(170, 198);
            this.txtMarks.Size = new System.Drawing.Size(300, 24);
            this.txtMarks.ReadOnly = true;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(50, 250);
            this.lblStatus.Size = new System.Drawing.Size(540, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Database Records (Click row to view details):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 305);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 330);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;
            this.dgvStudents.CellClick += new System.Windows.Forms.DataGridViewCellEventHandler(this.dgvStudents_CellClick);


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.lblSearchRoll);
            this.Controls.Add(this.txtSearchRoll);
            this.Controls.Add(this.btnSearch);
            this.Controls.Add(this.lblName);
            this.Controls.Add(this.txtName);
            this.Controls.Add(this.lblClass);
            this.Controls.Add(this.txtClass);
            this.Controls.Add(this.lblMarks);
            this.Controls.Add(this.txtMarks);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


