using System;
using System.Data;
using System.Text;

namespace WebApplication1
{
    public partial class Results : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                Master.ActiveSectionText = "Results";
                BindResults(string.Empty);
            }
        }

        protected void btnViewResult_Click(object sender, EventArgs e)
        {
            string roll = txtRollSearch.Text.Trim();
            BindResults(roll);

            // Modify Master Page control
            Master.PortalBannerText = string.IsNullOrEmpty(roll)
                ? "Viewing All Semester Results"
                : "Result Checked for Roll No: " + roll;
            Master.ActiveSectionText = "Results";
        }

        private void BindResults(string rollFilter)
        {
            DataTable dt = DbHelper.TryGetDataTable("SELECT RollNo, StudentName AS Name, Subject, Marks, Grade FROM PortalResultsTbl ORDER BY ResultID ASC");
            if (dt == null || dt.Rows.Count == 0)
            {
                dt = new DataTable();
                dt.Columns.Add("RollNo", typeof(string));
                dt.Columns.Add("Name", typeof(string));
                dt.Columns.Add("Subject", typeof(string));
                dt.Columns.Add("Marks", typeof(int));
                dt.Columns.Add("Grade", typeof(string));

                dt.Rows.Add("101", "Sachin Tendulkar", "ASP.NET Web Forms", 92, "A+");
                dt.Rows.Add("102", "Rohit Sharma", "ASP.NET Web Forms", 85, "A");
                dt.Rows.Add("103", "Pooja Patil", "ASP.NET Web Forms", 88, "A");
            }

            DataView dv = dt.DefaultView;
            if (!string.IsNullOrEmpty(rollFilter))
            {
                dv.RowFilter = "RollNo = '" + rollFilter.Replace("'", "''") + "'";
            }

            StringBuilder sb = new StringBuilder();
            if (dv.Count == 0)
            {
                sb.Append("<p style='color:#c53030; font-weight:bold;'>No result found for Roll No: " + Server.HtmlEncode(rollFilter) + "</p>");
            }
            else
            {
                sb.Append("<table class='data-table' border='1'>");
                sb.Append("<thead><tr><th>Roll No</th><th>Student Name</th><th>Subject</th><th>Marks (%)</th><th>Grade</th></tr></thead><tbody>");
                foreach (DataRowView row in dv)
                {
                    sb.AppendFormat("<tr><td><strong>{0}</strong></td><td>{1}</td><td>{2}</td><td>{3}%</td><td><strong>{4}</strong></td></tr>",
                        row["RollNo"], row["Name"], row["Subject"], row["Marks"], row["Grade"]);
                }
                sb.Append("</tbody></table>");
            }

            lblResultsTable.Text = sb.ToString();
        }
    }
}
