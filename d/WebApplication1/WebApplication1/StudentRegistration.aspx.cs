using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class StudentRegistration : System.Web.UI.Page
    {
        private DataTable RegisteredStudentsTable
        {
            get
            {
                if (ViewState["RegTable"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("Name", typeof(string));
                    dt.Columns.Add("RollNo", typeof(string));
                    dt.Columns.Add("Age", typeof(string));
                    dt.Columns.Add("Email", typeof(string));
                    dt.Columns.Add("Mobile", typeof(string));
                    dt.Columns.Add("Status", typeof(string));
                    ViewState["RegTable"] = dt;
                }
                return (DataTable)ViewState["RegTable"];
            }
            set
            {
                ViewState["RegTable"] = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnRegister_Click(object sender, EventArgs e)
        {
            if (Page.IsValid)
            {
                string name = txtName.Text.Trim();
                string roll = txtRollNo.Text.Trim();
                string age = txtAge.Text.Trim() + " yrs";
                string email = txtEmail.Text.Trim();
                string mobile = txtMobile.Text.Trim();
                string status = "Verified & Registered";

                int rollInt;
                int ageInt;
                int.TryParse(roll, out rollInt);
                int.TryParse(age, out ageInt);

                // Save to SQL Server if CollegeDB is available
                DbHelper.TryExecuteNonQuery(
                    "INSERT INTO StudentRegistrationTbl (StudentName, RollNo, Age, Email, Mobile, Status) VALUES (@name, @roll, @age, @email, @mobile, @status)",
                    new SqlParameter("@name", name),
                    new SqlParameter("@roll", rollInt),
                    new SqlParameter("@age", ageInt),
                    new SqlParameter("@email", email),
                    new SqlParameter("@mobile", mobile),
                    new SqlParameter("@status", status)
                );

                // Add to table
                DataTable dt = RegisteredStudentsTable;
                dt.Rows.Add(name, roll, age, email, mobile, status);
                RegisteredStudentsTable = dt;

                // Render in Table format
                RenderTable();
                pnlSuccess.Visible = true;
            }
            else
            {
                pnlSuccess.Visible = false;
            }
        }

        private void RenderTable()
        {
            DataTable dt = RegisteredStudentsTable;
            StringBuilder sb = new StringBuilder();

            sb.Append("<div class='table-responsive'>");
            sb.Append("<table class='reg-table' border='1'>");
            sb.Append("<thead>");
            sb.Append("<tr>");
            sb.Append("<th>Roll No</th>");
            sb.Append("<th>Student Full Name</th>");
            sb.Append("<th>Age</th>");
            sb.Append("<th>Email Address</th>");
            sb.Append("<th>Mobile Number</th>");
            sb.Append("<th>Validation Status</th>");
            sb.Append("</tr>");
            sb.Append("</thead>");
            sb.Append("<tbody>");

            foreach (DataRow row in dt.Rows)
            {
                sb.Append("<tr>");
                sb.AppendFormat("<td><strong>{0}</strong></td>", Server.HtmlEncode(row["RollNo"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Name"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Age"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Email"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Mobile"].ToString()));
                sb.AppendFormat("<td><span style='background-color:#27ae60; color:#fff; padding:3px 8px; border-radius:3px; font-weight:bold;'>&#10004; {0}</span></td>", Server.HtmlEncode(row["Status"].ToString()));
                sb.Append("</tr>");
            }

            sb.Append("</tbody>");
            sb.Append("</table>");
            sb.Append("</div>");
            sb.AppendFormat("<p style='margin:10px 0 0 0; font-size:13px; color:#145a32;'>Total Verified Students in Table: <strong>{0}</strong></p>", dt.Rows.Count);

            lblSuccessMessage.Text = sb.ToString();
        }
    }
}
