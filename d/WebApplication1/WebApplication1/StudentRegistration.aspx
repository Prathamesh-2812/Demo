<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="StudentRegistration.aspx.cs" Inherits="WebApplication1.StudentRegistration" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Student Registration</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #eef2f5;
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
            margin-bottom: 20px;
            border-bottom: 2px solid #27ae60;
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 18px;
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
        .form-control:focus {
            border-color: #27ae60;
            outline: none;
        }
        .text-error {
            color: #c0392b;
            font-size: 13px;
            margin-top: 4px;
            display: block;
            font-weight: 500;
        }
        .val-summary-box {
            background-color: #fdedec;
            border: 1px solid #fadbd8;
            border-left: 5px solid #e74c3c;
            color: #78281f;
            padding: 14px 20px;
            border-radius: 4px;
            margin-bottom: 20px;
            font-size: 13.5px;
        }
        .val-summary-box ul {
            margin: 6px 0 0 20px;
            padding: 0;
        }
        .btn {
            background-color: #27ae60;
            color: #ffffff;
            padding: 11px 26px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #1e8449;
        }
        .success-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #eafaf1;
            border: 2px solid #27ae60;
            border-radius: 6px;
            color: #145a32;
        }
        .success-box h3 {
            margin-top: 0;
            color: #196f3d;
            border-bottom: 2px solid #27ae60;
            padding-bottom: 8px;
            margin-bottom: 15px;
        }
        .table-responsive {
            width: 100%;
            overflow-x: auto;
            margin-top: 10px;
        }
        .reg-table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13.5px;
            background-color: #ffffff;
            border: 1px solid #a9dfbf;
        }
        .reg-table th {
            background-color: #27ae60;
            color: #ffffff;
            padding: 10px 12px;
            border: 1px solid #1e8449;
            text-align: left;
            font-weight: 600;
            white-space: nowrap;
        }
        .reg-table td {
            padding: 8px 12px;
            border: 1px solid #d4efdf;
            color: #2c3e50;
        }
        .reg-table tr:nth-child(even) {
            background-color: #f9fcfb;
        }
        .reg-table tr:hover {
            background-color: #e8f8f5;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Student Registration Form</h2>

            <!-- ValidationSummary Control -->
            <asp:ValidationSummary ID="ValidationSummary1" runat="server" 
                HeaderText="Please fix the following validation errors:" 
                CssClass="val-summary-box" 
                DisplayMode="BulletList" />

            <!-- Field 1: Student Full Name (RequiredFieldValidator) -->
            <div class="form-group">
                <asp:Label ID="lblName" runat="server" Text="Student Full Name: *" AssociatedControlID="txtName"></asp:Label>
                <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter Full Name"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvName" runat="server" 
                    ControlToValidate="txtName" 
                    ErrorMessage="Student Full Name is required." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Student Full Name is required.</asp:RequiredFieldValidator>
            </div>

            <!-- Field 2: Roll Number (RequiredFieldValidator & RangeValidator) -->
            <div class="form-group">
                <asp:Label ID="lblRollNo" runat="server" Text="Roll Number (1 - 1000): *" AssociatedControlID="txtRollNo"></asp:Label>
                <asp:TextBox ID="txtRollNo" runat="server" CssClass="form-control" placeholder="Enter Roll Number"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvRollNo" runat="server" 
                    ControlToValidate="txtRollNo" 
                    ErrorMessage="Roll Number is required." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Roll Number is required.</asp:RequiredFieldValidator>
                <asp:RangeValidator ID="rngRollNo" runat="server" 
                    ControlToValidate="txtRollNo" 
                    Type="Integer" 
                    MinimumValue="1" 
                    MaximumValue="1000" 
                    ErrorMessage="Roll Number must be an integer between 1 and 1000." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Roll Number must be between 1 and 1000.</asp:RangeValidator>
            </div>

            <!-- Field 3: Age (RequiredFieldValidator & RangeValidator) -->
            <div class="form-group">
                <asp:Label ID="lblAge" runat="server" Text="Age (17 - 35 years): *" AssociatedControlID="txtAge"></asp:Label>
                <asp:TextBox ID="txtAge" runat="server" CssClass="form-control" placeholder="Enter Age"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvAge" runat="server" 
                    ControlToValidate="txtAge" 
                    ErrorMessage="Age is required." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Age is required.</asp:RequiredFieldValidator>
                <asp:RangeValidator ID="rngAge" runat="server" 
                    ControlToValidate="txtAge" 
                    Type="Integer" 
                    MinimumValue="17" 
                    MaximumValue="35" 
                    ErrorMessage="Age must be between 17 and 35." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Age must be between 17 and 35.</asp:RangeValidator>
            </div>

            <!-- Field 4: Email Address (RequiredFieldValidator & RegularExpressionValidator) -->
            <div class="form-group">
                <asp:Label ID="lblEmail" runat="server" Text="Email Address: *" AssociatedControlID="txtEmail"></asp:Label>
                <asp:TextBox ID="txtEmail" runat="server" CssClass="form-control" placeholder="e.g. student@college.edu"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvEmail" runat="server" 
                    ControlToValidate="txtEmail" 
                    ErrorMessage="Email address is required." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Email address is required.</asp:RequiredFieldValidator>
                <asp:RegularExpressionValidator ID="revEmail" runat="server" 
                    ControlToValidate="txtEmail" 
                    ValidationExpression="^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$" 
                    ErrorMessage="Invalid email format (e.g. name@domain.com)." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Invalid email format.</asp:RegularExpressionValidator>
            </div>

            <!-- Field 5: Mobile Number (RequiredFieldValidator & RegularExpressionValidator) -->
            <div class="form-group">
                <asp:Label ID="lblMobile" runat="server" Text="Mobile Number (10 digits): *" AssociatedControlID="txtMobile"></asp:Label>
                <asp:TextBox ID="txtMobile" runat="server" CssClass="form-control" placeholder="e.g. 9876543210"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvMobile" runat="server" 
                    ControlToValidate="txtMobile" 
                    ErrorMessage="Mobile number is required." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Mobile number is required.</asp:RequiredFieldValidator>
                <asp:RegularExpressionValidator ID="revMobile" runat="server" 
                    ControlToValidate="txtMobile" 
                    ValidationExpression="^[0-9]{10}$" 
                    ErrorMessage="Mobile number must be exactly 10 digits." 
                    CssClass="text-error" 
                    Display="Dynamic" 
                    SetFocusOnError="true">* Mobile number must be 10 digits.</asp:RegularExpressionValidator>
            </div>

            <!-- Submit Registration Button -->
            <div class="form-group" style="margin-top: 25px;">
                <asp:Button ID="btnRegister" runat="server" Text="Register Student" CssClass="btn" OnClick="btnRegister_Click" />
            </div>

            <!-- Suitable Message when submitted data is valid -->
            <asp:Panel ID="pnlSuccess" runat="server" Visible="false" CssClass="success-box">
                <h3>&#10004; Registration Successful!</h3>
                <asp:Label ID="lblSuccessMessage" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
