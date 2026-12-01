<%@ Page Title="Contact" Language="C#" MasterPageFile="~/CollegePortal.Master" AutoEventWireup="true" CodeBehind="Contact.aspx.cs" Inherits="WebApplication1.Contact" %>
<%@ MasterType VirtualPath="~/CollegePortal.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-weight: 600; margin-bottom: 5px; font-size: 14px; }
        .form-control { width: 100%; padding: 8px 12px; border: 1px solid #cbd5e0; border-radius: 4px; font-size: 14px; box-sizing: border-box; }
        .btn { background-color: #dd6b20; color: #fff; padding: 10px 22px; border: none; border-radius: 4px; font-weight: 600; cursor: pointer; }
        .btn:hover { background-color: #9c4221; }
        .result-box { margin-top: 22px; padding: 18px; background-color: #fffaf0; border: 2px solid #dd6b20; border-radius: 6px; }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <h2 style="margin-top: 0; border-bottom: 2px solid #dd6b20; padding-bottom: 8px;">Contact College Administration</h2>
    <p style="color: #555; font-size: 14px;">Submit an inquiry below. The Master Page header will reflect your submission status.</p>

    <div class="form-group">
        <asp:Label ID="lblSender" runat="server" Text="Your Name:" AssociatedControlID="txtSender"></asp:Label>
        <asp:TextBox ID="txtSender" runat="server" CssClass="form-control" placeholder="Enter your name"></asp:TextBox>
    </div>

    <div class="form-group">
        <asp:Label ID="lblEmail" runat="server" Text="Email:" AssociatedControlID="txtEmail"></asp:Label>
        <asp:TextBox ID="txtEmail" runat="server" CssClass="form-control" placeholder="Enter email"></asp:TextBox>
    </div>

    <div class="form-group">
        <asp:Label ID="lblMessage" runat="server" Text="Message / Query:" AssociatedControlID="txtMessage"></asp:Label>
        <asp:TextBox ID="txtMessage" runat="server" TextMode="MultiLine" Rows="3" CssClass="form-control" placeholder="Enter your message"></asp:TextBox>
    </div>

    <asp:Button ID="btnSend" runat="server" Text="Send Inquiry" CssClass="btn" OnClick="btnSend_Click" />

    <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
        <h3 style="margin-top: 0; color: #9c4221;">Submitted Inquiries</h3>
        <asp:Label ID="lblContactTable" runat="server"></asp:Label>
    </asp:Panel>
</asp:Content>
