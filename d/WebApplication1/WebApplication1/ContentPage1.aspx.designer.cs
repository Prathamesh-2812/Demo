namespace WebApplication1
{
    public partial class ContentPage1
    {
        protected global::System.Web.UI.WebControls.Label lblInputMessage;
        protected global::System.Web.UI.WebControls.TextBox txtMasterMessageInput;
        protected global::System.Web.UI.WebControls.Button btnUpdateStronglyTyped;
        protected global::System.Web.UI.WebControls.Button btnUpdateFindControl;
        protected global::System.Web.UI.WebControls.Panel pnlConfirmation;
        protected global::System.Web.UI.WebControls.Label lblConfirmation;

        public new WebApplication1.SiteMaster Master
        {
            get
            {
                return ((WebApplication1.SiteMaster)(base.Master));
            }
        }
    }
}
