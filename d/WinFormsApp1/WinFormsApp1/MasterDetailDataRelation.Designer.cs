namespace WinFormsApp1
{
    partial class MasterDetailDataRelation
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Button btnLoadMasterDetail;

        private System.Windows.Forms.Label lblMaster;
        private System.Windows.Forms.DataGridView dgvMaster;

        private System.Windows.Forms.Label lblDetail;
        private System.Windows.Forms.DataGridView dgvDetail;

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

            this.Text = "Q18: Master-Detail Relationship using DataSet & DataRelation";
            this.Size = new System.Drawing.Size(800, 540);
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);

            // Title
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblTitle.Text = "Q18: Master-Detail Relationship (Department -> Students via DataRelation)";
            this.lblTitle.Font = new System.Drawing.Font("Segoe UI", 11F, System.Drawing.FontStyle.Bold);
            this.lblTitle.ForeColor = System.Drawing.Color.DarkSlateBlue;
            this.lblTitle.Location = new System.Drawing.Point(20, 20);
            this.lblTitle.Size = new System.Drawing.Size(740, 25);

            this.btnLoadMasterDetail = new System.Windows.Forms.Button();
            this.btnLoadMasterDetail.Text = "Load Master-Detail Relationship";
            this.btnLoadMasterDetail.Location = new System.Drawing.Point(20, 50);
            this.btnLoadMasterDetail.Size = new System.Drawing.Size(260, 32);
            this.btnLoadMasterDetail.BackColor = System.Drawing.Color.DodgerBlue;
            this.btnLoadMasterDetail.ForeColor = System.Drawing.Color.White;
            this.btnLoadMasterDetail.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.btnLoadMasterDetail.Click += new System.EventHandler(this.btnLoadMasterDetail_Click);

            // Master (Department)
            this.lblMaster = new System.Windows.Forms.Label();
            this.lblMaster.Text = "Master Table: Departments (Click a department row below):";
            this.lblMaster.Location = new System.Drawing.Point(20, 90);
            this.lblMaster.Size = new System.Drawing.Size(740, 20);
            this.lblMaster.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Bold);

            this.dgvMaster = new System.Windows.Forms.DataGridView();
            this.dgvMaster.Location = new System.Drawing.Point(20, 115);
            this.dgvMaster.Size = new System.Drawing.Size(740, 150);
            this.dgvMaster.ReadOnly = true;
            this.dgvMaster.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Detail (Students)
            this.lblDetail = new System.Windows.Forms.Label();
            this.lblDetail.Text = "Detail Table: Students in Selected Department:";
            this.lblDetail.Location = new System.Drawing.Point(20, 275);
            this.lblDetail.Size = new System.Drawing.Size(740, 20);
            this.lblDetail.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Bold);

            this.dgvDetail = new System.Windows.Forms.DataGridView();
            this.dgvDetail.Location = new System.Drawing.Point(20, 300);
            this.dgvDetail.Size = new System.Drawing.Size(740, 150);
            this.dgvDetail.ReadOnly = true;
            this.dgvDetail.AutoSizeColumnsMode = System.Windows.Forms.DataGridViewAutoSizeColumnsMode.Fill;

            // Status
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblStatus.Location = new System.Drawing.Point(20, 460);
            this.lblStatus.Size = new System.Drawing.Size(740, 30);
            this.lblStatus.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.lblStatus.ForeColor = System.Drawing.Color.DarkGreen;
            this.Controls.Add(this.lblTitle);
            this.Controls.Add(this.btnLoadMasterDetail);
            this.Controls.Add(this.lblMaster);
            this.Controls.Add(this.dgvMaster);
            this.Controls.Add(this.lblDetail);
            this.Controls.Add(this.dgvDetail);
            this.Controls.Add(this.lblStatus);
        }
    }
}


