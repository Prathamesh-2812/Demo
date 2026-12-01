using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class MultiViewWizard : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnToAcademic_Click(object sender, EventArgs e)
        {
            mvRegistration.ActiveViewIndex = 1;
        }

        protected void btnBackToPersonal_Click(object sender, EventArgs e)
        {
            mvRegistration.ActiveViewIndex = 0;
        }

        protected void btnToConfirmation_Click(object sender, EventArgs e)
        {
            // Build Review Summary for View 3
            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 5px 0;'><td style='font-weight:bold; width:35%;'>Name:</td><td>{0}</td></tr>", Server.HtmlEncode(txtName.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 5px 0;'><td style='font-weight:bold;'>Gender:</td><td>{0}</td></tr>", rblGender.SelectedValue);
            sb.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 5px 0;'><td style='font-weight:bold;'>Email:</td><td>{0}</td></tr>", Server.HtmlEncode(txtEmail.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 5px 0;'><td style='font-weight:bold;'>College:</td><td>{0}</td></tr>", Server.HtmlEncode(txtCollege.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #ddd; padding: 5px 0;'><td style='font-weight:bold;'>Degree:</td><td>{0}</td></tr>", ddlDegree.SelectedItem.Text);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top: 5px;'>Percentage:</td><td style='padding-top: 5px;'>{0}%</td></tr>", Server.HtmlEncode(txtPercentage.Text));
            sb.Append("</table>");

            lblReviewDetails.Text = sb.ToString();
            mvRegistration.ActiveViewIndex = 2;
        }

        protected void btnBackToAcademic_Click(object sender, EventArgs e)
        {
            mvRegistration.ActiveViewIndex = 1;
        }

        protected void btnSubmitWizard_Click(object sender, EventArgs e)
        {
            DbHelper.TryExecuteNonQuery(
                "INSERT INTO MultiViewRegistrationsTbl (CandidateName, Gender, Email, College, Degree, Percentage) VALUES (@name, @gender, @email, @college, @deg, @pct)",
                new SqlParameter("@name", txtName.Text.Trim()),
                new SqlParameter("@gender", rblGender.SelectedValue),
                new SqlParameter("@email", txtEmail.Text.Trim()),
                new SqlParameter("@college", txtCollege.Text.Trim()),
                new SqlParameter("@deg", ddlDegree.SelectedItem.Text),
                new SqlParameter("@pct", txtPercentage.Text.Trim())
            );

            // Display below the form
            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #a3e4d7; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Candidate Name:</td><td>{0}</td></tr>", Server.HtmlEncode(txtName.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #a3e4d7; padding: 6px 0;'><td style='font-weight:bold;'>Gender:</td><td>{0}</td></tr>", rblGender.SelectedValue);
            sb.AppendFormat("<tr style='border-bottom:1px solid #a3e4d7; padding: 6px 0;'><td style='font-weight:bold;'>Email Address:</td><td>{0}</td></tr>", Server.HtmlEncode(txtEmail.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #a3e4d7; padding: 6px 0;'><td style='font-weight:bold;'>Institution:</td><td>{0}</td></tr>", Server.HtmlEncode(txtCollege.Text));
            sb.AppendFormat("<tr style='border-bottom:1px solid #a3e4d7; padding: 6px 0;'><td style='font-weight:bold;'>Degree Selected:</td><td>{0}</td></tr>", ddlDegree.SelectedItem.Text);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top: 6px;'>Score / Marks:</td><td style='padding-top: 6px;'>{0}%</td></tr>", Server.HtmlEncode(txtPercentage.Text));
            sb.Append("</table>");

            lblFinalResult.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
