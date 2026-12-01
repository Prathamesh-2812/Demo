using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class StudentAdmission : System.Web.UI.Page
    {
        private DataTable AdmissionTable
        {
            get
            {
                if (ViewState["AdmissionTable"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("Name", typeof(string));
                    dt.Columns.Add("Age", typeof(string));
                    dt.Columns.Add("Email", typeof(string));
                    dt.Columns.Add("Course", typeof(string));
                    dt.Columns.Add("Marks", typeof(string));
                    dt.Columns.Add("Status", typeof(string));
                    ViewState["AdmissionTable"] = dt;
                }
                return (DataTable)ViewState["AdmissionTable"];
            }
            set
            {
                ViewState["AdmissionTable"] = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnSubmit_Click(object sender, EventArgs e)
        {
            if (Page.IsValid)
            {
                int ageVal;
                int.TryParse(txtAge.Text.Trim(), out ageVal);

                // Save to SQL Server if CollegeDB is available
                DbHelper.TryExecuteNonQuery(
                    "INSERT INTO StudentAdmissionsTbl (StudentName, Age, Email, Course, Marks, Status) VALUES (@name, @age, @email, @course, @marks, @status)",
                    new SqlParameter("@name", txtName.Text.Trim()),
                    new SqlParameter("@age", ageVal),
                    new SqlParameter("@email", txtEmail.Text.Trim()),
                    new SqlParameter("@course", ddlCourse.SelectedValue),
                    new SqlParameter("@marks", txtMarks.Text.Trim() + "%"),
                    new SqlParameter("@status", "Admitted")
                );

                DataTable dt = AdmissionTable;
                dt.Rows.Add(
                    txtName.Text.Trim(),
                    txtAge.Text.Trim(),
                    txtEmail.Text.Trim(),
                    ddlCourse.SelectedValue,
                    txtMarks.Text.Trim() + "%",
                    "Admitted"
                );
                AdmissionTable = dt;

                RenderTable();
                pnlResult.Visible = true;
            }
            else
            {
                pnlResult.Visible = false;
            }
        }

        private void RenderTable()
        {
            DataTable dt = AdmissionTable;
            StringBuilder sb = new StringBuilder();

            sb.Append("<div class='table-responsive'>");
            sb.Append("<table class='admission-table' border='1'>");
            sb.Append("<thead><tr>");
            sb.Append("<th>Name</th><th>Age</th><th>Email</th><th>Course</th><th>Marks</th><th>Status</th>");
            sb.Append("</tr></thead><tbody>");

            foreach (DataRow row in dt.Rows)
            {
                sb.Append("<tr>");
                sb.AppendFormat("<td><strong>{0}</strong></td>", Server.HtmlEncode(row["Name"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Age"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Email"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Course"].ToString()));
                sb.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Marks"].ToString()));
                sb.AppendFormat("<td><span style='background-color:#27ae60; color:#fff; padding:2px 8px; border-radius:3px; font-weight:bold;'>&#10004; {0}</span></td>", Server.HtmlEncode(row["Status"].ToString()));
                sb.Append("</tr>");
            }

            sb.Append("</tbody></table></div>");
            lblResult.Text = sb.ToString();
        }

        protected void btnReset_Click(object sender, EventArgs e)
        {
            txtName.Text = string.Empty;
            txtAge.Text = string.Empty;
            txtEmail.Text = string.Empty;
            txtPassword.Text = string.Empty;
            txtConfirmPassword.Text = string.Empty;
            ddlCourse.SelectedIndex = 0;
            txtMarks.Text = string.Empty;
            pnlResult.Visible = false;
        }
    }
}
