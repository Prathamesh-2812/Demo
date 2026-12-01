using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class ValidationCompareCustom : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        // Server-Side Validation for CustomValidator
        protected void cvSecurityPin_ServerValidate(object source, ServerValidateEventArgs args)
        {
            int num;
            if (int.TryParse(args.Value, out num) && num > 0 && num % 2 == 0)
            {
                args.IsValid = true;
            }
            else
            {
                args.IsValid = false;
            }
        }

        protected void btnSubmit_Click(object sender, EventArgs e)
        {
            if (Page.IsValid)
            {
                int pinVal;
                int.TryParse(txtSecurityPin.Text.Trim(), out pinVal);

                DbHelper.TryExecuteNonQuery(
                    "INSERT INTO ValidatedUsersTbl (Username, SecurityPin, Status) VALUES (@user, @pin, @status)",
                    new SqlParameter("@user", txtUserId.Text.Trim()),
                    new SqlParameter("@pin", pinVal),
                    new SqlParameter("@status", "Validated")
                );

                StringBuilder sb = new StringBuilder();
                sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5b7b1; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Username / User ID:</td><td>{0}</td></tr>", Server.HtmlEncode(txtUserId.Text));
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5b7b1; padding: 6px 0;'><td style='font-weight:bold;'>Password Verification:</td><td><span style='color:green; font-weight:bold;'>&#10004; Matches Confirm Password</span></td></tr>");
                sb.AppendFormat("<tr style='border-bottom:1px solid #f5b7b1; padding: 6px 0;'><td style='font-weight:bold;'>Security PIN:</td><td>{0} (<span style='color:green;'>Verified Even Integer</span>)</td></tr>", Server.HtmlEncode(txtSecurityPin.Text));
                sb.Append("<tr><td style='font-weight:bold; padding-top:6px;'>Validation Summary:</td><td style='color:#196f3d; padding-top:6px;'>All CompareValidator &amp; CustomValidator checks passed.</td></tr>");
                sb.Append("</table>");

                lblResult.Text = sb.ToString();
                pnlResult.Visible = true;
            }
            else
            {
                pnlResult.Visible = false;
            }
        }
    }
}
