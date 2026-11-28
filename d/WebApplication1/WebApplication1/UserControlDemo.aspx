<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="UserControlDemo.aspx.cs" Inherits="WebApplication1.UserControlDemo" %>
<%@ Register Src="~/LoginControl.ascx" TagPrefix="uc" TagName="LoginBox" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Web User Control (.ascx) Demo</title>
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
            border-bottom: 2px solid #273c75;
            padding-bottom: 10px;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #f5f6fa;
            border-left: 5px solid #273c75;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #192a56;
            border-bottom: 1px solid #dcdde1;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Custom Web User Control (.ascx) Demonstration</h2>
            <p style="color: #666; font-size: 14px;">This page consumes a reusable custom user control (<code>LoginControl.ascx</code>) registered via <code>&lt;%@ Register %&gt;</code> and captures its event/properties below.</p>

            <!-- Consuming User Control -->
            <uc:LoginBox ID="ctlLogin" runat="server" Title="Member Sign-In (User Control)" />

            <!-- Display Submitted Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>&#10004; User Control Form Submitted</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
