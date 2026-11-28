<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="GridViewPagingSearch.aspx.cs" Inherits="WebApplication1.GridViewPagingSearch" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>GridView Paging and Search Demo</title>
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
            border-bottom: 2px solid #2980b9;
            padding-bottom: 10px;
        }
        .search-bar {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            align-items: center;
        }
        .search-input {
            flex: 1;
            padding: 9px 12px;
            border: 1px solid #ccd1d9;
            border-radius: 4px;
            font-size: 14px;
        }
        .btn {
            background-color: #2980b9;
            color: white;
            padding: 9px 20px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #1f618d;
        }
        .btn-reset {
            background-color: #95a5a6;
        }
        .btn-reset:hover {
            background-color: #7f8c8d;
        }
        .gridview-style {
            width: 100%;
            border-collapse: collapse;
            font-size: 14px;
            margin-top: 15px;
        }
        .gridview-style th {
            background-color: #2c3e50;
            color: white;
            padding: 10px;
            text-align: left;
        }
        .gridview-style td {
            padding: 9px 10px;
            border-bottom: 1px solid #e1e8ed;
        }
        .gridview-style tr:nth-child(even) {
            background-color: #f8f9fa;
        }
        .gridview-style tr:hover {
            background-color: #eaf2f8;
        }
        .pager-style td {
            background-color: #f4f6f7;
            padding: 8px;
        }
        .pager-style span {
            font-weight: bold;
            color: #2980b9;
            padding: 4px 8px;
        }
        .pager-style a {
            color: #555;
            padding: 4px 8px;
            text-decoration: none;
        }
        .selected-box {
            margin-top: 25px;
            padding: 18px;
            background-color: #eafaf1;
            border-left: 5px solid #27ae60;
            border-radius: 4px;
        }
        .selected-box h4 {
            margin-top: 0;
            color: #1e8449;
            margin-bottom: 8px;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>Student Records Directory (GridView with Paging &amp; Search)</h2>
            <p style="color: #666; font-size: 14px;">Demonstrates <code>GridView</code> data binding, search filter, page pagination, and row selection displayed below.</p>

            <!-- Search Bar Form -->
            <div class="search-bar">
                <asp:TextBox ID="txtSearch" runat="server" CssClass="search-input" placeholder="Search by student name or branch..."></asp:TextBox>
                <asp:Button ID="btnSearch" runat="server" Text="Search" CssClass="btn" OnClick="btnSearch_Click" />
                <asp:Button ID="btnReset" runat="server" Text="Show All" CssClass="btn btn-reset" OnClick="btnReset_Click" />
            </div>

            <!-- Count Label -->
            <asp:Label ID="lblRecordCount" runat="server" Font-Size="13px" ForeColor="#7f8c8d"></asp:Label>

            <!-- GridView Control -->
            <asp:GridView ID="gvStudents" runat="server" 
                AutoGenerateColumns="False" 
                AllowPaging="True" 
                PageSize="4" 
                CssClass="gridview-style" 
                OnPageIndexChanging="gvStudents_PageIndexChanging" 
                OnSelectedIndexChanged="gvStudents_SelectedIndexChanged">
                <PagerStyle CssClass="pager-style" HorizontalAlign="Center" />
                <Columns>
                    <asp:BoundField DataField="RollNo" HeaderText="Roll No" ItemStyle-Font-Bold="true" />
                    <asp:BoundField DataField="Name" HeaderText="Student Name" />
                    <asp:BoundField DataField="Course" HeaderText="Course" />
                    <asp:BoundField DataField="Marks" HeaderText="Marks (%)" />
                    <asp:BoundField DataField="Grade" HeaderText="Grade" />
                    <asp:CommandField ShowSelectButton="True" SelectText="View Details" ButtonType="Button" ControlStyle-CssClass="btn" ControlStyle-Font-Size="12px" ControlStyle-BackColor="#3498db" />
                </Columns>
            </asp:GridView>

            <!-- Display Selected Row Details Below Form -->
            <asp:Panel ID="pnlSelectedRow" runat="server" Visible="false" CssClass="selected-box">
                <h4>&#10004; Selected Student Record Details</h4>
                <asp:Label ID="lblSelectedDetails" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
