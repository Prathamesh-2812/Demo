using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class StudentProfile : System.Web.UI.Page
    {
        private DataTable ProfileTable
        {
            get
            {
                if (ViewState["ProfileTable"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("RollNo", typeof(string));
                    dt.Columns.Add("Name", typeof(string));
                    dt.Columns.Add("Department", typeof(string));
                    dt.Columns.Add("Year", typeof(string));
                    ViewState["ProfileTable"] = dt;
                }
                return (DataTable)ViewState["ProfileTable"];
            }
            set { ViewState["ProfileTable"] = value; }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                // Modify Master Page control on page load
                Master.ActiveSectionText = "Student Profile";
            }
        }

        protected void btnSaveProfile_Click(object sender, EventArgs e)
        {
            string roll = string.IsNullOrEmpty(txtRoll.Text.Trim()) ? "101" : txtRoll.Text.Trim();
            string name = string.IsNullOrEmpty(txtName.Text.Trim()) ? "Student" : txtName.Text.Trim();
            string dept = ddlDept.SelectedValue;
            string year = ddlYear.SelectedValue;

            // Access & modify Master Page controls using MasterType property and FindControl
            Master.PortalBannerText = "Active Student: " + name + " (" + year + " - " + dept + ")";
            Label sectionLabel = (Label)Master.FindControl("lblActiveSection");
            if (sectionLabel != null)
            {
                sectionLabel.Text = "Student Profile Updated";
            }

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO PortalProfilesTbl (RollNo, StudentName, Department, AcademicYear) VALUES (@roll, @name, @dept, @yr)",
                new SqlParameter("@roll", roll),
                new SqlParameter("@name", name),
                new SqlParameter("@dept", dept),
                new SqlParameter("@yr", year)
            );

            DataTable dt = ProfileTable;
            dt.Rows.Add(roll, name, dept, year);
            ProfileTable = dt;

            StringBuilder sb = new StringBuilder();
            sb.Append("<table class='data-table' border='1'>");
            sb.Append("<thead><tr><th>Roll No</th><th>Student Name</th><th>Department</th><th>Year</th></tr></thead><tbody>");
            foreach (DataRow row in dt.Rows)
            {
                sb.AppendFormat("<tr><td><strong>{0}</strong></td><td>{1}</td><td>{2}</td><td>{3}</td></tr>",
                    Server.HtmlEncode(row["RollNo"].ToString()),
                    Server.HtmlEncode(row["Name"].ToString()),
                    Server.HtmlEncode(row["Department"].ToString()),
                    Server.HtmlEncode(row["Year"].ToString()));
            }
            sb.Append("</tbody></table>");

            lblProfileTable.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
