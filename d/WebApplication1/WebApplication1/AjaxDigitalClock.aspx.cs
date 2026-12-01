using System;
using System.Data.SqlClient;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class AjaxDigitalClock : System.Web.UI.Page
    {
        private int Ticks
        {
            get
            {
                if (ViewState["Ticks"] == null)
                    ViewState["Ticks"] = 0;
                return (int)ViewState["Ticks"];
            }
            set
            {
                ViewState["Ticks"] = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!IsPostBack)
            {
                UpdateClock();
            }
        }

        protected void TimerClock_Tick(object sender, EventArgs e)
        {
            Ticks++;
            UpdateClock();
        }

        protected void ddlTimezone_SelectedIndexChanged(object sender, EventArgs e)
        {
            UpdateClock();
        }

        private void UpdateClock()
        {
            DateTime now = DateTime.UtcNow;
            string tz = ddlTimezone.SelectedValue;

            if (tz == "IST")
            {
                now = now.AddHours(5).AddMinutes(30);
            }
            else if (tz == "EST")
            {
                now = now.AddHours(-5);
            }

            lblDigitalClock.Text = now.ToString("HH:mm:ss") + " <span style='font-size:16px; color:#fbc531;'>" + tz + "</span>";
            lblTickCount.Text = string.Format("Asynchronous AJAX Ticks without full page reload: <strong>{0}</strong> | Date: {1}", Ticks, now.ToString("dd-MMM-yyyy"));
        }

        protected void btnLogTime_Click(object sender, EventArgs e)
        {
            string note = txtLogNote.Text.Trim();
            if (string.IsNullOrEmpty(note))
            {
                note = "System timestamp check";
            }

            DateTime now = DateTime.Now;

            DbHelper.TryExecuteNonQuery(
                "INSERT INTO AjaxClockLogsTbl (Note, Timezone) VALUES (@note, @tz)",
                new SqlParameter("@note", note),
                new SqlParameter("@tz", ddlTimezone.SelectedItem.Text)
            );

            StringBuilder sb = new StringBuilder();
            sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
            sb.AppendFormat("<tr style='border-bottom:1px solid #b3e5fc; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Recorded Note:</td><td>{0}</td></tr>", Server.HtmlEncode(note));
            sb.AppendFormat("<tr style='border-bottom:1px solid #b3e5fc; padding: 6px 0;'><td style='font-weight:bold;'>Timestamp:</td><td>{0}</td></tr>", now.ToString("dd-MMMM-yyyy hh:mm:ss tt"));
            sb.AppendFormat("<tr style='border-bottom:1px solid #b3e5fc; padding: 6px 0;'><td style='font-weight:bold;'>Selected Zone:</td><td>{0}</td></tr>", ddlTimezone.SelectedItem.Text);
            sb.Append("<tr><td style='font-weight:bold; padding-top:6px;'>PostBack Status:</td><td style='color:#0277bd; padding-top:6px;'>&#10004; Partial Page Update completed via UpdatePanel</td></tr>");
            sb.Append("</table>");

            lblLogResult.Text = sb.ToString();
            pnlResult.Visible = true;
        }
    }
}
