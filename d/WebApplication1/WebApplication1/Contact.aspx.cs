using System;
using System.Data;
using System.Data.SqlClient;
using System.Text;

namespace WebApplication1
{
    public partial class Contact : System.Web.UI.Page
    {
        private DataTable InquiryTable
        {
            get
            {
                if (ViewState["InquiryTable"] == null)
                {
                    DataTable dt = new DataTable();
                    dt.Columns.Add("Name", typeof(string));
                    dt.Columns.Add("Email", typeof(string));
                    dt.Columns.Add("Message", typeof(string));
                    dt.Columns.Add("SentAt", typeof(string));
                    ViewState["InquiryTable"] = dt;
                }
                return (DataTable)ViewState["InquiryTable"];
            }
            set { ViewState["InquiryTable"] = value; }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                Master.ActiveSectionText = "Contact";
            }
        }

        protected void btnSend_Click(object sender, EventArgs e)
        {
            string name = string.IsNullOrEmpty(txtSender.Text.Trim()) ? "Visitor" : txtSender.Text.Trim();
            string email = string.IsNullOrEmpty(txtEmail.Text.Trim()) ? "N/A" : txtEmail.Text.Trim();
            string msg = string.IsNullOrEmpty(txtMessage.Text.Trim()) ? "General Inquiry" : txtMessage.Text.Trim();

            // Modify Master Page control
            Master.PortalBannerText = "Inquiry Received from " + name;
            Master.ActiveSectionText = "Contact (Submitted)";

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO PortalContactsTbl (SenderName, Email, Message) VALUES (@name, @email, @msg)",
                new SqlParameter("@name", name),
                new SqlParameter("@email", email),
                new SqlParameter("@msg", msg)
            );

            DataTable dt = InquiryTable;
            dt.Rows.Add(name, email, msg, DateTime.Now.ToString("hh:mm:ss tt"));
            InquiryTable = dt;

            StringBuilder sb = new StringBuilder();
            sb.Append("<table class='data-table' border='1'>");
            sb.Append("<thead><tr><th>Name</th><th>Email</th><th>Message</th><th>Time</th></tr></thead><tbody>");
            foreach (DataRow row in dt.Rows)
            {
                sb.AppendFormat("<tr><td><strong>{0}</strong></td><td>{1}</td><td>{2}</td><td>{3}</td></tr>",
                    Server.HtmlEncode(row["Name"].ToString()),
                    Server.HtmlEncode(row["Email"].ToString()),
                    Server.HtmlEncode(row["Message"].ToString()),
                    Server.HtmlEncode(row["SentAt"].ToString()));
            }
            sb.Append("</tbody></table>");

            lblContactTable.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
