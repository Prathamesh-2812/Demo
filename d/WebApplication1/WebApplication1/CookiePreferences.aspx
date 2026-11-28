<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="CookiePreferences.aspx.cs" Inherits="WebApplication1.CookiePreferences" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Cookie State Management Demo</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
            transition: background-color 0.3s;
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
            border-bottom: 2px solid #e67e22;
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
            background-color: #e67e22;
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
            background-color: #d35400;
        }
        .btn-clear {
            background-color: #95a5a6;
        }
        .btn-clear:hover {
            background-color: #7f8c8d;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #fdf2e9;
            border-left: 5px solid #e67e22;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #a04000;
            border-bottom: 1px solid #f5cba7;
            padding-bottom: 8px;
        }
    </style>
</head>
<body id="pageBody" runat="server">
    <form id="form1" runat="server">
        <div class="container">
            <h2>Cookie State Management</h2>
            <p style="color: #666; font-size: 14px;">Store client-side preferences in HTTP Cookies, persist across browser visits, and display below.</p>

            <div class="form-group">
                <asp:Label ID="lblName" runat="server" Text="Your Name:" AssociatedControlID="txtName"></asp:Label>
                <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter name"></asp:TextBox>
            </div>

            <div class="form-group">
                <asp:Label ID="lblTheme" runat="server" Text="Select Background Theme Color:"></asp:Label>
                <asp:DropDownList ID="ddlTheme" runat="server" CssClass="form-control">
                    <asp:ListItem Text="Default (Light Gray)" Value="#f4f7f6" />
                    <asp:ListItem Text="Soft Sky Blue" Value="#ebf5fb" />
                    <asp:ListItem Text="Mint Green" Value="#eafaf1" />
                    <asp:ListItem Text="Warm Peach" Value="#fef5e7" />
                    <asp:ListItem Text="Lavender" Value="#f5eef8" />
                </asp:DropDownList>
            </div>

            <div class="form-group">
                <asp:Label ID="lblExpiry" runat="server" Text="Cookie Persistence Duration:"></asp:Label>
                <asp:DropDownList ID="ddlExpiry" runat="server" CssClass="form-control">
                    <asp:ListItem Text="Non-Persistent (Current Browser Session Only)" Value="0" />
                    <asp:ListItem Text="Persistent (Saved for 1 Day)" Value="1" />
                    <asp:ListItem Text="Persistent (Saved for 30 Days)" Value="30" />
                </asp:DropDownList>
            </div>

            <div class="form-group" style="margin-top: 25px;">
                <asp:Button ID="btnSaveCookie" runat="server" Text="Save Cookie &amp; Apply Theme" CssClass="btn" OnClick="btnSaveCookie_Click" />
                <asp:Button ID="btnClearCookie" runat="server" Text="Delete / Clear Cookie" CssClass="btn btn-clear" OnClick="btnClearCookie_Click" />
            </div>

            <!-- Display Cookie Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>Active Cookie Information</h3>
                <asp:Label ID="lblCookieResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
