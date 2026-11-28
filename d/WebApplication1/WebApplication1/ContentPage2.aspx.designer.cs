namespace WebApplication1
{
    public partial class ContentPage2
    {
        protected global::System.Web.UI.WebControls.Button btnReadMaster;
        protected global::System.Web.UI.WebControls.Button btnSetAlert;
        protected global::System.Web.UI.WebControls.Button btnResetMaster;
        protected global::System.Web.UI.WebControls.Panel pnlDisplay;
        protected global::System.Web.UI.WebControls.Label lblDisplayResult;

        public new WebApplication1.SiteMaster Master
        {
            get
            {
                return ((WebApplication1.SiteMaster)(base.Master));
            }
        }
    }
}
