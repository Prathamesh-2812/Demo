namespace WinFormsApp1
{
    partial class UpdateRecord
    {
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.Label lblGridTitle;
        private System.Windows.Forms.DataGridView dgvStudents;


        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblRollNo;
        private System.Windows.Forms.TextBox txtRollNo;
        private System.Windows.Forms.Label lblClass;
        private System.Windows.Forms.TextBox txtClass;
        private System.Windows.Forms.Label lblMarks;
        private System.Windows.Forms.TextBox txtMarks;

        private System.Windows.Forms.Button btnUpdate;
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

            this.Text = "Q7: Update Student Details using ExecuteNonQuery()";
            this.Size = new System.Drawing.Size(680, 570);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q7: Update Student Class & Marks by Roll No (ExecuteNonQuery)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 25);
            this.lblTitle.Size = new System.Drawing.Size(590, 25);

            // Inputs
            this.lblRollNo = new System.Windows.Forms.Label();
            this.lblRollNo.Text = "Target Roll No:";
            this.lblRollNo.Location = new System.Drawing.Point(50, 70);
            this.lblRollNo.Size = new System.Drawing.Size(130, 22);

            this.txtRollNo = new System.Windows.Forms.TextBox();
            this.txtRollNo.Location = new System.Drawing.Point(190, 68);
            this.txtRollNo.Size = new System.Drawing.Size(250, 24);

            this.lblClass = new System.Windows.Forms.Label();
            this.lblClass.Text = "New Class:";
            this.lblClass.Location = new System.Drawing.Point(50, 110);
            this.lblClass.Size = new System.Drawing.Size(130, 22);

            this.txtClass = new System.Windows.Forms.TextBox();
            this.txtClass.Location = new System.Drawing.Point(190, 108);
            this.txtClass.Size = new System.Drawing.Size(250, 24);

            this.lblMarks = new System.Windows.Forms.Label();
            this.lblMarks.Text = "New Marks (%):";
            this.lblMarks.Location = new System.Drawing.Point(50, 150);
            this.lblMarks.Size = new System.Drawing.Size(130, 22);

            this.txtMarks = new System.Windows.Forms.TextBox();
            this.txtMarks.Location = new System.Drawing.Point(190, 148);
            this.txtMarks.Size = new System.Drawing.Size(250, 24);

            // Button
            this.btnUpdate = new System.Windows.Forms.Button();
            this.btnUpdate.Text = "Update Record (ExecuteNonQuery)";
            this.btnUpdate.Location = new System.Drawing.Point(190, 195);
            this.btnUpdate.Size = new System.Drawing.Size(250, 38);
            this.btnUpdate.BackColor = System.Drawing.Color.SteelBlue;
            this.btnUpdate.ForeColor = System.Drawing.Color.White;
            this.btnUpdate.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnUpdate.Click += new System.EventHandler(this.btnUpdate_Click);

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(50, 255);
            this.lblStatus.Size = new System.Drawing.Size(540, 45);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            // Grid Title
            this.lblGridTitle = new System.Windows.Forms.Label();
            this.lblGridTitle.Text = "Live Database Records (Click row to select & edit Class / Marks):";
            this.lblGridTitle.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblGridTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblGridTitle.Location = new System.Drawing.Point(40, 310);
            this.lblGridTitle.Size = new System.Drawing.Size(600, 22);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(40, 335);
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
            this.Controls.Add(this.lblClass);
            this.Controls.Add(this.txtClass);
            this.Controls.Add(this.lblMarks);
            this.Controls.Add(this.txtMarks);
            this.Controls.Add(this.btnUpdate);
            this.Controls.Add(this.lblStatus);

            this.Controls.Add(this.lblGridTitle);
            this.Controls.Add(this.dgvStudents);
        }
    }
}


