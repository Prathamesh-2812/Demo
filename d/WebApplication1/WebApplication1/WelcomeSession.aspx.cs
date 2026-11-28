using System;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class WelcomeSession : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (Session["UserName"] != null)
            {
                StringBuilder sb = new StringBuilder();
                sb.AppendFormat("<h3 style='margin:0 0 10px 0; color:#1e8449;'>Welcome, {0}!</h3>", Session["UserName"]);
                sb.Append("<p style='margin:0; font-size:14px; color:#2c3e50;'>You are currently logged in with active session credentials:</p>");
                sb.Append("<ul style='margin-top:10px; font-size:14px; line-height:1.6;'>");
                sb.AppendFormat("<li><strong>Role:</strong> {0}</li>", Session["Role"]);
                sb.AppendFormat("<li><strong>Login Timestamp:</strong> {0}</li>", Session["LoginTime"]);
                sb.AppendFormat("<li><strong>Session ID:</strong> <code>{0}</code></li>", Session["SessionID"]);
                sb.Append("</ul>");

                lblWelcomeMessage.Text = sb.ToString();
            }
            else
            {
                lblWelcomeMessage.Text = "<p style='color:#c0392b;'><strong>No active session found!</strong> Please login first from the <a href='LoginSession.aspx'>Login Page</a>.</p>";
                btnLogout.Visible = false;
            }
        }

        protected void btnLogout_Click(object sender, EventArgs e)
        {
            Session.Clear();
            Session.Abandon();
            Response.Redirect("LoginSession.aspx");
        }
    }
}
