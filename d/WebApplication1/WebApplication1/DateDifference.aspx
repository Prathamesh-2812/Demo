<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="DateDifference.aspx.cs" Inherits="WebApplication1.DateDifference" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Date Difference Calculator</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 820px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }
        h2 {
            color: #2c3e50;
            margin-top: 0;
            border-bottom: 2px solid #3498db;
            padding-bottom: 10px;
        }
        .calendar-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
            flex-wrap: wrap;
        }
        .calendar-col {
            flex: 1;
            min-width: 320px;
            margin: 10px;
        }
        .calendar-col h4 {
            margin-top: 0;
            color: #2980b9;
        }
        .btn {
            background-color: #3498db;
            color: white;
            padding: 10px 25px;
            border: none;
            border-radius: 4px;
            font-size: 15px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #2980b9;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #eaf2f8;
            border-left: 5px solid #3498db;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #1b4f72;
            border-bottom: 1px solid #d4e6f1;
            padding-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Calendar Date Difference Calculator</h2>
            <p style="color: #666; font-size: 14px;">Select a From Date and To Date using the Calendar controls to calculate the duration between them.</p>

            <div class="calendar-row">
                <!-- From Date Calendar -->
                <div class="calendar-col">
                    <h4>From Date:</h4>
                    <asp:Calendar ID="calFromDate" runat="server" BackColor="White" BorderColor="#3366CC" BorderWidth="1px" CellPadding="1" Font-Names="Verdana" Font-Size="8pt" ForeColor="#003399" Height="200px" Width="100%">
                        <SelectedDayStyle BackColor="#009999" Font-Bold="True" ForeColor="#CCFF99" />
                        <TodayDayStyle BackColor="#99CCCC" ForeColor="White" />
                        <SelectorStyle BackColor="#99CCCC" ForeColor="#336666" />
                        <WeekendDayStyle BackColor="#CCCCFF" />
                        <OtherMonthDayStyle ForeColor="#999999" />
                        <NextPrevStyle Font-Size="8pt" ForeColor="#CCCCFF" />
                        <DayHeaderStyle BackColor="#99CCCC" ForeColor="#336666" Height="1px" />
                        <TitleStyle BackColor="#003399" BorderColor="#3366CC" BorderWidth="1px" Font-Bold="True" Font-Size="10pt" ForeColor="#CCCCFF" Height="25px" />
                    </asp:Calendar>
                </div>

                <!-- To Date Calendar -->
                <div class="calendar-col">
                    <h4>To Date:</h4>
                    <asp:Calendar ID="calToDate" runat="server" BackColor="White" BorderColor="#3366CC" BorderWidth="1px" CellPadding="1" Font-Names="Verdana" Font-Size="8pt" ForeColor="#003399" Height="200px" Width="100%">
                        <SelectedDayStyle BackColor="#009999" Font-Bold="True" ForeColor="#CCFF99" />
                        <TodayDayStyle BackColor="#99CCCC" ForeColor="White" />
                        <SelectorStyle BackColor="#99CCCC" ForeColor="#336666" />
                        <WeekendDayStyle BackColor="#CCCCFF" />
                        <OtherMonthDayStyle ForeColor="#999999" />
                        <NextPrevStyle Font-Size="8pt" ForeColor="#CCCCFF" />
                        <DayHeaderStyle BackColor="#99CCCC" ForeColor="#336666" Height="1px" />
                        <TitleStyle BackColor="#003399" BorderColor="#3366CC" BorderWidth="1px" Font-Bold="True" Font-Size="10pt" ForeColor="#CCCCFF" Height="25px" />
                    </asp:Calendar>
                </div>
            </div>

            <!-- Submit Button -->
            <div style="margin-top: 15px;">
                <asp:Button ID="btnCalculate" runat="server" Text="Calculate Difference" CssClass="btn" OnClick="btnCalculate_Click" />
            </div>

            <!-- Display Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>Calculation Results</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
