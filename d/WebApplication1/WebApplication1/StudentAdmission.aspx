<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="StudentAdmission.aspx.cs" Inherits="WebApplication1.StudentAdmission" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Student Admission Form</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #eef2f5;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 760px;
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
            border-bottom: 2px solid #2980b9;
            padding-bottom: 10px;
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
        .form-control:focus {
            border-color: #2980b9;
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
            background-color: #2980b9;
            color: #ffffff;
            padding: 11px 26px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 10px;
        }
        .btn:hover {
            background-color: #1f618d;
        }
        .btn-reset {
            background-color: #7f8c8d;
        }
        .btn-reset:hover {
            background-color: #616a6b;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #ebf5fb;
            border: 2px solid #2980b9;
            border-radius: 6px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #1b4f72;
            border-bottom: 2px solid #2980b9;
            padding-bottom: 8px;
            margin-bottom: 15px;
        }
        .table-responsive {
            width: 100%;
            overflow-x: auto;
        }
        .admission-table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13.5px;
            background-color: #ffffff;
            border: 1px solid #b0bec5;
        }
        .admission-table th {
            background-color: #2980b9;
            color: #ffffff;
            padding: 10px 10px;
            border: 1px solid #1f618d;
            text-align: left;
            font-weight: 600;
            white-space: nowrap;
        }
        .admission-table td {
            padding: 8px 10px;
            border: 1px solid #cfd8dc;
            color: #2c3e50;
        }
        .admission-table tr:nth-child(even) {
            background-color: #f8fafc;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Student Admission Form</h2>

            <asp:ValidationSummary ID="ValidationSummary1" runat="server"
                HeaderText="Please fix the following errors before submitting:"
                CssClass="val-summary-box"
                DisplayMode="BulletList" />

            <!-- Name -->
            <div class="form-group">
                <asp:Label ID="lblName" runat="server" Text="Student Name: *" AssociatedControlID="txtName"></asp:Label>
                <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter Full Name"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvName" runat="server"
                    ControlToValidate="txtName"
                    ErrorMessage="Student Name is required."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Student Name is required.</asp:RequiredFieldValidator>
            </div>

            <!-- Age -->
            <div class="form-group">
                <asp:Label ID="lblAge" runat="server" Text="Age (17 - 30): *" AssociatedControlID="txtAge"></asp:Label>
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
                    MaximumValue="30"
                    ErrorMessage="Age must be between 17 and 30."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Age must be between 17 and 30.</asp:RangeValidator>
            </div>

            <!-- Email -->
            <div class="form-group">
                <asp:Label ID="lblEmail" runat="server" Text="Email Address: *" AssociatedControlID="txtEmail"></asp:Label>
                <asp:TextBox ID="txtEmail" runat="server" CssClass="form-control" placeholder="e.g. student@college.edu"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvEmail" runat="server"
                    ControlToValidate="txtEmail"
                    ErrorMessage="Email is required."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Email is required.</asp:RequiredFieldValidator>
                <asp:RegularExpressionValidator ID="revEmail" runat="server"
                    ControlToValidate="txtEmail"
                    ValidationExpression="^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$"
                    ErrorMessage="Enter a valid Email address."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Invalid Email format.</asp:RegularExpressionValidator>
            </div>

            <!-- Password -->
            <div class="form-group">
                <asp:Label ID="lblPassword" runat="server" Text="Password: *" AssociatedControlID="txtPassword"></asp:Label>
                <asp:TextBox ID="txtPassword" runat="server" TextMode="Password" CssClass="form-control" placeholder="Enter Password"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvPassword" runat="server"
                    ControlToValidate="txtPassword"
                    ErrorMessage="Password is required."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Password is required.</asp:RequiredFieldValidator>
            </div>

            <!-- Confirm Password (CompareValidator) -->
            <div class="form-group">
                <asp:Label ID="lblConfirmPassword" runat="server" Text="Confirm Password: *" AssociatedControlID="txtConfirmPassword"></asp:Label>
                <asp:TextBox ID="txtConfirmPassword" runat="server" TextMode="Password" CssClass="form-control" placeholder="Re-enter Password"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvConfirmPassword" runat="server"
                    ControlToValidate="txtConfirmPassword"
                    ErrorMessage="Confirm Password is required."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Confirm Password is required.</asp:RequiredFieldValidator>
                <asp:CompareValidator ID="cmpPassword" runat="server"
                    ControlToValidate="txtConfirmPassword"
                    ControlToCompare="txtPassword"
                    ErrorMessage="Password and Confirm Password must match."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Passwords do not match.</asp:CompareValidator>
            </div>

            <!-- Course -->
            <div class="form-group">
                <asp:Label ID="lblCourse" runat="server" Text="Course: *" AssociatedControlID="ddlCourse"></asp:Label>
                <asp:DropDownList ID="ddlCourse" runat="server" CssClass="form-control">
                    <asp:ListItem Text="-- Select Course --" Value="" />
                    <asp:ListItem Text="B.Sc Computer Science" Value="B.Sc Computer Science" />
                    <asp:ListItem Text="BCA" Value="BCA" />
                    <asp:ListItem Text="B.Tech IT" Value="B.Tech IT" />
                    <asp:ListItem Text="MCA" Value="MCA" />
                    <asp:ListItem Text="M.Sc Computer Science" Value="M.Sc Computer Science" />
                </asp:DropDownList>
                <asp:RequiredFieldValidator ID="rfvCourse" runat="server"
                    ControlToValidate="ddlCourse"
                    InitialValue=""
                    ErrorMessage="Please select a Course."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Please select a Course.</asp:RequiredFieldValidator>
            </div>

            <!-- Marks -->
            <div class="form-group">
                <asp:Label ID="lblMarks" runat="server" Text="Previous Exam Marks % (0 - 100): *" AssociatedControlID="txtMarks"></asp:Label>
                <asp:TextBox ID="txtMarks" runat="server" CssClass="form-control" placeholder="e.g. 85.5"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvMarks" runat="server"
                    ControlToValidate="txtMarks"
                    ErrorMessage="Marks are required."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Marks are required.</asp:RequiredFieldValidator>
                <asp:RangeValidator ID="rngMarks" runat="server"
                    ControlToValidate="txtMarks"
                    Type="Double"
                    MinimumValue="0"
                    MaximumValue="100"
                    ErrorMessage="Marks must be between 0 and 100."
                    CssClass="text-error"
                    Display="Dynamic"
                    SetFocusOnError="true">* Marks must be between 0 and 100.</asp:RangeValidator>
            </div>

            <div class="form-group" style="margin-top: 22px;">
                <asp:Button ID="btnSubmit" runat="server" Text="Submit Admission" CssClass="btn" OnClick="btnSubmit_Click" />
                <asp:Button ID="btnReset" runat="server" Text="Reset" CssClass="btn btn-reset" CausesValidation="false" OnClick="btnReset_Click" />
            </div>

            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>&#10004; Admission Submitted Successfully</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
