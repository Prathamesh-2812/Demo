using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class UserControlDemo : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            // Subscribe to UserControl event
            ctlLogin.LoginSubmitted += new EventHandler(ctlLogin_LoginSubmitted);
        }

        private void ctlLogin_LoginSubmitted(object sender, EventArgs e)
        {
            string username = ctlLogin.Username;
            string passwordMasked = new string('*', ctlLogin.Password.Length);

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO UserControlLoginsTbl (Username, PasswordLength) VALUES (@user, @len)",
                new SqlParameter("@user", username),
                new SqlParameter("@len", ctlLogin.Password.Length)
            );

            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #dcdde1; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Extracted Username:</td><td><strong>{0}</strong></td></tr>", Server.HtmlEncode(username));
            sb.AppendFormat("<tr style='border-bottom:1px solid #dcdde1; padding: 6px 0;'><td style='font-weight:bold;'>Password Length:</td><td>{0} characters ({1})</td></tr>", ctlLogin.Password.Length, passwordMasked);
            sb.AppendFormat("<tr style='border-bottom:1px solid #dcdde1; padding: 6px 0;'><td style='font-weight:bold;'>User Control Source:</td><td><code>~/LoginControl.ascx</code></td></tr>", ctlLogin.Title);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:6px;'>Submission Timestamp:</td><td style='padding-top:6px;'>{0}</td></tr>", DateTime.Now.ToString("dd-MMM-yyyy hh:mm:ss tt"));
            sb.Append("</table>");

            lblResult.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
