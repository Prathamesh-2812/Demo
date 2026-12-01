using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class StateQueryView : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                if (ViewState["Counter"] == null)
                {
                    ViewState["Counter"] = 0;
                }
                UpdateViewStateDisplay();

                // Check for QueryString parameters in incoming request
                if (!string.IsNullOrEmpty(Request.QueryString["id"]))
                {
                    DisplayQueryStringData();
                }
            }
        }

        protected void btnIncrement_Click(object sender, EventArgs e)
        {
            int currentCount = ViewState["Counter"] != null ? (int)ViewState["Counter"] : 0;
            currentCount++;
            ViewState["Counter"] = currentCount;

            UpdateViewStateDisplay();
        }

        protected void btnResetView_Click(object sender, EventArgs e)
        {
            ViewState["Counter"] = 0;
            UpdateViewStateDisplay();
        }

        private void UpdateViewStateDisplay()
        {
            int count = (int)ViewState["Counter"];
            lblViewState.Text = string.Format("Current Button Click Count: <strong style='font-size:18px; color:#2980b9;'>{0}</strong> (Maintained across page PostBacks)", count);
        }

        protected void btnSendQuery_Click(object sender, EventArgs e)
        {
            string rawId = txtProdId.Text.Trim();
            string rawName = txtProdName.Text.Trim();
            int count = ViewState["Counter"] != null ? (int)ViewState["Counter"] : 0;

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO QueryStateLogsTbl (ItemID, ItemName, ViewStateCount) VALUES (@id, @name, @cnt)",
                new SqlParameter("@id", rawId),
                new SqlParameter("@name", rawName),
                new SqlParameter("@cnt", count)
            );

            string id = Server.UrlEncode(rawId);
            string name = Server.UrlEncode(rawName);
            string time = Server.UrlEncode(DateTime.Now.ToString("HH:mm:ss"));

            // Redirect with query string
            Response.Redirect(string.Format("StateQueryView.aspx?id={0}&name={1}&time={2}", id, name, time));
        }

        private void DisplayQueryStringData()
        {
            string id = Request.QueryString["id"];
            string name = Request.QueryString["name"];
            string time = Request.QueryString["time"];

            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #a9dfbf; padding: 5px 0;'><td style='font-weight:bold; width:35%;'>Raw Query String:</td><td><code>?{0}</code></td></tr>", Request.QueryString.ToString());
            sb.AppendFormat("<tr style='border-bottom:1px solid #a9dfbf; padding: 5px 0;'><td style='font-weight:bold;'>Key 'id':</td><td>{0}</td></tr>", Server.HtmlEncode(id));
            sb.AppendFormat("<tr style='border-bottom:1px solid #a9dfbf; padding: 5px 0;'><td style='font-weight:bold;'>Key 'name':</td><td>{0}</td></tr>", Server.HtmlEncode(name));
            sb.AppendFormat("<tr><td style='font-weight:bold; padding-top:5px;'>Key 'time':</td><td style='padding-top:5px;'>{0}</td></tr>", Server.HtmlEncode(time));
            sb.Append("</table>");

            txtProdId.Text = id;
            txtProdName.Text = name;

            lblQueryStringResult.Text = sb.ToString();
            pnlQueryString.Visible = true;
        }
    }
}
