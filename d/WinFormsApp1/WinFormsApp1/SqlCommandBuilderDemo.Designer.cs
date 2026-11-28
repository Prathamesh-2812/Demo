namespace WinFormsApp1
{
    partial class SqlCommandBuilderDemo
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnLoad;
        private System.Windows.Forms.Button btnSave;
        private System.Windows.Forms.DataGridView dgvStudents;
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

            this.Text = "Q11: Automatic Updates using SqlCommandBuilder";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q11: Editable DataGridView with Auto-Generated Commands (SqlCommandBuilder)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Buttons
            this.btnLoad = new System.Windows.Forms.Button();
            this.btnLoad.Text = "Load Data";
            this.btnLoad.Location = new System.Drawing.Point(20, 55);
            this.btnLoad.Size = new System.Drawing.Size(150, 35);
            this.btnLoad.BackColor = System.Drawing.Color.DodgerBlue;
            this.btnLoad.ForeColor = System.Drawing.Color.White;
            this.btnLoad.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnLoad.Click += new System.EventHandler(this.btnLoad_Click);

            this.btnSave = new System.Windows.Forms.Button();
            this.btnSave.Text = "Save Changes to Database (SqlCommandBuilder)";
            this.btnSave.Location = new System.Drawing.Point(180, 55);
            this.btnSave.Size = new System.Drawing.Size(320, 35);
            this.btnSave.BackColor = System.Drawing.Color.ForestGreen;
            this.btnSave.ForeColor = System.Drawing.Color.White;
            this.btnSave.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnSave.Click += new System.EventHandler(this.btnSave_Click);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(20, 105);
            this.dgvStudents.Size = new System.Drawing.Size(690, 270);
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Text = "Tip: You can directly edit, add new rows, or delete rows in the grid above, then click 'Save Changes'!";
            this.lblStatus.Location = new System.Drawing.Point(20, 385);
            this.lblStatus.Size = new System.Drawing.Size(690, 40);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkSlateGray;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnLoad);
            this.Controls.Add(this.btnSave);
            this.Controls.Add(this.dgvStudents);
            this.Controls.Add(this.lblStatus);
        }
    }
}


