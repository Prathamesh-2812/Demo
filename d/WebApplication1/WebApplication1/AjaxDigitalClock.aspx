<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="AjaxDigitalClock.aspx.cs" Inherits="WebApplication1.AjaxDigitalClock" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>ASP.NET AJAX Live Clock &amp; UpdatePanel</title>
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
            border-bottom: 2px solid #0097e6;
            padding-bottom: 10px;
        }
        .clock-display {
            background-color: #2f3640;
            color: #4cd137;
            font-family: 'Courier New', Courier, monospace;
            font-size: 28px;
            font-weight: bold;
            padding: 18px 24px;
            border-radius: 6px;
            text-align: center;
            letter-spacing: 2px;
            box-shadow: inset 0 2px 6px rgba(0,0,0,0.4);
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
            background-color: #0097e6;
            color: white;
            padding: 10px 22px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #007bb5;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #e1f5fe;
            border-left: 5px solid #0097e6;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #0277bd;
            border-bottom: 1px solid #b3e5fc;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>ASP.NET AJAX Extensions: Digital Clock &amp; UpdatePanel</h2>
            <p style="color: #666; font-size: 14px;">Demonstrates <code>ScriptManager</code>, <code>UpdatePanel</code>, and <code>Timer</code> updating dynamically every second without full-page reload.</p>

            <!-- ScriptManager Required for AJAX -->
            <asp:ScriptManager ID="ScriptManager1" runat="server" />

            <!-- UpdatePanel containing Timer and Live Clock -->
            <asp:UpdatePanel ID="upnlClock" runat="server">
                <ContentTemplate>
                    <!-- Timer control: fires Tick every 1 second (1000 ms) -->
                    <asp:Timer ID="TimerClock" runat="server" Interval="1000" OnTick="TimerClock_Tick" />

                    <div class="clock-display">
                        <asp:Label ID="lblDigitalClock" runat="server"></asp:Label>
                    </div>

                    <div style="font-size: 13px; color: #7f8c8d; margin-bottom: 15px; text-align: center;">
                        <asp:Label ID="lblTickCount" runat="server"></asp:Label>
                    </div>

                    <!-- Input Form inside UpdatePanel -->
                    <div class="form-group">
                        <asp:Label ID="lblTimezone" runat="server" Text="Select Timezone to Display:"></asp:Label>
                        <asp:DropDownList ID="ddlTimezone" runat="server" CssClass="form-control" AutoPostBack="true" OnSelectedIndexChanged="ddlTimezone_SelectedIndexChanged">
                            <asp:ListItem Text="Indian Standard Time (IST - UTC +5:30)" Value="IST" />
                            <asp:ListItem Text="Coordinated Universal Time (UTC)" Value="UTC" />
                            <asp:ListItem Text="Eastern Standard Time (EST - UTC -5:00)" Value="EST" />
                        </asp:DropDownList>
                    </div>

                    <div class="form-group">
                        <asp:Label ID="lblNote" runat="server" Text="Log a Timestamp Entry:"></asp:Label>
                        <asp:TextBox ID="txtLogNote" runat="server" CssClass="form-control" placeholder="Type a note (e.g. Practical Exam Checked)..."></asp:TextBox>
                    </div>

                    <div class="form-group">
                        <asp:Button ID="btnLogTime" runat="server" Text="Log Current Timestamp" CssClass="btn" OnClick="btnLogTime_Click" />
                    </div>

                    <!-- Display Submitted Logs Below Form -->
                    <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                        <h3>Logged Timestamp Information</h3>
                        <asp:Label ID="lblLogResult" runat="server"></asp:Label>
                    </asp:Panel>
                </ContentTemplate>
            </asp:UpdatePanel>
        </div>
    </form>
</body>
</html>
