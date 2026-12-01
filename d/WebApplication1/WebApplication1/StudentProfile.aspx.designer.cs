namespace WebApplication1
{
    public partial class StudentProfile
    {
        protected global::System.Web.UI.WebControls.Label lblRoll;
        protected global::System.Web.UI.WebControls.TextBox txtRoll;
        protected global::System.Web.UI.WebControls.Label lblName;
        protected global::System.Web.UI.WebControls.TextBox txtName;
        protected global::System.Web.UI.WebControls.Label lblDept;
        protected global::System.Web.UI.WebControls.DropDownList ddlDept;
        protected global::System.Web.UI.WebControls.Label lblYear;
        protected global::System.Web.UI.WebControls.DropDownList ddlYear;
        protected global::System.Web.UI.WebControls.Button btnSaveProfile;
        protected global::System.Web.UI.WebControls.Panel pnlResult;
        protected global::System.Web.UI.WebControls.Label lblProfileTable;

        public new WebApplication1.CollegePortalMaster Master
        {
            get { return ((WebApplication1.CollegePortalMaster)(base.Master)); }
        }
    }
}
