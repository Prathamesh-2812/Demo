namespace WinFormsApp1
{
    partial class Form1
    {
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.GroupBox grpGlobalDb;
        private System.Windows.Forms.Label lblConnStr;
        private System.Windows.Forms.TextBox txtGlobalConn;
        private System.Windows.Forms.Button btnAutoDetect;
        private System.Windows.Forms.Button btnSetupAll;
        private System.Windows.Forms.Label lblGlobalStatus;

        private System.Windows.Forms.TabControl tabControlSets;

        private System.Windows.Forms.TabPage tabSet1;
        private System.Windows.Forms.Button btnOpenQ1;
        private System.Windows.Forms.Button btnOpenQ2;
        private System.Windows.Forms.Button btnOpenQ3;
        private System.Windows.Forms.Button btnOpenQ4;
        private System.Windows.Forms.Button btnOpenQ5;
        private System.Windows.Forms.Button btnOpenQ6;

        private System.Windows.Forms.TabPage tabSet2;
        private System.Windows.Forms.Button btnOpenQ7;
        private System.Windows.Forms.Button btnOpenQ8;
        private System.Windows.Forms.Button btnOpenQ9;
        private System.Windows.Forms.Button btnOpenQ10;
        private System.Windows.Forms.Button btnOpenQ11;

        private System.Windows.Forms.TabPage tabSet3;
        private System.Windows.Forms.Button btnOpenQ12;
        private System.Windows.Forms.Button btnOpenQ13;
        private System.Windows.Forms.Button btnOpenQ14;
        private System.Windows.Forms.Button btnOpenQ15;
        private System.Windows.Forms.Button btnOpenQ16;

        private System.Windows.Forms.TabPage tabSet4;
        private System.Windows.Forms.Button btnOpenQ17;
        private System.Windows.Forms.Button btnOpenQ18;
        private System.Windows.Forms.Button btnOpenQ19;
        private System.Windows.Forms.Button btnOpenQ20;
        private System.Windows.Forms.Button btnOpenQ21;

        private System.Windows.Forms.TabPage tabGuide;
        private System.Windows.Forms.TextBox txtGuide;

        private System.Windows.Forms.Label lblFooter;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        private void InitializeComponent()
        {
            this.components = new System.ComponentModel.Container();
            this.grpGlobalDb = new System.Windows.Forms.GroupBox();
            this.lblConnStr = new System.Windows.Forms.Label();
            this.txtGlobalConn = new System.Windows.Forms.TextBox();
            this.btnAutoDetect = new System.Windows.Forms.Button();
            this.btnSetupAll = new System.Windows.Forms.Button();
            this.lblGlobalStatus = new System.Windows.Forms.Label();
            this.tabControlSets = new System.Windows.Forms.TabControl();
            this.tabSet1 = new System.Windows.Forms.TabPage();
            this.btnOpenQ1 = new System.Windows.Forms.Button();
            this.btnOpenQ2 = new System.Windows.Forms.Button();
            this.btnOpenQ3 = new System.Windows.Forms.Button();
            this.btnOpenQ4 = new System.Windows.Forms.Button();
            this.btnOpenQ5 = new System.Windows.Forms.Button();
            this.btnOpenQ6 = new System.Windows.Forms.Button();
            this.tabSet2 = new System.Windows.Forms.TabPage();
            this.btnOpenQ7 = new System.Windows.Forms.Button();
            this.btnOpenQ8 = new System.Windows.Forms.Button();
            this.btnOpenQ9 = new System.Windows.Forms.Button();
            this.btnOpenQ10 = new System.Windows.Forms.Button();
            this.btnOpenQ11 = new System.Windows.Forms.Button();
            this.tabSet3 = new System.Windows.Forms.TabPage();
            this.btnOpenQ12 = new System.Windows.Forms.Button();
            this.btnOpenQ13 = new System.Windows.Forms.Button();
            this.btnOpenQ14 = new System.Windows.Forms.Button();
            this.btnOpenQ15 = new System.Windows.Forms.Button();
            this.btnOpenQ16 = new System.Windows.Forms.Button();
            this.tabSet4 = new System.Windows.Forms.TabPage();
            this.btnOpenQ17 = new System.Windows.Forms.Button();
            this.btnOpenQ18 = new System.Windows.Forms.Button();
            this.btnOpenQ19 = new System.Windows.Forms.Button();
            this.btnOpenQ20 = new System.Windows.Forms.Button();
            this.btnOpenQ21 = new System.Windows.Forms.Button();
            this.tabGuide = new System.Windows.Forms.TabPage();
            this.txtGuide = new System.Windows.Forms.TextBox();
            this.lblFooter = new System.Windows.Forms.Label();
            this.grpGlobalDb.SuspendLayout();
            this.tabControlSets.SuspendLayout();
            this.tabSet1.SuspendLayout();
            this.tabSet2.SuspendLayout();
            this.tabSet3.SuspendLayout();
            this.tabSet4.SuspendLayout();
            this.tabGuide.SuspendLayout();
            this.SuspendLayout();
            // 
            // grpGlobalDb
            // 
            this.grpGlobalDb.Controls.Add(this.lblConnStr);
            this.grpGlobalDb.Controls.Add(this.txtGlobalConn);
            this.grpGlobalDb.Controls.Add(this.btnAutoDetect);
            this.grpGlobalDb.Controls.Add(this.btnSetupAll);
            this.grpGlobalDb.Controls.Add(this.lblGlobalStatus);
            this.grpGlobalDb.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.grpGlobalDb.Location = new System.Drawing.Point(20, 15);
            this.grpGlobalDb.Name = "grpGlobalDb";
            this.grpGlobalDb.Size = new System.Drawing.Size(895, 110);
            this.grpGlobalDb.TabIndex = 0;
            this.grpGlobalDb.TabStop = false;
            this.grpGlobalDb.Text = "Universal SQL Server Connection & Auto-Setup (Works on ANY PC)";
            // 
            // lblConnStr
            // 
            this.lblConnStr.Font = new System.Drawing.Font("Segoe UI", 9.5F);
            this.lblConnStr.Location = new System.Drawing.Point(15, 28);
            this.lblConnStr.Name = "lblConnStr";
            this.lblConnStr.Size = new System.Drawing.Size(120, 22);
            this.lblConnStr.TabIndex = 0;
            this.lblConnStr.Text = "SQL Connection:";
            // 
            // txtGlobalConn
            // 
            this.txtGlobalConn.Font = new System.Drawing.Font("Segoe UI", 9F);
            this.txtGlobalConn.Location = new System.Drawing.Point(140, 26);
            this.txtGlobalConn.Name = "txtGlobalConn";
            this.txtGlobalConn.Size = new System.Drawing.Size(515, 23);
            this.txtGlobalConn.TabIndex = 1;
            this.txtGlobalConn.TextChanged += new System.EventHandler(this.txtGlobalConn_TextChanged);
            // 
            // btnAutoDetect
            // 
            this.btnAutoDetect.Font = new System.Drawing.Font("Segoe UI", 9F);
            this.btnAutoDetect.Location = new System.Drawing.Point(665, 24);
            this.btnAutoDetect.Name = "btnAutoDetect";
            this.btnAutoDetect.Size = new System.Drawing.Size(105, 28);
            this.btnAutoDetect.TabIndex = 2;
            this.btnAutoDetect.Text = "Auto-Detect PC";
            this.btnAutoDetect.UseVisualStyleBackColor = true;
            this.btnAutoDetect.Click += new System.EventHandler(this.btnAutoDetect_Click);
            // 
            // btnSetupAll
            // 
            this.btnSetupAll.BackColor = System.Drawing.Color.SeaGreen;
            this.btnSetupAll.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Bold);
            this.btnSetupAll.ForeColor = System.Drawing.Color.White;
            this.btnSetupAll.Location = new System.Drawing.Point(778, 24);
            this.btnSetupAll.Name = "btnSetupAll";
            this.btnSetupAll.Size = new System.Drawing.Size(105, 28);
            this.btnSetupAll.TabIndex = 3;
            this.btnSetupAll.Text = "Auto Setup DB";
            this.btnSetupAll.UseVisualStyleBackColor = false;
            this.btnSetupAll.Click += new System.EventHandler(this.btnSetupAll_Click);
            // 
            // lblGlobalStatus
            // 
            this.lblGlobalStatus.Font = new System.Drawing.Font("Segoe UI", 9F);
            this.lblGlobalStatus.ForeColor = System.Drawing.Color.DarkBlue;
            this.lblGlobalStatus.Location = new System.Drawing.Point(15, 62);
            this.lblGlobalStatus.Name = "lblGlobalStatus";
            this.lblGlobalStatus.Size = new System.Drawing.Size(865, 36);
            this.lblGlobalStatus.TabIndex = 4;
            this.lblGlobalStatus.Text = "Click \'Auto Setup DB\' to automatically configure database, all tables and Stored Procedures.";
            // 
            // tabControlSets
            // 
            this.tabControlSets.Controls.Add(this.tabSet1);
            this.tabControlSets.Controls.Add(this.tabSet2);
            this.tabControlSets.Controls.Add(this.tabSet3);
            this.tabControlSets.Controls.Add(this.tabSet4);
            this.tabControlSets.Controls.Add(this.tabGuide);
            this.tabControlSets.Font = new System.Drawing.Font("Segoe UI", 9.5F, System.Drawing.FontStyle.Bold);
            this.tabControlSets.Location = new System.Drawing.Point(20, 135);
            this.tabControlSets.Name = "tabControlSets";
            this.tabControlSets.SelectedIndex = 0;
            this.tabControlSets.Size = new System.Drawing.Size(895, 495);
            this.tabControlSets.TabIndex = 1;
            // 
            // tabSet1
            // 
            this.tabSet1.Controls.Add(this.btnOpenQ1);
            this.tabSet1.Controls.Add(this.btnOpenQ2);
            this.tabSet1.Controls.Add(this.btnOpenQ3);
            this.tabSet1.Controls.Add(this.btnOpenQ4);
            this.tabSet1.Controls.Add(this.btnOpenQ5);
            this.tabSet1.Controls.Add(this.btnOpenQ6);
            this.tabSet1.Location = new System.Drawing.Point(4, 26);
            this.tabSet1.Name = "tabSet1";
            this.tabSet1.Padding = new System.Windows.Forms.Padding(15);
            this.tabSet1.Size = new System.Drawing.Size(887, 465);
            this.tabSet1.TabIndex = 0;
            this.tabSet1.Text = "Set 1: Basic Operations (Q1 - Q6)";
            this.tabSet1.UseVisualStyleBackColor = true;
            // 
            // btnOpenQ1
            // 
            this.btnOpenQ1.BackColor = System.Drawing.Color.FromArgb(46, 125, 50);
            this.btnOpenQ1.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ1.Location = new System.Drawing.Point(25, 25);
            this.btnOpenQ1.Name = "btnOpenQ1";
            this.btnOpenQ1.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ1.TabIndex = 0;
            this.btnOpenQ1.Text = "Q1: Insert Record (ExecuteNonQuery)";
            this.btnOpenQ1.UseVisualStyleBackColor = false;
            this.btnOpenQ1.Click += new System.EventHandler(this.btnOpenQ1_Click);
            // 
            // btnOpenQ2
            // 
            this.btnOpenQ2.BackColor = System.Drawing.Color.FromArgb(21, 101, 192);
            this.btnOpenQ2.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ2.Location = new System.Drawing.Point(450, 25);
            this.btnOpenQ2.Name = "btnOpenQ2";
            this.btnOpenQ2.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ2.TabIndex = 1;
            this.btnOpenQ2.Text = "Q2: Disconnected Grid (SqlDataAdapter + DataTable)";
            this.btnOpenQ2.UseVisualStyleBackColor = false;
            this.btnOpenQ2.Click += new System.EventHandler(this.btnOpenQ2_Click);
            // 
            // btnOpenQ3
            // 
            this.btnOpenQ3.BackColor = System.Drawing.Color.FromArgb(230, 81, 0);
            this.btnOpenQ3.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ3.Location = new System.Drawing.Point(25, 130);
            this.btnOpenQ3.Name = "btnOpenQ3";
            this.btnOpenQ3.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ3.TabIndex = 2;
            this.btnOpenQ3.Text = "Q3: Total Student Count (ExecuteScalar)";
            this.btnOpenQ3.UseVisualStyleBackColor = false;
            this.btnOpenQ3.Click += new System.EventHandler(this.btnOpenQ3_Click);
            // 
            // btnOpenQ4
            // 
            this.btnOpenQ4.BackColor = System.Drawing.Color.FromArgb(0, 131, 143);
            this.btnOpenQ4.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ4.Location = new System.Drawing.Point(450, 130);
            this.btnOpenQ4.Name = "btnOpenQ4";
            this.btnOpenQ4.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ4.TabIndex = 3;
            this.btnOpenQ4.Text = "Q4: Disconnected Grid (SqlDataAdapter + DataSet)";
            this.btnOpenQ4.UseVisualStyleBackColor = false;
            this.btnOpenQ4.Click += new System.EventHandler(this.btnOpenQ4_Click);
            // 
            // btnOpenQ5
            // 
            this.btnOpenQ5.BackColor = System.Drawing.Color.FromArgb(56, 142, 60);
            this.btnOpenQ5.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ5.Location = new System.Drawing.Point(25, 235);
            this.btnOpenQ5.Name = "btnOpenQ5";
            this.btnOpenQ5.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ5.TabIndex = 4;
            this.btnOpenQ5.Text = "Q5: Accept & Insert Details (ExecuteNonQuery)";
            this.btnOpenQ5.UseVisualStyleBackColor = false;
            this.btnOpenQ5.Click += new System.EventHandler(this.btnOpenQ5_Click);
            // 
            // btnOpenQ6
            // 
            this.btnOpenQ6.BackColor = System.Drawing.Color.FromArgb(106, 27, 154);
            this.btnOpenQ6.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ6.Location = new System.Drawing.Point(450, 235);
            this.btnOpenQ6.Name = "btnOpenQ6";
            this.btnOpenQ6.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ6.TabIndex = 5;
            this.btnOpenQ6.Text = "Q6: Sequential Read (SqlDataReader - Connected)";
            this.btnOpenQ6.UseVisualStyleBackColor = false;
            this.btnOpenQ6.Click += new System.EventHandler(this.btnOpenQ6_Click);
            // 
            // tabSet2
            // 
            this.tabSet2.Controls.Add(this.btnOpenQ7);
            this.tabSet2.Controls.Add(this.btnOpenQ8);
            this.tabSet2.Controls.Add(this.btnOpenQ9);
            this.tabSet2.Controls.Add(this.btnOpenQ10);
            this.tabSet2.Controls.Add(this.btnOpenQ11);
            this.tabSet2.Location = new System.Drawing.Point(4, 26);
            this.tabSet2.Name = "tabSet2";
            this.tabSet2.Padding = new System.Windows.Forms.Padding(15);
            this.tabSet2.Size = new System.Drawing.Size(887, 465);
            this.tabSet2.TabIndex = 1;
            this.tabSet2.Text = "Set 2: CRUD & Search (Q7 - Q11)";
            this.tabSet2.UseVisualStyleBackColor = true;
            // 
            // btnOpenQ7
            // 
            this.btnOpenQ7.BackColor = System.Drawing.Color.FromArgb(2, 119, 189);
            this.btnOpenQ7.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ7.Location = new System.Drawing.Point(25, 25);
            this.btnOpenQ7.Name = "btnOpenQ7";
            this.btnOpenQ7.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ7.TabIndex = 0;
            this.btnOpenQ7.Text = "Q7: Update Class & Marks (ExecuteNonQuery)";
            this.btnOpenQ7.UseVisualStyleBackColor = false;
            this.btnOpenQ7.Click += new System.EventHandler(this.btnOpenQ7_Click);
            // 
            // btnOpenQ8
            // 
            this.btnOpenQ8.BackColor = System.Drawing.Color.FromArgb(198, 40, 40);
            this.btnOpenQ8.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ8.Location = new System.Drawing.Point(450, 25);
            this.btnOpenQ8.Name = "btnOpenQ8";
            this.btnOpenQ8.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ8.TabIndex = 1;
            this.btnOpenQ8.Text = "Q8: Delete Student by Roll No (ExecuteNonQuery)";
            this.btnOpenQ8.UseVisualStyleBackColor = false;
            this.btnOpenQ8.Click += new System.EventHandler(this.btnOpenQ8_Click);
            // 
            // btnOpenQ9
            // 
            this.btnOpenQ9.BackColor = System.Drawing.Color.FromArgb(0, 150, 136);
            this.btnOpenQ9.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ9.Location = new System.Drawing.Point(25, 130);
            this.btnOpenQ9.Name = "btnOpenQ9";
            this.btnOpenQ9.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ9.TabIndex = 2;
            this.btnOpenQ9.Text = "Q9: Search by Roll No (SqlDataReader)";
            this.btnOpenQ9.UseVisualStyleBackColor = false;
            this.btnOpenQ9.Click += new System.EventHandler(this.btnOpenQ9_Click);
            // 
            // btnOpenQ10
            // 
            this.btnOpenQ10.BackColor = System.Drawing.Color.FromArgb(123, 31, 162);
            this.btnOpenQ10.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ10.Location = new System.Drawing.Point(450, 130);
            this.btnOpenQ10.Name = "btnOpenQ10";
            this.btnOpenQ10.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ10.TabIndex = 3;
            this.btnOpenQ10.Text = "Q10: Record Navigation (First, Prev, Next, Last)";
            this.btnOpenQ10.UseVisualStyleBackColor = false;
            this.btnOpenQ10.Click += new System.EventHandler(this.btnOpenQ10_Click);
            // 
            // btnOpenQ11
            // 
            this.btnOpenQ11.BackColor = System.Drawing.Color.FromArgb(46, 125, 50);
            this.btnOpenQ11.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ11.Location = new System.Drawing.Point(25, 235);
            this.btnOpenQ11.Name = "btnOpenQ11";
            this.btnOpenQ11.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ11.TabIndex = 4;
            this.btnOpenQ11.Text = "Q11: Auto-Save Grid Changes (SqlCommandBuilder)";
            this.btnOpenQ11.UseVisualStyleBackColor = false;
            this.btnOpenQ11.Click += new System.EventHandler(this.btnOpenQ11_Click);
            // 
            // tabSet3
            // 
            this.tabSet3.Controls.Add(this.btnOpenQ12);
            this.tabSet3.Controls.Add(this.btnOpenQ13);
            this.tabSet3.Controls.Add(this.btnOpenQ14);
            this.tabSet3.Controls.Add(this.btnOpenQ15);
            this.tabSet3.Controls.Add(this.btnOpenQ16);
            this.tabSet3.Location = new System.Drawing.Point(4, 26);
            this.tabSet3.Name = "tabSet3";
            this.tabSet3.Padding = new System.Windows.Forms.Padding(15);
            this.tabSet3.Size = new System.Drawing.Size(887, 465);
            this.tabSet3.TabIndex = 2;
            this.tabSet3.Text = "Set 3: Filter, Aggregates & SPs (Q12 - Q16)";
            this.tabSet3.UseVisualStyleBackColor = true;
            // 
            // btnOpenQ12
            // 
            this.btnOpenQ12.BackColor = System.Drawing.Color.FromArgb(0, 121, 107);
            this.btnOpenQ12.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ12.Location = new System.Drawing.Point(25, 25);
            this.btnOpenQ12.Name = "btnOpenQ12";
            this.btnOpenQ12.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ12.TabIndex = 0;
            this.btnOpenQ12.Text = "Q12: Filter DataGridView via ComboBox & DataView";
            this.btnOpenQ12.UseVisualStyleBackColor = false;
            this.btnOpenQ12.Click += new System.EventHandler(this.btnOpenQ12_Click);
            // 
            // btnOpenQ13
            // 
            this.btnOpenQ13.BackColor = System.Drawing.Color.FromArgb(239, 108, 0);
            this.btnOpenQ13.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ13.Location = new System.Drawing.Point(450, 25);
            this.btnOpenQ13.Name = "btnOpenQ13";
            this.btnOpenQ13.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ13.TabIndex = 1;
            this.btnOpenQ13.Text = "Q13: Aggregates - MAX, MIN, AVG (ExecuteScalar)";
            this.btnOpenQ13.UseVisualStyleBackColor = false;
            this.btnOpenQ13.Click += new System.EventHandler(this.btnOpenQ13_Click);
            // 
            // btnOpenQ14
            // 
            this.btnOpenQ14.BackColor = System.Drawing.Color.FromArgb(21, 101, 192);
            this.btnOpenQ14.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ14.Location = new System.Drawing.Point(25, 130);
            this.btnOpenQ14.Name = "btnOpenQ14";
            this.btnOpenQ14.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ14.TabIndex = 2;
            this.btnOpenQ14.Text = "Q14: Insert via Stored Procedure (sp_InsertStudent)";
            this.btnOpenQ14.UseVisualStyleBackColor = false;
            this.btnOpenQ14.Click += new System.EventHandler(this.btnOpenQ14_Click);
            // 
            // btnOpenQ15
            // 
            this.btnOpenQ15.BackColor = System.Drawing.Color.FromArgb(40, 53, 147);
            this.btnOpenQ15.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ15.Location = new System.Drawing.Point(450, 130);
            this.btnOpenQ15.Name = "btnOpenQ15";
            this.btnOpenQ15.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ15.TabIndex = 3;
            this.btnOpenQ15.Text = "Q15: Stored Procedure with OUTPUT Parameter";
            this.btnOpenQ15.UseVisualStyleBackColor = false;
            this.btnOpenQ15.Click += new System.EventHandler(this.btnOpenQ15_Click);
            // 
            // btnOpenQ16
            // 
            this.btnOpenQ16.BackColor = System.Drawing.Color.FromArgb(56, 142, 60);
            this.btnOpenQ16.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ16.Location = new System.Drawing.Point(25, 235);
            this.btnOpenQ16.Name = "btnOpenQ16";
            this.btnOpenQ16.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ16.TabIndex = 4;
            this.btnOpenQ16.Text = "Q16: User Login Authentication System";
            this.btnOpenQ16.UseVisualStyleBackColor = false;
            this.btnOpenQ16.Click += new System.EventHandler(this.btnOpenQ16_Click);
            // 
            // tabSet4
            // 
            this.tabSet4.Controls.Add(this.btnOpenQ17);
            this.tabSet4.Controls.Add(this.btnOpenQ18);
            this.tabSet4.Controls.Add(this.btnOpenQ19);
            this.tabSet4.Controls.Add(this.btnOpenQ20);
            this.tabSet4.Controls.Add(this.btnOpenQ21);
            this.tabSet4.Location = new System.Drawing.Point(4, 26);
            this.tabSet4.Name = "tabSet4";
            this.tabSet4.Padding = new System.Windows.Forms.Padding(15);
            this.tabSet4.Size = new System.Drawing.Size(887, 465);
            this.tabSet4.TabIndex = 3;
            this.tabSet4.Text = "Set 4: Transactions, Relations & Export (Q17 - Q21)";
            this.tabSet4.UseVisualStyleBackColor = true;
            // 
            // btnOpenQ17
            // 
            this.btnOpenQ17.BackColor = System.Drawing.Color.FromArgb(173, 20, 87);
            this.btnOpenQ17.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ17.Location = new System.Drawing.Point(25, 25);
            this.btnOpenQ17.Name = "btnOpenQ17";
            this.btnOpenQ17.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ17.TabIndex = 0;
            this.btnOpenQ17.Text = "Q17: Transaction Management (Commit & Rollback)";
            this.btnOpenQ17.UseVisualStyleBackColor = false;
            this.btnOpenQ17.Click += new System.EventHandler(this.btnOpenQ17_Click);
            // 
            // btnOpenQ18
            // 
            this.btnOpenQ18.BackColor = System.Drawing.Color.FromArgb(40, 53, 147);
            this.btnOpenQ18.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ18.Location = new System.Drawing.Point(450, 25);
            this.btnOpenQ18.Name = "btnOpenQ18";
            this.btnOpenQ18.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ18.TabIndex = 1;
            this.btnOpenQ18.Text = "Q18: Master-Detail Relation (DataRelation)";
            this.btnOpenQ18.UseVisualStyleBackColor = false;
            this.btnOpenQ18.Click += new System.EventHandler(this.btnOpenQ18_Click);
            // 
            // btnOpenQ19
            // 
            this.btnOpenQ19.BackColor = System.Drawing.Color.FromArgb(106, 27, 154);
            this.btnOpenQ19.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ19.Location = new System.Drawing.Point(25, 130);
            this.btnOpenQ19.Name = "btnOpenQ19";
            this.btnOpenQ19.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ19.TabIndex = 2;
            this.btnOpenQ19.Text = "Q19: Read Multiple Result Sets (reader.NextResult)";
            this.btnOpenQ19.UseVisualStyleBackColor = false;
            this.btnOpenQ19.Click += new System.EventHandler(this.btnOpenQ19_Click);
            // 
            // btnOpenQ20
            // 
            this.btnOpenQ20.BackColor = System.Drawing.Color.FromArgb(0, 131, 143);
            this.btnOpenQ20.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ20.Location = new System.Drawing.Point(450, 130);
            this.btnOpenQ20.Name = "btnOpenQ20";
            this.btnOpenQ20.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ20.TabIndex = 3;
            this.btnOpenQ20.Text = "Q20: Populate ListView in Details View (SqlDataReader)";
            this.btnOpenQ20.UseVisualStyleBackColor = false;
            this.btnOpenQ20.Click += new System.EventHandler(this.btnOpenQ20_Click);
            // 
            // btnOpenQ21
            // 
            this.btnOpenQ21.BackColor = System.Drawing.Color.FromArgb(46, 125, 50);
            this.btnOpenQ21.ForeColor = System.Drawing.Color.White;
            this.btnOpenQ21.Location = new System.Drawing.Point(25, 235);
            this.btnOpenQ21.Name = "btnOpenQ21";
            this.btnOpenQ21.Size = new System.Drawing.Size(410, 85);
            this.btnOpenQ21.TabIndex = 4;
            this.btnOpenQ21.Text = "Q21: Export DataGridView Data to CSV File";
            this.btnOpenQ21.UseVisualStyleBackColor = false;
            this.btnOpenQ21.Click += new System.EventHandler(this.btnOpenQ21_Click);
            // 
            // tabGuide
            // 
            this.tabGuide.Controls.Add(this.txtGuide);
            this.tabGuide.Location = new System.Drawing.Point(4, 26);
            this.tabGuide.Name = "tabGuide";
            this.tabGuide.Padding = new System.Windows.Forms.Padding(15);
            this.tabGuide.Size = new System.Drawing.Size(887, 465);
            this.tabGuide.TabIndex = 4;
            this.tabGuide.Text = "Exam Slip Mapping & Viva Guide";
            this.tabGuide.UseVisualStyleBackColor = true;
            // 
            // txtGuide
            // 
            this.txtGuide.Dock = System.Windows.Forms.DockStyle.Fill;
            this.txtGuide.Font = new System.Drawing.Font("Consolas", 10F);
            this.txtGuide.Location = new System.Drawing.Point(15, 15);
            this.txtGuide.Multiline = true;
            this.txtGuide.Name = "txtGuide";
            this.txtGuide.ReadOnly = true;
            this.txtGuide.ScrollBars = System.Windows.Forms.ScrollBars.Vertical;
            this.txtGuide.Size = new System.Drawing.Size(857, 435);
            this.txtGuide.TabIndex = 0;
            this.txtGuide.Text = "All 21 Practical Questions are listed under the tabs above.\r\nDouble click any question in Solution Explorer to open its visual designer directly.\r\nClick Auto-Detect and Auto Setup DB to configure SQL Server on any computer.";
            // 
            // lblFooter
            // 
            this.lblFooter.Font = new System.Drawing.Font("Segoe UI", 9F, System.Drawing.FontStyle.Italic);
            this.lblFooter.ForeColor = System.Drawing.Color.FromArgb(64, 64, 64);
            this.lblFooter.Location = new System.Drawing.Point(20, 640);
            this.lblFooter.Name = "lblFooter";
            this.lblFooter.Size = new System.Drawing.Size(895, 25);
            this.lblFooter.TabIndex = 2;
            this.lblFooter.Text = "Every form is 100% self-contained and can run independently as the startup form in Program.cs!";
            this.lblFooter.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // Form1
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 17F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(934, 681);
            this.Controls.Add(this.grpGlobalDb);
            this.Controls.Add(this.tabControlSets);
            this.Controls.Add(this.lblFooter);
            this.Font = new System.Drawing.Font("Segoe UI", 9.5F);
            this.Name = "Form1";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Text = "ADO.NET Practical Assignment Suite (21 Questions)";
            this.grpGlobalDb.ResumeLayout(false);
            this.grpGlobalDb.PerformLayout();
            this.tabControlSets.ResumeLayout(false);
            this.tabSet1.ResumeLayout(false);
            this.tabSet2.ResumeLayout(false);
            this.tabSet3.ResumeLayout(false);
            this.tabSet4.ResumeLayout(false);
            this.tabGuide.ResumeLayout(false);
            this.tabGuide.PerformLayout();
            this.ResumeLayout(false);

        }

        #endregion
    }
}
