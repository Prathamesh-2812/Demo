<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="StateQueryView.aspx.cs" Inherits="WebApplication1.StateQueryView" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>ViewState and QueryString Demo</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 740px;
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
        .section-box {
            background-color: #fafafa;
            border: 1px solid #e1e8ed;
            padding: 20px;
            border-radius: 6px;
            margin-bottom: 25px;
        }
        .section-box h3 {
            margin-top: 0;
            color: #2980b9;
            border-bottom: 1px solid #e1e8ed;
            padding-bottom: 8px;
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
            background-color: #2980b9;
            color: white;
            padding: 9px 22px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 8px;
        }
        .btn:hover {
            background-color: #1f618d;
        }
        .btn-green {
            background-color: #27ae60;
        }
        .btn-green:hover {
            background-color: #1e8449;
        }
        .result-box {
            margin-top: 20px;
            padding: 18px;
            background-color: #ebf5fb;
            border-left: 5px solid #2980b9;
            border-radius: 4px;
        }
        .result-box h4 {
            margin-top: 0;
            color: #1b4f72;
            margin-bottom: 10px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>ViewState &amp; QueryString State Management</h2>

            <!-- SECTION 1: ViewState Demo -->
            <div class="section-box">
                <h3>1. ViewState PostBack Counter</h3>
                <p style="font-size: 14px; color: #666;">Each button click increments an integer variable stored inside <code>ViewState["Counter"]</code>, persisting state across postbacks.</p>
                
                <asp:Button ID="btnIncrement" runat="server" Text="Click to Increment ViewState" CssClass="btn" OnClick="btnIncrement_Click" />
                <asp:Button ID="btnResetView" runat="server" Text="Reset ViewState" CssClass="btn" style="background-color:#7f8c8d;" OnClick="btnResetView_Click" />

                <asp:Panel ID="pnlViewState" runat="server" CssClass="result-box" style="margin-top: 15px;">
                    <h4>ViewState Status:</h4>
                    <asp:Label ID="lblViewState" runat="server"></asp:Label>
                </asp:Panel>
            </div>

            <!-- SECTION 2: QueryString Demo -->
            <div class="section-box">
                <h3>2. QueryString Parameters</h3>
                <p style="font-size: 14px; color: #666;">Enter parameters to append into URL query string and parse via <code>Request.QueryString</code>.</p>

                <div class="form-group">
                    <asp:Label ID="lblProdId" runat="server" Text="Product / Item ID:"></asp:Label>
                    <asp:TextBox ID="txtProdId" runat="server" CssClass="form-control" placeholder="e.g. PRD-101"></asp:TextBox>
                </div>

                <div class="form-group">
                    <asp:Label ID="lblProdName" runat="server" Text="Product Name:"></asp:Label>
                    <asp:TextBox ID="txtProdName" runat="server" CssClass="form-control" placeholder="e.g. Laptop Pro"></asp:TextBox>
                </div>

                <asp:Button ID="btnSendQuery" runat="server" Text="Submit via QueryString" CssClass="btn btn-green" OnClick="btnSendQuery_Click" />

                <!-- Display QueryString Data Below Form -->
                <asp:Panel ID="pnlQueryString" runat="server" Visible="false" CssClass="result-box" style="border-left-color:#27ae60; background-color:#eafaf1;">
                    <h4 style="color:#196f3d;">QueryString Data Received from URL:</h4>
                    <asp:Label ID="lblQueryStringResult" runat="server"></asp:Label>
                </asp:Panel>
            </div>
        </div>
    </form>
</body>
</html>
