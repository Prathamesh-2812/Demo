using System;
using System.Web.UI;

namespace WebApplication1
{
    public partial class LoginControl : System.Web.UI.UserControl
    {
        // Custom Event delegate to notify host Web Form page
        public event EventHandler LoginSubmitted;

        public string Title
        {
            get { return lblTitle.Text; }
            set { lblTitle.Text = value; }
        }

        public string Username
        {
            get { return txtUsername.Text.Trim(); }
            set { txtUsername.Text = value; }
        }

        public string Password
        {
            get { return txtPassword.Text; }
        }

        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnUserControlLogin_Click(object sender, EventArgs e)
        {
            if (LoginSubmitted != null)
            {
                LoginSubmitted(this, EventArgs.Empty);
            }
        }
    }
}
