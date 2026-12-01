using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;

namespace WebApplication1
{
    public partial class Courses : System.Web.UI.Page
    {
        private DataTable EnrolledTable
        {
            get
            {
                if (ViewState["EnrolledCourses"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("Student", typeof(string));
                    dt.Columns.Add("Code", typeof(string));
                    dt.Columns.Add("CourseName", typeof(string));
                    dt.Columns.Add("Credits", typeof(string));
                    ViewState["EnrolledCourses"] = dt;
                }
                return (DataTable)ViewState["EnrolledCourses"];
            }
            set { ViewState["EnrolledCourses"] = value; }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                Master.ActiveSectionText = "Courses";
            }
        }

        protected void btnEnroll_Click(object sender, EventArgs e)
        {
            string student = string.IsNullOrEmpty(txtStudent.Text.Trim()) ? "Student" : txtStudent.Text.Trim();
            string[] parts = ddlCourse.SelectedValue.Split('|');
            string courseName = parts[0];
            string code = parts.Length > 1 ? parts[1] : "";
            string credits = parts.Length > 2 ? parts[2] : "";

            // Modify Master Page control
            Master.PortalBannerText = "Enrolled: " + student + " in " + code;
            Master.ActiveSectionText = "Courses (Enrolled)";

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO PortalCoursesTbl (StudentName, CourseCode, CourseTitle, Credits) VALUES (@student, @code, @title, @credits)",
                new SqlParameter("@student", student),
                new SqlParameter("@code", code),
                new SqlParameter("@title", courseName),
                new SqlParameter("@credits", credits)
            );

            DataTable dt = EnrolledTable;
            dt.Rows.Add(student, code, courseName, credits);
            EnrolledTable = dt;

            StringBuilder sb = new StringBuilder();
            sb.Append("<table class='data-table' border='1'>");
            sb.Append("<thead><tr><th>Student Name</th><th>Course Code</th><th>Course Title</th><th>Credits</th></tr></thead><tbody>");
            foreach (DataRow row in dt.Rows)
            {
                sb.AppendFormat("<tr><td>{0}</td><td><strong>{1}</strong></td><td>{2}</td><td>{3}</td></tr>",
                    Server.HtmlEncode(row["Student"].ToString()),
                    Server.HtmlEncode(row["Code"].ToString()),
                    Server.HtmlEncode(row["CourseName"].ToString()),
                    Server.HtmlEncode(row["Credits"].ToString()));
            }
            sb.Append("</tbody></table>");

            lblCoursesTable.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
