<%@ Page Title="Results" Language="C#" MasterPageFile="~/CollegePortal.Master" AutoEventWireup="true" CodeBehind="Results.aspx.cs" Inherits="WebApplication1.Results" %>
<%@ MasterType VirtualPath="~/CollegePortal.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-weight: 600; margin-bottom: 5px; font-size: 14px; }
        .form-control { width: 100%; padding: 8px 12px; border: 1px solid #cbd5e0; border-radius: 4px; font-size: 14px; box-sizing: border-box; }
        .btn { background-color: #805ad5; color: #fff; padding: 10px 22px; border: none; border-radius: 4px; font-weight: 600; cursor: pointer; }
        .btn:hover { background-color: #553c9a; }
        .result-box { margin-top: 22px; padding: 18px; background-color: #faf5ff; border: 2px solid #805ad5; border-radius: 6px; }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <h2 style="margin-top: 0; border-bottom: 2px solid #805ad5; padding-bottom: 8px;">Examination Results</h2>
    <p style="color: #555; font-size: 14px;">Enter Roll Number (e.g. 101, 102, 103) or view all semester results. Updates Master Page banner with result status.</p>

    <div class="form-group">
        <asp:Label ID="lblRollSearch" runat="server" Text="Enter Roll Number (leave blank for all):" AssociatedControlID="txtRollSearch"></asp:Label>
        <asp:TextBox ID="txtRollSearch" runat="server" CssClass="form-control" placeholder="e.g. 101"></asp:TextBox>
    </div>

    <asp:Button ID="btnViewResult" runat="server" Text="Check Result" CssClass="btn" OnClick="btnViewResult_Click" />

    <asp:Panel ID="pnlResult" runat="server" Visible="true" CssClass="result-box">
        <h3 style="margin-top: 0; color: #553c9a;">Semester Marks Sheet</h3>
        <asp:Label ID="lblResultsTable" runat="server"></asp:Label>
    </asp:Panel>
</asp:Content>
