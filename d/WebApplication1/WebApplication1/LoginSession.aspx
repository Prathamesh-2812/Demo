<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="LoginSession.aspx.cs" Inherits="WebApplication1.LoginSession" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Session State Login</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 680px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }
        h2 {
            color: #2c3e50;
            margin-top: 0;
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
        .btn {
            background-color: #2980b9;
            color: white;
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
        .btn-link {
            background-color: #27ae60;
            text-decoration: none;
            display: inline-block;
        }
        .btn-link:hover {
            background-color: #1e8449;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #ebf5fb;
            border-left: 5px solid #2980b9;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #1b4f72;
            border-bottom: 1px solid #aed6f1;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>User Login &amp; Session Management</h2>
            <p style="color: #666; font-size: 14px;">Demonstrates storing user credentials in <code>Session["..."]</code> and accessing them across pages.</p>

            <div class="form-group">
                <asp:Label ID="lblUser" runat="server" Text="Username:" AssociatedControlID="txtUsername"></asp:Label>
                <asp:TextBox ID="txtUsername" runat="server" CssClass="form-control" placeholder="Enter username"></asp:TextBox>
            </div>

            <div class="form-group">
                <asp:Label ID="lblPass" runat="server" Text="Password:" AssociatedControlID="txtPassword"></asp:Label>
                <asp:TextBox ID="txtPassword" runat="server" TextMode="Password" CssClass="form-control" placeholder="Enter password"></asp:TextBox>
            </div>

            <div class="form-group">
                <asp:Label ID="lblRole" runat="server" Text="Select User Role:"></asp:Label>
                <asp:DropDownList ID="ddlRole" runat="server" CssClass="form-control">
                    <asp:ListItem Text="Student" Value="Student" />
                    <asp:ListItem Text="Faculty / Teacher" Value="Faculty" />
                    <asp:ListItem Text="Administrator" Value="Administrator" />
                </asp:DropDownList>
            </div>

            <div class="form-group" style="margin-top: 25px;">
                <asp:Button ID="btnLogin" runat="server" Text="Login &amp; Store Session" CssClass="btn" OnClick="btnLogin_Click" />
            </div>

            <!-- Display Session Info Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>Active Session State Details</h3>
                <asp:Label ID="lblSessionDetails" runat="server"></asp:Label>
                <div style="margin-top: 15px;">
                    <a href="WelcomeSession.aspx" class="btn btn-link">Open Welcome Page with Session &rarr;</a>
                </div>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
