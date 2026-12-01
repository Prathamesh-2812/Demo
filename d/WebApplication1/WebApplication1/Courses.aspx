<%@ Page Title="Courses" Language="C#" MasterPageFile="~/CollegePortal.Master" AutoEventWireup="true" CodeBehind="Courses.aspx.cs" Inherits="WebApplication1.Courses" %>
<%@ MasterType VirtualPath="~/CollegePortal.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-weight: 600; margin-bottom: 5px; font-size: 14px; }
        .form-control { width: 100%; padding: 8px 12px; border: 1px solid #cbd5e0; border-radius: 4px; font-size: 14px; box-sizing: border-box; }
        .btn { background-color: #2f855a; color: #fff; padding: 10px 22px; border: none; border-radius: 4px; font-weight: 600; cursor: pointer; }
        .btn:hover { background-color: #22543d; }
        .result-box { margin-top: 22px; padding: 18px; background-color: #f0fff4; border: 2px solid #2f855a; border-radius: 6px; }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <h2 style="margin-top: 0; border-bottom: 2px solid #2f855a; padding-bottom: 8px;">Courses Offered &amp; Enrollment</h2>
    <p style="color: #555; font-size: 14px;">Select a course to enroll and automatically update the Master Page header banner.</p>

    <div class="form-group">
        <asp:Label ID="lblStudent" runat="server" Text="Student Name:" AssociatedControlID="txtStudent"></asp:Label>
        <asp:TextBox ID="txtStudent" runat="server" CssClass="form-control" placeholder="Enter Student Name"></asp:TextBox>
    </div>

    <div class="form-group">
        <asp:Label ID="lblCourse" runat="server" Text="Select Course:" AssociatedControlID="ddlCourse"></asp:Label>
        <asp:DropDownList ID="ddlCourse" runat="server" CssClass="form-control">
            <asp:ListItem Text="ASP.NET Web Forms Development (CS-401)" Value="ASP.NET Web Forms Development|CS-401|4 Credits" />
            <asp:ListItem Text="Database Management Systems (CS-402)" Value="Database Management Systems|CS-402|4 Credits" />
            <asp:ListItem Text="Cloud Computing &amp; DevOps (IT-405)" Value="Cloud Computing &amp; DevOps|IT-405|3 Credits" />
            <asp:ListItem Text="Artificial Intelligence (CS-408)" Value="Artificial Intelligence|CS-408|4 Credits" />
        </asp:DropDownList>
    </div>

    <asp:Button ID="btnEnroll" runat="server" Text="Enroll in Course" CssClass="btn" OnClick="btnEnroll_Click" />

    <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
        <h3 style="margin-top: 0; color: #22543d;">Enrolled Courses List</h3>
        <asp:Label ID="lblCoursesTable" runat="server"></asp:Label>
    </asp:Panel>
</asp:Content>
