namespace WebApplication1
{
    public partial class Contact
    {
        protected global::System.Web.UI.WebControls.Label lblSender;
        protected global::System.Web.UI.WebControls.TextBox txtSender;
        protected global::System.Web.UI.WebControls.Label lblEmail;
        protected global::System.Web.UI.WebControls.TextBox txtEmail;
        protected global::System.Web.UI.WebControls.Label lblMessage;
        protected global::System.Web.UI.WebControls.TextBox txtMessage;
        protected global::System.Web.UI.WebControls.Button btnSend;
        protected global::System.Web.UI.WebControls.Panel pnlResult;
        protected global::System.Web.UI.WebControls.Label lblContactTable;

        public new WebApplication1.CollegePortalMaster Master
        {
            get { return ((WebApplication1.CollegePortalMaster)(base.Master)); }
        }
    }
}
