using System;
using System.Data;
using System.Text;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class GridViewPagingSearch : System.Web.UI.Page
    {
        private DataTable StudentData
        {
            get
            {
                if (ViewState["StudentList"] == null)
                {
                    DataTable dt = DbHelper.TryGetDataTable("SELECT RollNo, StudentName AS Name, Course, Marks, Grade FROM Students ORDER BY StudentID ASC");
                    if (dt == null || dt.Rows.Count == 0)
                    {
                        dt = new DataTable();
                        dt.Columns.Add("RollNo", typeof(int));
                        dt.Columns.Add("Name", typeof(string));
                        dt.Columns.Add("Course", typeof(string));
                        dt.Columns.Add("Marks", typeof(double));
                        dt.Columns.Add("Grade", typeof(string));

                        dt.Rows.Add(101, "Sachin Tendulkar", "Computer Engineering", 92.5, "A+");
                        dt.Rows.Add(102, "Rohit Sharma", "Information Technology", 85.0, "A");
                        dt.Rows.Add(103, "Virat Kohli", "Computer Engineering", 88.0, "A");
                        dt.Rows.Add(104, "MS Dhoni", "Mechanical Engineering", 95.0, "O");
                        dt.Rows.Add(105, "Hardik Pandya", "Electronics", 76.5, "B+");
                        dt.Rows.Add(106, "Jasprit Bumrah", "Information Technology", 89.0, "A");
                        dt.Rows.Add(107, "Ravindra Jadeja", "Civil Engineering", 81.0, "A");
                        dt.Rows.Add(108, "Shubman Gill", "Computer Engineering", 87.5, "A");
                    }
                    ViewState["StudentList"] = dt;
                }
                return (DataTable)ViewState["StudentList"];
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                BindGrid();
            }
        }

        private void BindGrid(string searchKeyword = "")
        {
            DataTable dt = StudentData;
            DataView dv = dt.DefaultView;

            if (!string.IsNullOrEmpty(searchKeyword))
            {
                // Filter by name or course
                dv.RowFilter = string.Format("Name LIKE '%{0}%' OR Course LIKE '%{0}%'", searchKeyword.Replace("'", "''"));
            }
            else
            {
                dv.RowFilter = string.Empty;
            }

            lblRecordCount.Text = string.Format("Total Records Found: {0}", dv.Count);
            gvStudents.DataSource = dv;
            gvStudents.DataBind();
        }

        protected void btnSearch_Click(object sender, EventArgs e)
        {
            gvStudents.PageIndex = 0;
            BindGrid(txtSearch.Text.Trim());
            pnlSelectedRow.Visible = false;
        }

        protected void btnReset_Click(object sender, EventArgs e)
        {
            txtSearch.Text = string.Empty;
            gvStudents.PageIndex = 0;
            BindGrid();
            pnlSelectedRow.Visible = false;
        }

        protected void gvStudents_PageIndexChanging(object sender, GridViewPageEventArgs e)
        {
            gvStudents.PageIndex = e.NewPageIndex;
            BindGrid(txtSearch.Text.Trim());
            pnlSelectedRow.Visible = false;
        }

        protected void gvStudents_SelectedIndexChanged(object sender, EventArgs e)
        {
            GridViewRow row = gvStudents.SelectedRow;
            if (row != null)
            {
                string roll = row.Cells[0].Text;
                string name = row.Cells[1].Text;
                string course = row.Cells[2].Text;
                string marks = row.Cells[3].Text;
                string grade = row.Cells[4].Text;

                StringBuilder sb = new StringBuilder();
                sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
                sb.AppendFormat("<tr style='border-bottom:1px solid #c8e6c9; padding: 5px 0;'><td style='font-weight:bold; width:30%;'>Roll Number:</td><td>{0}</td></tr>", roll);
                sb.AppendFormat("<tr style='border-bottom:1px solid #c8e6c9; padding: 5px 0;'><td style='font-weight:bold;'>Student Name:</td><td><strong>{0}</strong></td></tr>", name);
                sb.AppendFormat("<tr style='border-bottom:1px solid #c8e6c9; padding: 5px 0;'><td style='font-weight:bold;'>Enrolled Course:</td><td>{0}</td></tr>", course);
                sb.AppendFormat("<tr style='border-bottom:1px solid #c8e6c9; padding: 5px 0;'><td style='font-weight:bold;'>Aggregate Marks:</td><td>{0}%</td></tr>", marks);
                sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:5px;'>Performance Grade:</td><td style='padding-top:5px;'><span style='background-color:#27ae60; color:white; padding:2px 8px; border-radius:3px;'>{0}</span></td></tr>", grade);
                sb.Append("</table>");

                lblSelectedDetails.Text = sb.ToString();
                pnlSelectedRow.Visible = true;
            }
        }
    }
}
