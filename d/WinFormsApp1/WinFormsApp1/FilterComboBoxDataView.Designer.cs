namespace WinFormsApp1
{
    partial class FilterComboBoxDataView
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblSelectClass;
        private System.Windows.Forms.ComboBox cmbClasses;
        private System.Windows.Forms.Button btnReset;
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

            this.Text = "Q12: Filter DataGridView using ComboBox & DataView";
            this.Size = new System.Drawing.Size(750, 480);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q12: Populate ComboBox with Classes & Filter DataGridView (DataView.RowFilter)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(690, 25);

            // Controls
            this.lblSelectClass = new System.Windows.Forms.Label();
            this.lblSelectClass.Text = "Select Course / Class:";
            this.lblSelectClass.Location = new System.Drawing.Point(20, 60);
            this.lblSelectClass.Size = new System.Drawing.Size(150, 22);

            this.cmbClasses = new System.Windows.Forms.ComboBox();
            this.cmbClasses.Location = new System.Drawing.Point(175, 57);
            this.cmbClasses.Size = new System.Drawing.Size(200, 24);
            this.cmbClasses.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.cmbClasses.SelectedIndexChanged += new System.EventHandler(this.cmbClasses_SelectedIndexChanged);

            this.btnReset = new System.Windows.Forms.Button();
            this.btnReset.Text = "Show All Students";
            this.btnReset.Location = new System.Drawing.Point(390, 55);
            this.btnReset.Size = new System.Drawing.Size(140, 28);
            this.btnReset.Click += new System.EventHandler(this.btnReset_Click);

            // DataGridView
            this.dgvStudents = new System.Windows.Forms.DataGridView();
            this.dgvStudents.Location = new System.Drawing.Point(20, 100);
            this.dgvStudents.Size = new System.Drawing.Size(690, 280);
            this.dgvStudents.ReadOnly = true;
            this.dgvStudents.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 395);
            this.lblStatus.Size = new System.Drawing.Size(690, 30);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkGreen;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.lblSelectClass);
            this.Controls.Add(this.cmbClasses);
            this.Controls.Add(this.btnReset);
            this.Controls.Add(this.dgvStudents);
            this.Controls.Add(this.lblStatus);
        }
    }
}


