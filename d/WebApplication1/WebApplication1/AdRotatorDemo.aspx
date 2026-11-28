<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="AdRotatorDemo.aspx.cs" Inherits="WebApplication1.AdRotatorDemo" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>AdRotator Control Demo</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 750px;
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
        .ad-box {
            text-align: center;
            padding: 20px;
            background-color: #fcf3cf;
            border: 2px dashed #f39c12;
            border-radius: 6px;
            margin-bottom: 20px;
        }
        .ad-box img {
            max-width: 100%;
            height: 220px;
            object-fit: cover;
            border-radius: 4px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.15);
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
        }
        .btn:hover {
            background-color: #d35400;
        }
        .result-card {
            margin-top: 25px;
            padding: 20px;
            background-color: #fef9e7;
            border-left: 5px solid #f39c12;
            border-radius: 4px;
        }
        .result-card h3 {
            margin-top: 0;
            color: #7d6608;
            border-bottom: 1px solid #f9e79f;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>AdRotator XML Control Demonstration</h2>
            <p style="color: #666; font-size: 14px;">The AdRotator control dynamically displays advertisements configured in <code>Ads.xml</code> based on impression weights and keyword filters.</p>

            <!-- AdRotator Control Area -->
            <div class="ad-box">
                <asp:AdRotator ID="AdRotator1" runat="server" 
                    AdvertisementFile="~/Ads.xml" 
                    Target="_blank" 
                    OnAdCreated="AdRotator1_AdCreated" />
            </div>

            <!-- Filter Controls -->
            <div class="form-group">
                <asp:Label ID="lblFilter" runat="server" Text="Filter Ads by Keyword (Category):"></asp:Label>
                <asp:DropDownList ID="ddlCategory" runat="server" CssClass="form-control" AutoPostBack="true" OnSelectedIndexChanged="ddlCategory_SelectedIndexChanged">
                    <asp:ListItem Text="-- All Categories (No Filter) --" Value="" />
                    <asp:ListItem Text="Technology" Value="technology" />
                    <asp:ListItem Text="Software" Value="software" />
                    <asp:ListItem Text="Education" Value="education" />
                </asp:DropDownList>
            </div>

            <div class="form-group">
                <asp:Button ID="btnRefresh" runat="server" Text="Refresh / Show Next Ad" CssClass="btn" OnClick="btnRefresh_Click" />
            </div>

            <!-- Display Ad Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" CssClass="result-card">
                <h3>Current Advertisement Information</h3>
                <asp:Label ID="lblAdDetails" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
