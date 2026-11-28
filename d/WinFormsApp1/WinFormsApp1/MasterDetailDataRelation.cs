using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using Microsoft.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class MasterDetailDataRelation : Form
    {
        private DataSet ds = new DataSet();
        private BindingSource masterBinding = new BindingSource();
        private BindingSource detailBinding = new BindingSource();

        public MasterDetailDataRelation()
        {
            InitializeComponent();
        }

        private string ConnectionString => DbConfig.ConnectionString;


        private void btnLoadMasterDetail_Click(object sender, EventArgs e)
        {
            try
            {
                ds = new DataSet();

                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    // Load Master (Department)
                    using (SqlDataAdapter daDept = new SqlDataAdapter("SELECT DeptId, DeptName FROM Department", conn))
                    {
                        daDept.Fill(ds, "Department");
                    }

                    // Load Detail (Student)
                    using (SqlDataAdapter daStudent = new SqlDataAdapter("SELECT RollNo, Name, Class, Marks, DeptId FROM Student", conn))
                    {
                        daStudent.Fill(ds, "Student");
                    }
                }

                // Create DataRelation between Department.DeptId and Student.DeptId
                DataRelation relation = new DataRelation(
                    "Dept_Students",
                    ds.Tables["Department"]!.Columns["DeptId"]!,
                    ds.Tables["Student"]!.Columns["DeptId"]!
                );

                ds.Relations.Add(relation);

                // Bind Master to BindingSource
                masterBinding.DataSource = ds;
                masterBinding.DataMember = "Department";
                dgvMaster.DataSource = masterBinding;

                // Bind Detail to the relation
                detailBinding.DataSource = masterBinding;
                detailBinding.DataMember = "Dept_Students";
                dgvDetail.DataSource = detailBinding;

                lblStatus.Text = "✓ Master-Detail relation established successfully! Click any department row to see its students.";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error establishing Master-Detail relationship:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}

