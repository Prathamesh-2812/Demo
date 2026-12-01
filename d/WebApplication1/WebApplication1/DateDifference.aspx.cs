using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class DateDifference : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                calFromDate.SelectedDate = DateTime.Today;
                calToDate.SelectedDate = DateTime.Today.AddDays(7);
            }
        }

        protected void btnCalculate_Click(object sender, EventArgs e)
        {
            DateTime fromDate = calFromDate.SelectedDate;
            DateTime toDate = calToDate.SelectedDate;

            TimeSpan diff = toDate.Subtract(fromDate);
            int totalDays = Math.Abs((int)diff.TotalDays);

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO DateCalculationsTbl (FromDate, ToDate, TotalDays) VALUES (@from, @to, @days)",
                new SqlParameter("@from", fromDate.ToString("yyyy-MM-dd")),
                new SqlParameter("@to", toDate.ToString("yyyy-MM-dd")),
                new SqlParameter("@days", totalDays)
            );

            StringBuilder html = new StringBuilder();
            html.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            html.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>From Date:</td><td>{0}</td></tr>", fromDate.ToString("dd-MMMM-yyyy (dddd)"));
            html.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 6px 0;'><td style='font-weight:bold;'>To Date:</td><td>{0}</td></tr>", toDate.ToString("dd-MMMM-yyyy (dddd)"));
            html.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 6px 0;'><td style='font-weight:bold;'>Total Duration:</td><td><strong style='color:#2980b9; font-size:16px;'>{0} Day(s)</strong></td></tr>", totalDays);
            
            if (toDate < fromDate)
            {
                html.Append("<tr><td style='font-weight:bold; color:#e74c3c;'>Note:</td><td style='color:#e74c3c;'>To Date is earlier than From Date. Difference is calculated in absolute days.</td></tr>");
            }
            else
            {
                html.Append("<tr><td style='font-weight:bold; color:#27ae60;'>Status:</td><td style='color:#27ae60;'>Valid chronological date range selected.</td></tr>");
            }
            html.Append("</table>");

            lblResult.Text = html.ToString();
            pnlResult.Visible = true;
        }
    }
}
