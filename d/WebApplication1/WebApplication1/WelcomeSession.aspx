<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="WelcomeSession.aspx.cs" Inherits="WebApplication1.WelcomeSession" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Welcome - Session State Demo</title>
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
            color: #27ae60;
            margin-top: 0;
            border-bottom: 2px solid #27ae60;
            padding-bottom: 10px;
        }
        .welcome-card {
            background-color: #eafaf1;
            border: 1px solid #a9dfbf;
            padding: 20px;
            border-radius: 6px;
            margin-bottom: 20px;
        }
        .btn {
            background-color: #c0392b;
            color: white;
            padding: 10px 22px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 10px;
        }
        .btn:hover {
            background-color: #962d22;
        }
        .btn-back {
            background-color: #34495e;
            text-decoration: none;
            display: inline-block;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Welcome User (Session Read Page)</h2>

            <div class="welcome-card">
                <asp:Label ID="lblWelcomeMessage" runat="server" Font-Size="16px"></asp:Label>
            </div>

            <div style="margin-top: 20px;">
                <asp:Button ID="btnLogout" runat="server" Text="Logout &amp; Clear Session" CssClass="btn" OnClick="btnLogout_Click" />
                <a href="LoginSession.aspx" class="btn btn-back">&larr; Back to Login Form</a>
            </div>
        </div>
    </form>
</body>
</html>
