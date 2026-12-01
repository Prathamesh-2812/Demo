using System;
using System.Configuration;
using System.Data;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class EmployeeDatabase : System.Web.UI.Page
    {
        private string ConnStr
        {
            get
            {
                ConnectionStringSettings cs = ConfigurationManager.ConnectionStrings["CollegeDBConnectionString"];
                return cs != null ? cs.ConnectionString : string.Empty;
            }
        }

        // Fallback in-memory DataTable if SQL Server is not yet configured
        private DataTable FallbackEmployeesTable
        {
            get
            {
                if (Session["EmployeesDB"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("EmpID", typeof(int));
                    dt.Columns.Add("EmpCode", typeof(string));
                    dt.Columns.Add("EmpName", typeof(string));
                    dt.Columns.Add("Department", typeof(string));
                    dt.Columns.Add("Salary", typeof(decimal));
                    dt.Columns.Add("CreatedAt", typeof(string));

                    dt.Rows.Add(1, "EMP-101", "Amit Deshmukh", "IT", 75000, DateTime.Now.AddDays(-2).ToString("dd-MMM-yyyy"));
                    dt.Rows.Add(2, "EMP-102", "Pooja Patil", "Finance", 58000, DateTime.Now.AddDays(-1).ToString("dd-MMM-yyyy"));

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
            string code = txtEmpId.Text.Trim();
            string name = txtEmpName.Text.Trim();
            string dept = ddlDept.SelectedItem.Text;
            decimal salary;

            if (string.IsNullOrEmpty(code) || string.IsNullOrEmpty(name))
            {
                lblStatusMessage.Text = "<span style='color:red; font-weight:bold;'>Please enter Employee ID/Code and Name.</span>";
                pnlResult.Visible = true;
                return;
            }

            if (!decimal.TryParse(txtSalary.Text.Trim(), out salary))
            {
                salary = 45000;
            }

            bool savedToSql = false;
            string sqlError = string.Empty;

            if (!string.IsNullOrEmpty(ConnStr))
            {
                try
                {
                    using (SqlConnection conn = new SqlConnection(ConnStr))
                    {
                        string query = "INSERT INTO Employees (EmpCode, EmpName, Department, Salary) VALUES (@code, @name, @dept, @sal)";
                        using (SqlCommand cmd = new SqlCommand(query, conn))
                        {
                            cmd.Parameters.AddWithValue("@code", code);
                            cmd.Parameters.AddWithValue("@name", name);
                            cmd.Parameters.AddWithValue("@dept", dept);
                            cmd.Parameters.AddWithValue("@sal", salary);
                            conn.Open();
                            cmd.ExecuteNonQuery();
                            savedToSql = true;
                        }
                    }
                }
                catch (Exception ex)
                {
                    sqlError = ex.Message;
                }
            }

            if (savedToSql)
            {
                lblStatusMessage.Text = string.Format("<p style='color:#145a32; font-weight:bold; margin:0 0 10px 0;'>Successfully inserted into SQL Server (CollegeDB.Employees): {0} ({1})</p>", Server.HtmlEncode(name), Server.HtmlEncode(code));
            }
            else
            {
                DataTable dt = FallbackEmployeesTable;
                int nextId = dt.Rows.Count + 1;
                dt.Rows.Add(nextId, code, name, dept, salary, DateTime.Now.ToString("dd-MMM-yyyy HH:mm:ss"));
                FallbackEmployeesTable = dt;

                lblStatusMessage.Text = string.Format("<p style='color:#b7791f; font-weight:bold; margin:0 0 10px 0;'>Saved in Session (SQL Server not connected: {0}). Run DatabaseScript.sql in SSMS to use live SQL Server.</p>", Server.HtmlEncode(sqlError));
            }

            txtEmpId.Text = string.Empty;
            txtEmpName.Text = string.Empty;
            txtSalary.Text = string.Empty;

            BindRecords();
        }

        private void BindRecords()
        {
            DataTable dt = new DataTable();
            bool fromSql = false;

            if (!string.IsNullOrEmpty(ConnStr))
            {
                try
                {
                    using (SqlConnection conn = new SqlConnection(ConnStr))
                    {
                        string query = "SELECT EmpID, EmpCode, EmpName, Department, Salary, CreatedAt FROM Employees ORDER BY EmpID ASC";
                        using (SqlDataAdapter da = new SqlDataAdapter(query, conn))
                        {
                            da.Fill(dt);
                            fromSql = true;
                        }
                    }
                }
                catch
                {
                    fromSql = false;
                }
            }

            if (!fromSql)
            {
                dt = FallbackEmployeesTable;
            }

            StringBuilder sb = new StringBuilder();
            sb.Append("<table class='data-table' border='1'>");
            sb.Append("<tr><th>ID (Auto)</th><th>Emp Code</th><th>Full Name</th><th>Department</th><th>Salary (&#8377;)</th><th>Registered Date</th></tr>");

            foreach (DataRow row in dt.Rows)
            {
                sb.AppendFormat("<tr><td>{0}</td><td><strong>{1}</strong></td><td>{2}</td><td>{3}</td><td>&#8377;{4:N2}</td><td>{5}</td></tr>",
                    Server.HtmlEncode(row["EmpID"].ToString()),
                    Server.HtmlEncode(row["EmpCode"].ToString()),
                    Server.HtmlEncode(row["EmpName"].ToString()),
                    Server.HtmlEncode(row["Department"].ToString()),
                    row["Salary"],
                    Server.HtmlEncode(row["CreatedAt"].ToString()));
            }
            sb.Append("</table>");

            litRecordsTable.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
