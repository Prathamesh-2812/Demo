<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="MultiViewWizard.aspx.cs" Inherits="WebApplication1.MultiViewWizard" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>MultiView Registration Wizard</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 720px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }
        h2 {
            color: #2c3e50;
            margin-top: 0;
            border-bottom: 2px solid #16a085;
            padding-bottom: 10px;
        }
        .step-header {
            background-color: #e8f8f5;
            padding: 10px 15px;
            border-radius: 4px;
            font-weight: 600;
            color: #117864;
            margin-bottom: 20px;
        }
        .form-group {
            margin-bottom: 16px;
        }
        .form-group label {
            display: block;
            margin-bottom: 6px;
            font-weight: 600;
            color: #34495e;
            font-size: 14px;
        }
        .form-control {
            width: 100%;
            padding: 9px 12px;
            border: 1px solid #ccd1d9;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .btn {
            background-color: #16a085;
            color: white;
            padding: 9px 22px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 10px;
        }
        .btn:hover {
            background-color: #117864;
        }
        .btn-prev {
            background-color: #95a5a6;
        }
        .btn-prev:hover {
            background-color: #7f8c8d;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #e8f8f5;
            border-left: 5px solid #16a085;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #117864;
            border-bottom: 1px solid #a3e4d7;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>MultiView Registration Wizard</h2>
            <p style="color: #666; font-size: 14px;">Multi-step student registration demonstrating ASP.NET <code>MultiView</code> and <code>View</code> controls.</p>

            <asp:MultiView ID="mvRegistration" runat="server" ActiveViewIndex="0">
                <!-- VIEW 1: Personal Details -->
                <asp:View ID="viewPersonal" runat="server">
                    <div class="step-header">Step 1 of 3: Personal Information</div>
                    <div class="form-group">
                        <asp:Label ID="lblName" runat="server" Text="Candidate Full Name:"></asp:Label>
                        <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter Full Name"></asp:TextBox>
                    </div>
                    <div class="form-group">
                        <asp:Label ID="lblGender" runat="server" Text="Gender:"></asp:Label>
                        <asp:RadioButtonList ID="rblGender" runat="server" RepeatDirection="Horizontal">
                            <asp:ListItem Text="Male" Value="Male" Selected="True" />
                            <asp:ListItem Text="Female" Value="Female" />
                            <asp:ListItem Text="Other" Value="Other" />
                        </asp:RadioButtonList>
                    </div>
                    <div class="form-group">
                        <asp:Label ID="lblEmail" runat="server" Text="Email Address:"></asp:Label>
                        <asp:TextBox ID="txtEmail" runat="server" CssClass="form-control" placeholder="name@domain.com"></asp:TextBox>
                    </div>
                    <div class="form-group">
                        <asp:Button ID="btnToAcademic" runat="server" Text="Next: Academic Details &rarr;" CssClass="btn" OnClick="btnToAcademic_Click" />
                    </div>
                </asp:View>

                <!-- VIEW 2: Academic Details -->
                <asp:View ID="viewAcademic" runat="server">
                    <div class="step-header">Step 2 of 3: Academic Qualifications</div>
                    <div class="form-group">
                        <asp:Label ID="lblCollege" runat="server" Text="College / University Name:"></asp:Label>
                        <asp:TextBox ID="txtCollege" runat="server" CssClass="form-control" placeholder="Enter College Name"></asp:TextBox>
                    </div>
                    <div class="form-group">
                        <asp:Label ID="lblDegree" runat="server" Text="Degree / Course:"></asp:Label>
                        <asp:DropDownList ID="ddlDegree" runat="server" CssClass="form-control">
                            <asp:ListItem Text="B.Sc Computer Science" Value="B.Sc Computer Science" />
                            <asp:ListItem Text="BCA (Bachelor of Computer Applications)" Value="BCA" />
                            <asp:ListItem Text="B.Tech (Information Technology)" Value="B.Tech IT" />
                            <asp:ListItem Text="MCA (Master of Computer Applications)" Value="MCA" />
                            <asp:ListItem Text="M.Sc Computer Science" Value="M.Sc CS" />
                        </asp:DropDownList>
                    </div>
                    <div class="form-group">
                        <asp:Label ID="lblPercentage" runat="server" Text="Graduation / HSC Marks (%):"></asp:Label>
                        <asp:TextBox ID="txtPercentage" runat="server" CssClass="form-control" placeholder="e.g. 82.50"></asp:TextBox>
                    </div>
                    <div class="form-group">
                        <asp:Button ID="btnBackToPersonal" runat="server" Text="&larr; Previous" CssClass="btn btn-prev" OnClick="btnBackToPersonal_Click" />
                        <asp:Button ID="btnToConfirmation" runat="server" Text="Next: Review &rarr;" CssClass="btn" OnClick="btnToConfirmation_Click" />
                    </div>
                </asp:View>

                <!-- VIEW 3: Confirmation -->
                <asp:View ID="viewConfirmation" runat="server">
                    <div class="step-header">Step 3 of 3: Review &amp; Submit</div>
                    <div style="background-color: #fafafa; padding: 15px; border: 1px solid #eee; border-radius: 4px; margin-bottom: 20px;">
                        <asp:Label ID="lblReviewDetails" runat="server"></asp:Label>
                    </div>
                    <div class="form-group">
                        <asp:Button ID="btnBackToAcademic" runat="server" Text="&larr; Previous" CssClass="btn btn-prev" OnClick="btnBackToAcademic_Click" />
                        <asp:Button ID="btnSubmitWizard" runat="server" Text="Confirm &amp; Finish Registration" CssClass="btn" OnClick="btnSubmitWizard_Click" />
                    </div>
                </asp:View>
            </asp:MultiView>

            <!-- Display Final Result Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>&#10004; MultiView Registration Completed Successfully!</h3>
                <asp:Label ID="lblFinalResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
