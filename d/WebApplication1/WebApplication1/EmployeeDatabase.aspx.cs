using System;
using System.Data;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class EmployeeDatabase : System.Web.UI.Page
    {
        // In-memory DataTable stored in Session to simulate database state seamlessly
        private DataTable EmployeesTable
        {
            get
            {
                if (Session["EmployeesDB"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("EmpID", typeof(string));
                    dt.Columns.Add("EmpName", typeof(string));
                    dt.Columns.Add("Department", typeof(string));
                    dt.Columns.Add("Salary", typeof(decimal));
                    dt.Columns.Add("CreatedAt", typeof(string));

                    // Initial sample records
                    dt.Rows.Add("EMP-101", "Amit Deshmukh", "IT", 75000, DateTime.Now.AddDays(-2).ToString("dd-MMM-yyyy"));
                    dt.Rows.Add("EMP-102", "Pooja Patil", "Finance", 58000, DateTime.Now.AddDays(-1).ToString("dd-MMM-yyyy"));

                    Session["EmployeesDB"] = dt;
                }
                return (DataTable)Session["EmployeesDB"];
            }
            set
            {
                Session["EmployeesDB"] = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                BindRecords();
            }
        }

        protected void btnInsert_Click(object sender, EventArgs e)
        {
            string id = txtEmpId.Text.Trim();
            string name = txtEmpName.Text.Trim();
            string dept = ddlDept.SelectedItem.Text;
            decimal salary;

            if (string.IsNullOrEmpty(id) || string.IsNullOrEmpty(name))
            {
                lblStatusMessage.Text = "<span style='color:red; font-weight:bold;'>Please enter Employee ID and Name.</span>";
                pnlResult.Visible = true;
                return;
            }

            if (!decimal.TryParse(txtSalary.Text.Trim(), out salary))
            {
                salary = 45000;
            }

            // --- ADO.NET Code Reference for Exam: ---
            // string connStr = ConfigurationManager.ConnectionStrings["MyDbConn"].ConnectionString;
            // using (SqlConnection conn = new SqlConnection(connStr)) {
            //     string query = "INSERT INTO Employees (EmpID, EmpName, Department, Salary) VALUES (@id, @name, @dept, @sal)";
            //     using (SqlCommand cmd = new SqlCommand(query, conn)) {
            //         cmd.Parameters.AddWithValue("@id", id);
            //         cmd.Parameters.AddWithValue("@name", name);
            //         cmd.Parameters.AddWithValue("@dept", dept);
            //         cmd.Parameters.AddWithValue("@sal", salary);
            //         conn.Open();
            //         cmd.ExecuteNonQuery();
            //     }
            // }

            // Insert into in-memory table
            DataTable dt = EmployeesTable;
            dt.Rows.Add(id, name, dept, salary, DateTime.Now.ToString("dd-MMM-yyyy HH:mm:ss"));
            EmployeesTable = dt;

            lblStatusMessage.Text = string.Format("<p style='color:#145a32; font-weight:bold; margin:0 0 10px 0;'>Successfully inserted Employee record: {0} ({1})</p>", Server.HtmlEncode(name), Server.HtmlEncode(id));
            
            // Clear inputs
            txtEmpId.Text = string.Empty;
            txtEmpName.Text = string.Empty;
            txtSalary.Text = string.Empty;

            BindRecords();
        }

        private void BindRecords()
        {
            DataTable dt = EmployeesTable;
            StringBuilder sb = new StringBuilder();
            sb.Append("<table class='data-table'>");
            sb.Append("<tr><th>Emp ID</th><th>Full Name</th><th>Department</th><th>Salary (₹)</th><th>Registered Date</th></tr>");

            foreach (DataRow row in dt.Rows)
            {
                sb.AppendFormat("<tr><td><strong>{0}</strong></td><td>{1}</td><td>{2}</td><td>₹{3:N2}</td><td>{4}</td></tr>",
                    Server.HtmlEncode(row["EmpID"].ToString()),
                    Server.HtmlEncode(row["EmpName"].ToString()),
                    Server.HtmlEncode(row["Department"].ToString()),
                    row["Salary"],
                    row["CreatedAt"]);
            }
            sb.Append("</table>");

            litRecordsTable.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
