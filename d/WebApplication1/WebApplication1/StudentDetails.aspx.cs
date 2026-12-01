using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class StudentDetails : System.Web.UI.Page
    {
        // Maintain a DataTable in ViewState to store all submitted student records in a real table
        private DataTable StudentsRecordsTable
        {
            get
            {
                if (ViewState["StudentsTable"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("RollNo", typeof(string));
                    dt.Columns.Add("Name", typeof(string));
                    dt.Columns.Add("Gender", typeof(string));
                    dt.Columns.Add("Course", typeof(string));
                    dt.Columns.Add("Hobbies", typeof(string));
                    dt.Columns.Add("Skills", typeof(string));
                    dt.Columns.Add("Address", typeof(string));
                    ViewState["StudentsTable"] = dt;
                }
                return (DataTable)ViewState["StudentsTable"];
            }
            set
            {
                ViewState["StudentsTable"] = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnSubmit_Click(object sender, EventArgs e)
        {
            // 1. RadioButton: Gender
            string gender = "Not Specified";
            if (rbMale.Checked)
            {
                gender = "Male";
            }
            else if (rbFemale.Checked)
            {
                gender = "Female";
            }
            else if (rbOther.Checked)
            {
                gender = "Other";
            }

            // 2. CheckBox: Hobbies
            StringBuilder hobbies = new StringBuilder();
            if (chkCoding.Checked) hobbies.Append("Coding, ");
            if (chkSports.Checked) hobbies.Append("Sports, ");
            if (chkMusic.Checked) hobbies.Append("Music, ");
            if (chkReading.Checked) hobbies.Append("Reading, ");

            string selectedHobbies = hobbies.Length > 0 
                ? hobbies.ToString().TrimEnd(' ', ',') 
                : "None";

            // 3. DropDownList: Course
            string selectedCourse = string.IsNullOrEmpty(ddlCourse.SelectedValue) 
                ? "Not Selected" 
                : ddlCourse.SelectedItem.Text;

            // 4. ListBox: Technical Skills
            StringBuilder skills = new StringBuilder();
            foreach (ListItem item in lstSkills.Items)
            {
                if (item.Selected)
                {
                    skills.Append(item.Text + ", ");
                }
            }
            string selectedSkills = skills.Length > 0 
                ? skills.ToString().TrimEnd(' ', ',') 
                : "None";

            string rollNo = string.IsNullOrEmpty(txtRollNo.Text.Trim()) ? "N/A" : txtRollNo.Text.Trim();
            string name = string.IsNullOrEmpty(txtName.Text.Trim()) ? "N/A" : txtName.Text.Trim();
            string address = string.IsNullOrEmpty(txtAddress.Text.Trim()) ? "N/A" : txtAddress.Text.Trim();

            // Save to SQL Server if CollegeDB is available
            DbHelper.TryExecuteNonQuery(
                "INSERT INTO StudentDetailsTbl (RollNo, StudentName, Gender, Course, Hobbies, Skills, Address) VALUES (@roll, @name, @gender, @course, @hobbies, @skills, @addr)",
                new SqlParameter("@roll", rollNo),
                new SqlParameter("@name", name),
                new SqlParameter("@gender", gender),
                new SqlParameter("@course", selectedCourse),
                new SqlParameter("@hobbies", selectedHobbies),
                new SqlParameter("@skills", selectedSkills),
                new SqlParameter("@addr", address)
            );

            // Add the new student record to the table
            DataTable dt = StudentsRecordsTable;
            dt.Rows.Add(rollNo, name, gender, selectedCourse, selectedHobbies, selectedSkills, address);
            StudentsRecordsTable = dt;

            // Render all submitted records in a structured HTML Data Table
            RenderStudentsTable();
            pnlResult.Visible = true;
        }

        private void RenderStudentsTable()
        {
            DataTable dt = StudentsRecordsTable;
            StringBuilder html = new StringBuilder();

            html.Append("<div class='table-responsive'>");
            html.Append("<table class='student-table' border='1'>");
            html.Append("<thead>");
            html.Append("<tr>");
            html.Append("<th style='width:8%;'>Roll No</th>");
            html.Append("<th style='width:18%;'>Student Name</th>");
            html.Append("<th style='width:10%;'>Gender</th>");
            html.Append("<th style='width:18%;'>Course / Branch</th>");
            html.Append("<th style='width:15%;'>Hobbies</th>");
            html.Append("<th style='width:15%;'>Technical Skills</th>");
            html.Append("<th style='width:16%;'>Address</th>");
            html.Append("</tr>");
            html.Append("</thead>");
            html.Append("<tbody>");

            foreach (DataRow row in dt.Rows)
            {
                html.Append("<tr>");
                html.AppendFormat("<td><strong>{0}</strong></td>", Server.HtmlEncode(row["RollNo"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Name"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Gender"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Course"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Hobbies"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Skills"].ToString()));
                html.AppendFormat("<td>{0}</td>", Server.HtmlEncode(row["Address"].ToString()).Replace("\n", "<br/>"));
                html.Append("</tr>");
            }

            html.Append("</tbody>");
            html.Append("</table>");
            html.Append("</div>");
            html.AppendFormat("<p style='margin:10px 0 0 0; font-size:13px; color:#555;'>Total Student Records Displayed in Table: <strong>{0}</strong></p>", dt.Rows.Count);

            lblResult.Text = html.ToString();
        }

        protected void btnReset_Click(object sender, EventArgs e)
        {
            txtRollNo.Text = string.Empty;
            txtName.Text = string.Empty;
            txtAddress.Text = string.Empty;
            rbMale.Checked = true;
            rbFemale.Checked = false;
            rbOther.Checked = false;
            chkCoding.Checked = false;
            chkSports.Checked = false;
            chkMusic.Checked = false;
            chkReading.Checked = false;
            ddlCourse.SelectedIndex = 0;
            lstSkills.ClearSelection();
        }
    }
}
