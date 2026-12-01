using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class AdRotatorDemo : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void ddlCategory_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (!string.IsNullOrEmpty(ddlCategory.SelectedValue))
            {
                AdRotator1.KeywordFilter = ddlCategory.SelectedValue;
            }
            else
            {
                AdRotator1.KeywordFilter = string.Empty;
            }
        }

        protected void btnRefresh_Click(object sender, EventArgs e)
        {
            // Trigger PostBack to load a new ad
        }

        protected void AdRotator1_AdCreated(object sender, AdCreatedEventArgs e)
        {
            string kw = string.IsNullOrEmpty(AdRotator1.KeywordFilter) ? "All" : AdRotator1.KeywordFilter;
            DbHelper.TryExecuteNonQuery(
                "INSERT INTO AdImpressionsTbl (AlternateText, NavigateUrl, KeywordFilter) VALUES (@alt, @url, @kw)",
                new SqlParameter("@alt", e.AlternateText ?? string.Empty),
                new SqlParameter("@url", e.NavigateUrl ?? string.Empty),
                new SqlParameter("@kw", kw)
            );

            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #f9e79f; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Alternate Text:</td><td>{0}</td></tr>", e.AlternateText);
            sb.AppendFormat("<tr style='border-bottom:1px solid #f9e79f; padding: 6px 0;'><td style='font-weight:bold;'>Target Navigate URL:</td><td><a href='{0}' target='_blank' style='color:#d35400;'>{0}</a></td></tr>", e.NavigateUrl);
            sb.AppendFormat("<tr style='border-bottom:1px solid #f9e79f; padding: 6px 0;'><td style='font-weight:bold;'>Image Source:</td><td>{0}</td></tr>", e.ImageUrl);
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top: 6px;'>Active Keyword Filter:</td><td style='padding-top: 6px;'>{0}</td></tr>", string.IsNullOrEmpty(AdRotator1.KeywordFilter) ? "None (Displaying All)" : AdRotator1.KeywordFilter);
            sb.Append("</table>");

            lblAdDetails.Text = sb.ToString();
        }
    }
}
