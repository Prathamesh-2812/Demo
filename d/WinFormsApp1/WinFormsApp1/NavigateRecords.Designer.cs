namespace WinFormsApp1
{
    partial class NavigateRecords
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnLoad;

        private System.Windows.Forms.Label lblRollNo;
        private System.Windows.Forms.TextBox txtRollNo;
        private System.Windows.Forms.Label lblName;
        private System.Windows.Forms.TextBox txtName;
        private System.Windows.Forms.Label lblClass;
        private System.Windows.Forms.TextBox txtClass;
        private System.Windows.Forms.Label lblMarks;
        private System.Windows.Forms.TextBox txtMarks;

        private System.Windows.Forms.Button btnFirst;
        private System.Windows.Forms.Button btnPrev;
        private System.Windows.Forms.Button btnNext;
        private System.Windows.Forms.Button btnLast;

        private System.Windows.Forms.Label lblPosition;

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

            this.Text = "Q10: Navigate Records (First, Previous, Next, Last)";
            this.Size = new System.Drawing.Size(680, 650);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q10: Record Navigation in Disconnected Architecture (DataTable.Rows)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            this.btnLoad = new System.Windows.Forms.Button();
            this.btnLoad.Text = "Load Student Records";
            this.btnLoad.Location = new System.Drawing.Point(50, 60);
            this.btnLoad.Size = new System.Drawing.Size(180, 32);
            this.btnLoad.BackColor = System.Drawing.Color.DodgerBlue;
            this.btnLoad.ForeColor = System.Drawing.Color.White;
            this.btnLoad.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Bold);
            this.btnLoad.Click += new System.EventHandler(this.btnLoad_Click);

            // Fields
            this.lblRollNo = new System.Windows.Forms.Label();
            this.lblRollNo.Text = "Roll No:";
            this.lblRollNo.Location = new System.Drawing.Point(50, 110);
            this.lblRollNo.Size = new System.Drawing.Size(100, 22);

            this.txtRollNo = new System.Windows.Forms.TextBox();
            this.txtRollNo.Location = new System.Drawing.Point(160, 108);
            this.txtRollNo.Size = new System.Drawing.Size(250, 24);
            this.txtRollNo.ReadOnly = true;

            this.lblName = new System.Windows.Forms.Label();
            this.lblName.Text = "Name:";
            this.lblName.Location = new System.Drawing.Point(50, 150);
            this.lblName.Size = new System.Drawing.Size(100, 22);

            this.txtName = new System.Windows.Forms.TextBox();
            this.txtName.Location = new System.Drawing.Point(160, 148);
            this.txtName.Size = new System.Drawing.Size(250, 24);
            this.txtName.ReadOnly = true;

            this.lblClass = new System.Windows.Forms.Label();
            this.lblClass.Text = "Class:";
            this.lblClass.Location = new System.Drawing.Point(50, 190);
            this.lblClass.Size = new System.Drawing.Size(100, 22);

            this.txtClass = new System.Windows.Forms.TextBox();
            this.txtClass.Location = new System.Drawing.Point(160, 188);
            this.txtClass.Size = new System.Drawing.Size(250, 24);
            this.txtClass.ReadOnly = true;

            this.lblMarks = new System.Windows.Forms.Label();
            this.lblMarks.Text = "Marks (%):";
            this.lblMarks.Location = new System.Drawing.Point(50, 230);
            this.lblMarks.Size = new System.Drawing.Size(100, 22);

            this.txtMarks = new System.Windows.Forms.TextBox();
            this.txtMarks.Location = new System.Drawing.Point(160, 228);
            this.txtMarks.Size = new System.Drawing.Size(250, 24);
            this.txtMarks.ReadOnly = true;

            // Nav Buttons
            this.btnFirst = new System.Windows.Forms.Button();
            this.btnFirst.Text = "|< First";
            this.btnFirst.Location = new System.Drawing.Point(50, 280);
            this.btnFirst.Size = new System.Drawing.Size(90, 35);
            this.btnFirst.Click += new System.EventHandler(this.btnFirst_Click);

            this.btnPrev = new System.Windows.Forms.Button();
            this.btnPrev.Text = "< Previous";
            this.btnPrev.Location = new System.Drawing.Point(150, 280);
            this.btnPrev.Size = new System.Drawing.Size(90, 35);
            this.btnPrev.Click += new System.EventHandler(this.btnPrev_Click);

            this.btnNext = new System.Windows.Forms.Button();
            this.btnNext.Text = "Next >";
            this.btnNext.Location = new System.Drawing.Point(250, 280);
            this.btnNext.Size = new System.Drawing.Size(90, 35);
            this.btnNext.Click += new System.EventHandler(this.btnNext_Click);

            this.btnLast = new System.Windows.Forms.Button();
            this.btnLast.Text = "Last >|";
            this.btnLast.Location = new System.Drawing.Point(350, 280);
            this.btnLast.Size = new System.Drawing.Size(90, 35);
            this.btnLast.Click += new System.EventHandler(this.btnLast_Click);

            this.lblPosition = new System.Windows.Forms.Label();
            this.lblPosition.Text = "Record: 0 / 0";
            this.lblPosition.Location = new System.Drawing.Point(50, 335);
            this.lblPosition.Size = new System.Drawing.Size(500, 30);
            this.lblPosition.Font = new System.Drawing.Font("Segoe UI", 10F, System.Drawing.FontStyle.Bold);
            this.lblPosition.ForeColor = System.Drawing.Color.DarkGreen;
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Student Records (Active record highlighted as you navigate):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 390);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 415);
            this.dgvStudents.Size = new System.Drawing.Size(600, 175);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.BackgroundColor = System.Drawing.Color.White;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;
            this.dgvStudents.RowHeadersVisible = false;
            this.dgvStudents.AllowUserToAddRows = false;


            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnLoad);
            this.Controls.Add(this.lblRollNo);
            this.Controls.Add(this.txtRollNo);
            this.Controls.Add(this.lblName);
            this.Controls.Add(this.txtName);
            this.Controls.Add(this.lblClass);
            this.Controls.Add(this.txtClass);
            this.Controls.Add(this.lblMarks);
            this.Controls.Add(this.txtMarks);
            this.Controls.Add(this.btnFirst);
            this.Controls.Add(this.btnPrev);
            this.Controls.Add(this.btnNext);
            this.Controls.Add(this.btnLast);
            this.Controls.Add(this.lblPosition);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


