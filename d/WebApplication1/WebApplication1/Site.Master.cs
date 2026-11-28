using System;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class SiteMaster : System.Web.UI.MasterPage
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        // Public property to expose Master Page Label control to Content Pages
        public Label MasterHeaderLabel
        {
            get { return lblMasterHeaderInfo; }
        }

        // Public property to read / set Master Page Header Text directly
        public string MasterHeaderText
        {
            get { return lblMasterHeaderInfo.Text; }
            set { lblMasterHeaderInfo.Text = value; }
        }
    }
}
