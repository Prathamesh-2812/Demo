using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using System.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class EmployeeManagement : Form
    {
        public EmployeeManagement()
        {
            InitializeComponent();
            if (cmbGender.Items.Count > 0) cmbGender.SelectedIndex = 0;
            LoadDepartmentsDisconnected();
            LoadEmployeesDisconnected();
        }

        private string ConnectionString => DbConfig.ConnectionString;

        // Disconnected Architecture: Populate Department ComboBox using SqlDataAdapter + DataTable
        private void LoadDepartmentsDisconnected()
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    SqlDataAdapter da = new SqlDataAdapter("SELECT DeptId, DeptName FROM Department ORDER BY DeptId", conn);
                    DataTable dtDept = new DataTable();
                    da.Fill(dtDept);

                    cmbDepartment.DataSource = dtDept;
                    cmbDepartment.DisplayMember = "DeptName";
                    cmbDepartment.ValueMember = "DeptId";
                }
            }
            catch { }
        }

        // Disconnected Architecture: Load Employee + Department data into DataSet & bind to DataGridView
        private void LoadEmployeesDisconnected()
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    string sql = @"
                        SELECT e.EmpId, e.EmpName, e.Address, e.DOB, e.Gender, e.DeptId, d.DeptName
                        FROM Employee e
                        LEFT JOIN Department d ON e.DeptId = d.DeptId
                        ORDER BY e.EmpId ASC";

                    SqlDataAdapter da = new SqlDataAdapter(sql, conn);
                    DataSet ds = new DataSet();
                    da.Fill(ds, "Employee");

                    dgvEmployees.DataSource = ds.Tables["Employee"];
                    if (dgvEmployees.Columns["DeptId"] != null)
                    {
                        dgvEmployees.Columns["DeptId"].Visible = false;
                    }
                }
            }
            catch { }
        }

        // Connected Architecture: Insert using ExecuteNonQuery()
        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtEmpName.Text) || string.IsNullOrWhiteSpace(txtAddress.Text))
            {
                MessageBox.Show("Please enter Employee Name and Address.", "Validation", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            bool hasCustomId = int.TryParse(txtEmpId.Text.Trim(), out int empId);
            int deptId = cmbDepartment.SelectedValue != null ? Convert.ToInt32(cmbDepartment.SelectedValue) : 1;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = hasCustomId
                        ? @"SET IDENTITY_INSERT Employee ON;
                            INSERT INTO Employee (EmpId, EmpName, Address, DOB, Gender, DeptId)
                            VALUES (@EmpId, @EmpName, @Address, @DOB, @Gender, @DeptId);
                            SET IDENTITY_INSERT Employee OFF;"
                        : @"INSERT INTO Employee (EmpName, Address, DOB, Gender, DeptId)
                            VALUES (@EmpName, @Address, @DOB, @Gender, @DeptId);";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        if (hasCustomId) cmd.Parameters.AddWithValue("@EmpId", empId);
                        cmd.Parameters.AddWithValue("@EmpName", txtEmpName.Text.Trim());
                        cmd.Parameters.AddWithValue("@Address", txtAddress.Text.Trim());
                        cmd.Parameters.AddWithValue("@DOB", dtpDob.Value.Date);
                        cmd.Parameters.AddWithValue("@Gender", cmbGender.Text);
                        cmd.Parameters.AddWithValue("@DeptId", deptId);

                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = "✓ Employee added successfully (ExecuteNonQuery)!";
                            LoadEmployeesDisconnected();
                            btnClear_Click(this, EventArgs.Empty);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Database Error:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        // Connected Architecture: Update using ExecuteNonQuery()
        private void btnUpdate_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtEmpId.Text.Trim(), out int empId))
            {
                MessageBox.Show("Please enter or select a valid Employee ID.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            int deptId = cmbDepartment.SelectedValue != null ? Convert.ToInt32(cmbDepartment.SelectedValue) : 1;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = @"UPDATE Employee 
                                   SET EmpName = @EmpName, Address = @Address, DOB = @DOB, Gender = @Gender, DeptId = @DeptId
                                   WHERE EmpId = @EmpId";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@EmpId", empId);
                        cmd.Parameters.AddWithValue("@EmpName", txtEmpName.Text.Trim());
                        cmd.Parameters.AddWithValue("@Address", txtAddress.Text.Trim());
                        cmd.Parameters.AddWithValue("@DOB", dtpDob.Value.Date);
                        cmd.Parameters.AddWithValue("@Gender", cmbGender.Text);
                        cmd.Parameters.AddWithValue("@DeptId", deptId);

                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Employee ID {empId} updated successfully!";
                            LoadEmployeesDisconnected();
                        }
                        else
                        {
                            lblStatus.ForeColor = Color.DarkOrange;
                            lblStatus.Text = $"No employee found with ID {empId}.";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Connected Architecture: Delete using ExecuteNonQuery()
        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtEmpId.Text.Trim(), out int empId))
            {
                MessageBox.Show("Please enter or select a valid Employee ID.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (MessageBox.Show($"Delete Employee ID {empId}?", "Confirm", MessageBoxButtons.YesNo, MessageBoxIcon.Question) != DialogResult.Yes)
                return;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    using (SqlCommand cmd = new SqlCommand("DELETE FROM Employee WHERE EmpId = @EmpId", conn))
                    {
                        cmd.Parameters.AddWithValue("@EmpId", empId);
                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Employee ID {empId} deleted!";
                            LoadEmployeesDisconnected();
                            btnClear_Click(this, EventArgs.Empty);
                        }
                        else
                        {
                            lblStatus.ForeColor = Color.DarkOrange;
                            lblStatus.Text = $"Employee ID {empId} not found.";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Connected Architecture: Search using ExecuteReader() & SqlDataReader
        private void btnSearch_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtEmpId.Text.Trim(), out int empId))
            {
                MessageBox.Show("Enter a valid numeric Employee ID to search.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = "SELECT EmpName, Address, DOB, Gender, DeptId FROM Employee WHERE EmpId = @EmpId";
                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@EmpId", empId);
                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                txtEmpName.Text = reader["EmpName"].ToString();
                                txtAddress.Text = reader["Address"].ToString();
                                dtpDob.Value = Convert.ToDateTime(reader["DOB"]);
                                cmbGender.Text = reader["Gender"].ToString();
                                if (reader["DeptId"] != DBNull.Value)
                                    cmbDepartment.SelectedValue = Convert.ToInt32(reader["DeptId"]);

                                lblStatus.ForeColor = Color.DarkGreen;
                                lblStatus.Text = $"✓ Employee ID {empId} loaded using SqlDataReader!";
                            }
                            else
                            {
                                lblStatus.ForeColor = Color.DarkOrange;
                                lblStatus.Text = $"Employee ID {empId} not found.";
                            }
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Disconnected Architecture: Reload DataSet
        private void btnLoadDataSet_Click(object sender, EventArgs e)
        {
            LoadDepartmentsDisconnected();
            LoadEmployeesDisconnected();
            lblStatus.ForeColor = Color.DarkBlue;
            lblStatus.Text = $"✓ Loaded {dgvEmployees.Rows.Count} employee record(s) using SqlDataAdapter & DataSet.";
        }

        // Connected Architecture: Total count using ExecuteScalar()
        private void btnCount_Click(object sender, EventArgs e)
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    using (SqlCommand cmd = new SqlCommand("SELECT COUNT(*) FROM Employee", conn))
                    {
                        int total = Convert.ToInt32(cmd.ExecuteScalar());
                        lblStatus.ForeColor = Color.DarkSlateBlue;
                        lblStatus.Text = $"✓ Total Employees (ExecuteScalar): {total}";
                        MessageBox.Show($"Total Employees in Database: {total}", "Employee Count", MessageBoxButtons.OK, MessageBoxIcon.Information);
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        private void btnClear_Click(object sender, EventArgs e)
        {
            txtEmpId.Clear();
            txtEmpName.Clear();
            txtAddress.Clear();
            dtpDob.Value = DateTime.Today.AddYears(-22);
            if (cmbGender.Items.Count > 0) cmbGender.SelectedIndex = 0;
            if (cmbDepartment.Items.Count > 0) cmbDepartment.SelectedIndex = 0;
            txtEmpName.Focus();
        }

        private void dgvEmployees_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dgvEmployees.Rows[e.RowIndex];
                if (row.Cells["EmpId"].Value != null) txtEmpId.Text = row.Cells["EmpId"].Value.ToString();
                if (row.Cells["EmpName"].Value != null) txtEmpName.Text = row.Cells["EmpName"].Value.ToString();
                if (row.Cells["Address"].Value != null) txtAddress.Text = row.Cells["Address"].Value.ToString();
                if (row.Cells["DOB"].Value != null && row.Cells["DOB"].Value != DBNull.Value)
                    dtpDob.Value = Convert.ToDateTime(row.Cells["DOB"].Value);
                if (row.Cells["Gender"].Value != null) cmbGender.Text = row.Cells["Gender"].Value.ToString();
                if (row.Cells["DeptId"].Value != null && row.Cells["DeptId"].Value != DBNull.Value)
                    cmbDepartment.SelectedValue = Convert.ToInt32(row.Cells["DeptId"].Value);
            }
        }
    }
}
