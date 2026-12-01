namespace WebApplication1
{
    public partial class Courses
    {
        protected global::System.Web.UI.WebControls.Label lblStudent;
        protected global::System.Web.UI.WebControls.TextBox txtStudent;
        protected global::System.Web.UI.WebControls.Label lblCourse;
        protected global::System.Web.UI.WebControls.DropDownList ddlCourse;
        protected global::System.Web.UI.WebControls.Button btnEnroll;
        protected global::System.Web.UI.WebControls.Panel pnlResult;
        protected global::System.Web.UI.WebControls.Label lblCoursesTable;

        public new WebApplication1.CollegePortalMaster Master
        {
            get { return ((WebApplication1.CollegePortalMaster)(base.Master)); }
        }
    }
}
