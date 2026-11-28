<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="EmployeeDatabase.aspx.cs" Inherits="WebApplication1.EmployeeDatabase" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>Employee Record Insert (ADO.NET)</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 780px;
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
        .form-row {
            display: flex;
            gap: 15px;
            margin-bottom: 15px;
            flex-wrap: wrap;
        }
        .form-col {
            flex: 1;
            min-width: 250px;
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
        .data-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            font-size: 14px;
        }
        .data-table th, .data-table td {
            border: 1px solid #d4e6f1;
            padding: 8px 12px;
            text-align: left;
        }
        .data-table th {
            background-color: #2980b9;
            color: white;
        }
        .data-table tr:nth-child(even) {
            background-color: #fcfcfc;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Employee Record Entry (ADO.NET Connectivity)</h2>
            <p style="color: #666; font-size: 14px;">Enter employee details and submit. The record is processed via ADO.NET data architecture and displayed below.</p>

            <div class="form-row">
                <div class="form-col form-group">
                    <asp:Label ID="lblEmpId" runat="server" Text="Employee ID:"></asp:Label>
                    <asp:TextBox ID="txtEmpId" runat="server" CssClass="form-control" placeholder="e.g. EMP-101"></asp:TextBox>
                </div>
                <div class="form-col form-group">
                    <asp:Label ID="lblEmpName" runat="server" Text="Employee Full Name:"></asp:Label>
                    <asp:TextBox ID="txtEmpName" runat="server" CssClass="form-control" placeholder="e.g. Anand Kulkarni"></asp:TextBox>
                </div>
            </div>

            <div class="form-row">
                <div class="form-col form-group">
                    <asp:Label ID="lblDept" runat="server" Text="Department:"></asp:Label>
                    <asp:DropDownList ID="ddlDept" runat="server" CssClass="form-control">
                        <asp:ListItem Text="Information Technology" Value="IT" />
                        <asp:ListItem Text="Human Resources" Value="HR" />
                        <asp:ListItem Text="Finance &amp; Accounts" Value="Finance" />
                        <asp:ListItem Text="Research &amp; Development" Value="R&amp;D" />
                        <asp:ListItem Text="Quality Assurance" Value="QA" />
                    </asp:DropDownList>
                </div>
                <div class="form-col form-group">
                    <asp:Label ID="lblSalary" runat="server" Text="Monthly Salary (₹):"></asp:Label>
                    <asp:TextBox ID="txtSalary" runat="server" CssClass="form-control" placeholder="e.g. 65000"></asp:TextBox>
                </div>
            </div>

            <div style="margin-top: 20px;">
                <asp:Button ID="btnInsert" runat="server" Text="Insert Record" CssClass="btn" OnClick="btnInsert_Click" />
            </div>

            <!-- Display Results & Records Table Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>&#10004; Record Inserted &amp; Current Database State</h3>
                <asp:Label ID="lblStatusMessage" runat="server"></asp:Label>
                <asp:Literal ID="litRecordsTable" runat="server"></asp:Literal>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
