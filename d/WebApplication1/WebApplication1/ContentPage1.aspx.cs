using System;
using System.Data.SqlClient;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class ContentPage1 : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        // Method 1: Using Strongly-Typed Property via <%@ MasterType VirtualPath="~/Site.Master" %>
        protected void btnUpdateStronglyTyped_Click(object sender, EventArgs e)
        {
            string newMsg = txtMasterMessageInput.Text.Trim();
            if (string.IsNullOrEmpty(newMsg))
            {
                newMsg = "Updated from Content Page 1 (Strongly-Typed)";
            }

            Master.MasterHeaderText = newMsg;

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO MasterPageLogsTbl (PageName, BannerText) VALUES (@page, @text)",
                new SqlParameter("@page", "ContentPage1 (MasterType)"),
                new SqlParameter("@text", newMsg)
            );

            lblConfirmation.Text = "<strong>Success (Method 1):</strong> Master Page header label updated using <code>Master.MasterHeaderText</code> to: <span style='color:#2b6cb0; font-weight:bold;'>" + Server.HtmlEncode(newMsg) + "</span>";
            pnlConfirmation.Visible = true;
        }

        // Method 2: Using Master.FindControl("lblMasterHeaderInfo")
        protected void btnUpdateFindControl_Click(object sender, EventArgs e)
        {
            string newMsg = txtMasterMessageInput.Text.Trim();
            if (string.IsNullOrEmpty(newMsg))
            {
                newMsg = "Updated from Content Page 1 (FindControl)";
            }

            Label masterLabel = (Label)Master.FindControl("lblMasterHeaderInfo");
            if (masterLabel != null)
            {
                masterLabel.Text = newMsg;
                DbHelper.TryExecuteNonQuery(
                    "INSERT INTO MasterPageLogsTbl (PageName, BannerText) VALUES (@page, @text)",
                    new SqlParameter("@page", "ContentPage1 (FindControl)"),
                    new SqlParameter("@text", newMsg)
                );
                lblConfirmation.Text = "<strong>Success (Method 2):</strong> Master Page header label updated using <code>Master.FindControl(\"lblMasterHeaderInfo\")</code> to: <span style='color:#805ad5; font-weight:bold;'>" + Server.HtmlEncode(newMsg) + "</span>";
                pnlConfirmation.Visible = true;
            }
            else
            {
                lblConfirmation.Text = "Error: Could not locate 'lblMasterHeaderInfo' in Master Page.";
                pnlConfirmation.Visible = true;
            }
        }
    }
}
