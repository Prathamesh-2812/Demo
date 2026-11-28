<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="StudentDetails.aspx.cs" Inherits="WebApplication1.StudentDetails" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Student Details</title>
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
            border-bottom: 2px solid #2980b9;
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
            border-color: #2980b9;
            outline: none;
        }
        .options-group label {
            display: inline-block;
            margin-right: 18px;
            font-weight: normal;
            cursor: pointer;
            font-size: 14px;
        }
        .btn {
            background-color: #2980b9;
            color: #ffffff;
            padding: 10px 24px;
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
        .result-card {
            margin-top: 25px;
            padding: 20px;
            background-color: #ebf5fb;
            border: 2px solid #2980b9;
            border-radius: 6px;
        }
        .result-card h3 {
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
        .student-table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13.5px;
            background-color: #ffffff;
            border: 1px solid #b0bec5;
        }
        .student-table th {
            background-color: #2980b9;
            color: #ffffff;
            padding: 10px 8px;
            border: 1px solid #1f618d;
            text-align: left;
            font-weight: 600;
            white-space: nowrap;
        }
        .student-table td {
            padding: 8px 10px;
            border: 1px solid #cfd8dc;
            color: #2c3e50;
        }
        .student-table tr:nth-child(even) {
            background-color: #f8fafc;
        }
        .student-table tr:hover {
            background-color: #e3f2fd;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Student Details Form</h2>

            <!-- TextBox & Label: Roll No -->
            <div class="form-group">
                <asp:Label ID="lblRollNo" runat="server" Text="Roll Number:" AssociatedControlID="txtRollNo"></asp:Label>
                <asp:TextBox ID="txtRollNo" runat="server" CssClass="form-control" placeholder="Enter Roll Number"></asp:TextBox>
            </div>

            <!-- TextBox & Label: Student Name -->
            <div class="form-group">
                <asp:Label ID="lblName" runat="server" Text="Student Name:" AssociatedControlID="txtName"></asp:Label>
                <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter Full Name"></asp:TextBox>
            </div>

            <!-- RadioButton: Gender -->
            <div class="form-group options-group">
                <asp:Label ID="lblGender" runat="server" Text="Gender:"></asp:Label><br />
                <asp:RadioButton ID="rbMale" runat="server" GroupName="Gender" Text="Male" Checked="true" />
                <asp:RadioButton ID="rbFemale" runat="server" GroupName="Gender" Text="Female" />
                <asp:RadioButton ID="rbOther" runat="server" GroupName="Gender" Text="Other" />
            </div>

            <!-- List Control: DropDownList (Course) -->
            <div class="form-group">
                <asp:Label ID="lblCourse" runat="server" Text="Course / Branch (DropDownList):"></asp:Label>
                <asp:DropDownList ID="ddlCourse" runat="server" CssClass="form-control">
                    <asp:ListItem Text="-- Select Course --" Value="" />
                    <asp:ListItem Text="Computer Engineering" Value="Computer Engineering" />
                    <asp:ListItem Text="Information Technology" Value="Information Technology" />
                    <asp:ListItem Text="Electronics & Telecommunication" Value="Electronics & Telecommunication" />
                    <asp:ListItem Text="Mechanical Engineering" Value="Mechanical Engineering" />
                    <asp:ListItem Text="Civil Engineering" Value="Civil Engineering" />
                </asp:DropDownList>
            </div>

            <!-- CheckBox: Hobbies -->
            <div class="form-group options-group">
                <asp:Label ID="lblHobbies" runat="server" Text="Hobbies (CheckBox):"></asp:Label><br />
                <asp:CheckBox ID="chkCoding" runat="server" Text="Coding" />
                <asp:CheckBox ID="chkSports" runat="server" Text="Sports" />
                <asp:CheckBox ID="chkMusic" runat="server" Text="Music" />
                <asp:CheckBox ID="chkReading" runat="server" Text="Reading" />
            </div>

            <!-- List Control: ListBox (Technical Skills) -->
            <div class="form-group">
                <asp:Label ID="lblSkills" runat="server" Text="Technical Skills (ListBox - Hold Ctrl for multiple):"></asp:Label>
                <asp:ListBox ID="lstSkills" runat="server" SelectionMode="Multiple" Rows="4" CssClass="form-control">
                    <asp:ListItem Text="C# / .NET" Value="C#" />
                    <asp:ListItem Text="ASP.NET Web Forms" Value="ASP.NET" />
                    <asp:ListItem Text="Java" Value="Java" />
                    <asp:ListItem Text="Python" Value="Python" />
                    <asp:ListItem Text="SQL Server" Value="SQL" />
                    <asp:ListItem Text="HTML / CSS / JavaScript" Value="Web" />
                </asp:ListBox>
            </div>

            <!-- TextBox & Label: Address -->
            <div class="form-group">
                <asp:Label ID="lblAddress" runat="server" Text="Address (MultiLine TextBox):" AssociatedControlID="txtAddress"></asp:Label>
                <asp:TextBox ID="txtAddress" runat="server" TextMode="MultiLine" Rows="3" CssClass="form-control" placeholder="Enter Address"></asp:TextBox>
            </div>

            <!-- Button: Submit & Reset -->
            <div class="form-group" style="margin-top: 25px;">
                <asp:Button ID="btnSubmit" runat="server" Text="Submit Details" CssClass="btn" OnClick="btnSubmit_Click" />
                <asp:Button ID="btnReset" runat="server" Text="Reset Form" CssClass="btn btn-reset" OnClick="btnReset_Click" />
            </div>

            <!-- Label to display submitted information on same page -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-card">
                <h3>Submitted Student Information</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
