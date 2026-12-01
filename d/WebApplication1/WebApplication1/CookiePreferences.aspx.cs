using System;
using System.Data.SqlClient;
using System.Text;
using System.Web;
using System.Web.UI;

namespace WebApplication1
{
    public partial class CookiePreferences : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                ReadAndApplyCookie();
            }
        }

        protected void btnSaveCookie_Click(object sender, EventArgs e)
        {
            string userName = txtName.Text.Trim();
            if (string.IsNullOrEmpty(userName)) userName = "Visitor";
            string selectedColor = ddlTheme.SelectedValue;
            int expiryDays = int.Parse(ddlExpiry.SelectedValue);

            // Create Multi-valued HttpCookie
            HttpCookie userCookie = new HttpCookie("UserProfileCookie");
            userCookie["UserName"] = userName;
            userCookie["ThemeColor"] = selectedColor;
            userCookie["SavedAt"] = DateTime.Now.ToString("dd-MM-yyyy hh:mm:ss tt");

            if (expiryDays > 0)
            {
                userCookie.Expires = DateTime.Now.AddDays(expiryDays);
            }

            Response.Cookies.Add(userCookie);

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO CookiePreferencesTbl (UserName, ThemeColor, ExpiryDays) VALUES (@user, @color, @days)",
                new SqlParameter("@user", userName),
                new SqlParameter("@color", selectedColor),
                new SqlParameter("@days", expiryDays)
            );

            // Apply selected color
            pageBody.Attributes["style"] = "background-color: " + selectedColor + ";";

            // Display Cookie Data
            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Cookie Name:</td><td>{0}</td></tr>", userCookie.Name);
            sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold;'>Stored User Name:</td><td>{0}</td></tr>", Server.HtmlEncode(userName));
            sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold;'>Theme Color Value:</td><td><code>{0}</code></td></tr>", selectedColor);
            sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold;'>Created / Updated At:</td><td>{0}</td></tr>", userCookie["SavedAt"]);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:6px;'>Expires:</td><td style='padding-top:6px;'>{0}</td></tr>", expiryDays > 0 ? userCookie.Expires.ToString("dd-MMM-yyyy hh:mm:ss tt") : "End of Browser Session (Non-Persistent)");
            sb.Append("</table>");

            lblCookieResult.Text = sb.ToString();
            pnlResult.Visible = true;
        }

        protected void btnClearCookie_Click(object sender, EventArgs e)
        {
            if (Request.Cookies["UserProfileCookie"] != null)
            {
                HttpCookie deadCookie = new HttpCookie("UserProfileCookie");
                deadCookie.Expires = DateTime.Now.AddDays(-1);
                Response.Cookies.Add(deadCookie);
            }

            txtName.Text = string.Empty;
            ddlTheme.SelectedIndex = 0;
            pageBody.Attributes["style"] = "background-color: #f4f7f6;";
            lblCookieResult.Text = "<span style='color:#c0392b; font-weight:bold;'>Cookie 'UserProfileCookie' has been cleared/deleted from the browser.</span>";
            pnlResult.Visible = true;
        }

        private void ReadAndApplyCookie()
        {
            HttpCookie reqCookie = Request.Cookies["UserProfileCookie"];
            if (reqCookie != null)
            {
                string userName = reqCookie["UserName"] ?? "";
                string themeColor = reqCookie["ThemeColor"] ?? "#f4f7f6";
                string savedAt = reqCookie["SavedAt"] ?? "";

                txtName.Text = userName;
                if (ddlTheme.Items.FindByValue(themeColor) != null)
                {
                    ddlTheme.SelectedValue = themeColor;
                }
                pageBody.Attributes["style"] = "background-color: " + themeColor + ";";

                StringBuilder sb = new StringBuilder();
                sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Cookie Status:</td><td><strong style='color:green;'>Active Cookie Read from Browser</strong></td></tr>");
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold;'>Welcome Back:</td><td>{0}</td></tr>", Server.HtmlEncode(userName));
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5cba7; padding: 6px 0;'><td style='font-weight:bold;'>Applied Background:</td><td><code>{0}</code></td></tr>", themeColor);
                sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:6px;'>Saved On:</td><td style='padding-top:6px;'>{0}</td></tr>", savedAt);
                sb.Append("</table>");

                lblCookieResult.Text = sb.ToString();
                pnlResult.Visible = true;
            }
        }
    }
}
