using System;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class ContentPage2 : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnReadMaster_Click(object sender, EventArgs e)
        {
            string currentMasterText = Master.MasterHeaderText;

            Label masterLbl = (Label)Master.FindControl("lblMasterHeaderInfo");
            string findControlText = masterLbl != null ? masterLbl.Text : "Not Found";

            lblDisplayResult.Text = "<p><strong>Value read from Master Page:</strong></p>" +
                "<ul>" +
                "<li>Via <code>Master.MasterHeaderText</code>: <span style='color:#2b6cb0; font-weight:bold;'>" + Server.HtmlEncode(currentMasterText) + "</span></li>" +
                "<li>Via <code>Master.FindControl(\"lblMasterHeaderInfo\")</code>: <span style='color:#319795; font-weight:bold;'>" + Server.HtmlEncode(findControlText) + "</span></li>" +
                "</ul>";
            pnlDisplay.Visible = true;
        }

        protected void btnSetAlert_Click(object sender, EventArgs e)
        {
            string alertMsg = "ATTENTION: Semester Final Exams Begin on Monday!";
            Master.MasterHeaderText = alertMsg;

            lblDisplayResult.Text = "<p style='color:#e53e3e;'><strong>Action Performed:</strong> Master Page Header was updated to an exam announcement:</p>" +
                "<blockquote style='border-left: 3px solid #e53e3e; margin: 5px 0; padding-left: 10px; font-weight:bold;'>" + Server.HtmlEncode(alertMsg) + "</blockquote>";
            pnlDisplay.Visible = true;
        }

        protected void btnResetMaster_Click(object sender, EventArgs e)
        {
            string defaultMsg = "Initial Master Header Status: All Systems Active";
            Master.MasterHeaderText = defaultMsg;

            lblDisplayResult.Text = "<p style='color:#4a5568;'><strong>Action Performed:</strong> Master Page Header control has been reset to its default state.</p>";
            pnlDisplay.Visible = true;
        }
    }
}
