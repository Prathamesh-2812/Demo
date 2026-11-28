<%@ Page Title="Content Page 2" Language="C#" MasterPageFile="~/Site.Master" AutoEventWireup="true" CodeBehind="ContentPage2.aspx.cs" Inherits="WebApplication1.ContentPage2" %>
<%@ MasterType VirtualPath="~/Site.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .info-card {
            background-color: #fffaf0;
            border: 1px solid #feebc8;
            border-left: 4px solid #dd6b20;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 25px;
            font-size: 14px;
            line-height: 1.5;
            color: #7b341e;
        }
        .btn-group {
            margin-bottom: 20px;
        }
        .btn-action {
            color: #ffffff;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 10px;
            margin-bottom: 10px;
        }
        .btn-read {
            background-color: #319795;
        }
        .btn-read:hover {
            background-color: #285e61;
        }
        .btn-alert {
            background-color: #e53e3e;
        }
        .btn-alert:hover {
            background-color: #9b2c2c;
        }
        .btn-reset {
            background-color: #718096;
        }
        .btn-reset:hover {
            background-color: #4a5568;
        }
        .display-box {
            margin-top: 25px;
            padding: 18px 22px;
            background-color: #edf2f7;
            border: 1px solid #cbd5e0;
            border-radius: 5px;
            font-size: 14px;
        }
        .display-box h4 {
            margin-top: 0;
            color: #2d3748;
            margin-bottom: 10px;
        }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <div>
        <h2 style="color: #2d3748; margin-top: 0;">Content Page 2: Reading &amp; Styling Master Page Control</h2>
        
        <div class="info-card">
            <strong>Demonstration:</strong> This second Content Page illustrates reading values currently held in the Master Page's control, as well as updating the Master header from this page.
        </div>

        <div class="btn-group">
            <!-- Button to read Master Page control -->
            <asp:Button ID="btnReadMaster" runat="server" Text="Read Current Master Value" CssClass="btn-action btn-read" OnClick="btnReadMaster_Click" />
            
            <!-- Button to set Urgent Exam Notice on Master Page -->
            <asp:Button ID="btnSetAlert" runat="server" Text="Post Exam Alert on Master" CssClass="btn-action btn-alert" OnClick="btnSetAlert_Click" />

            <!-- Button to reset Master Page control to default -->
            <asp:Button ID="btnResetMaster" runat="server" Text="Reset Master to Default" CssClass="btn-action btn-reset" OnClick="btnResetMaster_Click" />
        </div>

        <asp:Panel ID="pnlDisplay" runat="server" Visible="false" CssClass="display-box">
            <h4>Content Page 2 Output</h4>
            <asp:Label ID="lblDisplayResult" runat="server"></asp:Label>
        </asp:Panel>
    </div>
</asp:Content>
