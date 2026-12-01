using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class LoginSession : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack && Session["UserName"] != null)
            {
                DisplaySessionInfo();
            }
        }

        protected void btnLogin_Click(object sender, EventArgs e)
        {
            string username = txtUsername.Text.Trim();
            string role = ddlRole.SelectedValue;

            if (string.IsNullOrEmpty(username))
            {
                username = "GuestUser";
            }

            // Store user details in Session
            Session["UserName"] = username;
            Session["Role"] = role;
            Session["LoginTime"] = DateTime.Now.ToString("dd-MM-yyyy hh:mm:ss tt");
            Session["SessionID"] = Session.SessionID;

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO UserSessionsTbl (Username, UserRole, SessionID, LoginTime) VALUES (@user, @role, @sid, @ltime)",
                new SqlParameter("@user", username),
                new SqlParameter("@role", role),
                new SqlParameter("@sid", Session.SessionID),
                new SqlParameter("@ltime", Session["LoginTime"].ToString())
            );

            DisplaySessionInfo();
        }

        private void DisplaySessionInfo()
        {
            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #aed6f1; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Logged In User:</td><td>{0}</td></tr>", Session["UserName"]);
            sb.AppendFormat("<tr style='border-bottom:1px solid #aed6f1; padding: 6px 0;'><td style='font-weight:bold;'>Assigned Role:</td><td>{0}</td></tr>", Session["Role"]);
            sb.AppendFormat("<tr style='border-bottom:1px solid #aed6f1; padding: 6px 0;'><td style='font-weight:bold;'>Login Timestamp:</td><td>{0}</td></tr>", Session["LoginTime"]);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:6px;'>ASP.NET Session ID:</td><td style='padding-top:6px; font-family:monospace;'>{0}</td></tr>", Session["SessionID"]);
            sb.Append("</table>");

            lblSessionDetails.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
