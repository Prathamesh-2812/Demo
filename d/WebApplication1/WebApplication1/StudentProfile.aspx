<%@ Page Title="Student Profile" Language="C#" MasterPageFile="~/CollegePortal.Master" AutoEventWireup="true" CodeBehind="StudentProfile.aspx.cs" Inherits="WebApplication1.StudentProfile" %>
<%@ MasterType VirtualPath="~/CollegePortal.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-weight: 600; margin-bottom: 5px; font-size: 14px; }
        .form-control { width: 100%; padding: 8px 12px; border: 1px solid #cbd5e0; border-radius: 4px; font-size: 14px; box-sizing: border-box; }
        .btn { background-color: #2b6cb0; color: #fff; padding: 10px 22px; border: none; border-radius: 4px; font-weight: 600; cursor: pointer; }
        .btn:hover { background-color: #1a365d; }
        .result-box { margin-top: 22px; padding: 18px; background-color: #ebf8ff; border: 2px solid #2b6cb0; border-radius: 6px; }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <h2 style="margin-top: 0; border-bottom: 2px solid #2b6cb0; padding-bottom: 8px;">Student Profile</h2>
    <p style="color: #555; font-size: 14px;">Update student profile details below and modify the Master Page header control directly.</p>

    <div class="form-group">
        <asp:Label ID="lblRoll" runat="server" Text="Roll Number:" AssociatedControlID="txtRoll"></asp:Label>
        <asp:TextBox ID="txtRoll" runat="server" CssClass="form-control" placeholder="e.g. 101"></asp:TextBox>
    </div>

    <div class="form-group">
        <asp:Label ID="lblName" runat="server" Text="Student Name:" AssociatedControlID="txtName"></asp:Label>
        <asp:TextBox ID="txtName" runat="server" CssClass="form-control" placeholder="Enter Student Name"></asp:TextBox>
    </div>

    <div class="form-group">
        <asp:Label ID="lblDept" runat="server" Text="Department:" AssociatedControlID="ddlDept"></asp:Label>
        <asp:DropDownList ID="ddlDept" runat="server" CssClass="form-control">
            <asp:ListItem Text="Computer Engineering" Value="Computer Engineering" />
            <asp:ListItem Text="Information Technology" Value="Information Technology" />
            <asp:ListItem Text="Electronics & Telecommunication" Value="Electronics & Telecommunication" />
            <asp:ListItem Text="Mechanical Engineering" Value="Mechanical Engineering" />
        </asp:DropDownList>
    </div>

    <div class="form-group">
        <asp:Label ID="lblYear" runat="server" Text="Academic Year:" AssociatedControlID="ddlYear"></asp:Label>
        <asp:DropDownList ID="ddlYear" runat="server" CssClass="form-control">
            <asp:ListItem Text="First Year (FY)" Value="FY" />
            <asp:ListItem Text="Second Year (SY)" Value="SY" />
            <asp:ListItem Text="Third Year (TY)" Value="TY" />
            <asp:ListItem Text="Final Year (BE)" Value="BE" />
        </asp:DropDownList>
    </div>

    <asp:Button ID="btnSaveProfile" runat="server" Text="Save Profile &amp; Update Master Header" CssClass="btn" OnClick="btnSaveProfile_Click" />

    <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
        <h3 style="margin-top: 0; color: #1a365d;">Saved Student Profiles</h3>
        <asp:Label ID="lblProfileTable" runat="server"></asp:Label>
    </asp:Panel>
</asp:Content>
