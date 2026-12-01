using System;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class CollegePortalMaster : System.Web.UI.MasterPage
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        public string PortalBannerText
        {
            get { return lblPortalBanner.Text; }
            set { lblPortalBanner.Text = value; }
        }

        public string ActiveSectionText
        {
            get { return lblActiveSection.Text; }
            set { lblActiveSection.Text = value; }
        }

        public Label BannerLabel
        {
            get { return lblPortalBanner; }
        }
    }
}
