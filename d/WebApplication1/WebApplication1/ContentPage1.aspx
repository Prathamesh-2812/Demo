<%@ Page Title="Content Page 1" Language="C#" MasterPageFile="~/Site.Master" AutoEventWireup="true" CodeBehind="ContentPage1.aspx.cs" Inherits="WebApplication1.ContentPage1" %>
<%@ MasterType VirtualPath="~/Site.Master" %>

<asp:Content ID="Content1" ContentPlaceHolderID="head" runat="server">
    <style type="text/css">
        .info-card {
            background-color: #ebf8ff;
            border: 1px solid #bee3f8;
            border-left: 4px solid #3182ce;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 25px;
            font-size: 14px;
            line-height: 1.5;
            color: #2b6cb0;
        }
        .form-row {
            margin-bottom: 18px;
        }
        .form-row label {
            display: block;
            font-weight: 600;
            margin-bottom: 6px;
            color: #2d3748;
        }
        .form-input {
            width: 100%;
            padding: 9px 12px;
            border: 1px solid #cbd5e0;
            border-radius: 4px;
            font-size: 14px;
            box-sizing: border-box;
        }
        .form-input:focus {
            border-color: #3182ce;
            outline: none;
        }
        .btn-action {
            background-color: #3182ce;
            color: #ffffff;
            padding: 10px 22px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            margin-right: 10px;
        }
        .btn-action:hover {
            background-color: #2b6cb0;
        }
        .btn-findcontrol {
            background-color: #805ad5;
        }
        .btn-findcontrol:hover {
            background-color: #6b46c1;
        }
        .status-box {
            margin-top: 25px;
            padding: 15px 20px;
            background-color: #f0fff4;
            border: 1px solid #c6f6d5;
            border-left: 4px solid #38a169;
            border-radius: 4px;
            color: #22543d;
            font-size: 14px;
        }
        .code-snippet {
            background-color: #edf2f7;
            padding: 2px 5px;
            border-radius: 3px;
            font-family: Consolas, monospace;
            font-size: 13px;
            color: #805ad5;
        }
    </style>
</asp:Content>

<asp:Content ID="Content2" ContentPlaceHolderID="MainContent" runat="server">
    <div>
        <h2 style="color: #2d3748; margin-top: 0;">Content Page 1: Accessing Master Page Control</h2>
        
        <div class="info-card">
            <strong>Demonstration:</strong> This page shows how to access and modify a server control (e.g. <code>asp:Label</code>) defined inside the Master Page.
            We can update it via <span class="code-snippet">Master.MasterHeaderText</span> or using <span class="code-snippet">Master.FindControl("lblMasterHeaderInfo")</span>.
        </div>

        <div class="form-row">
            <asp:Label ID="lblInputMessage" runat="server" Text="Enter New Message for Master Page Header:" AssociatedControlID="txtMasterMessageInput"></asp:Label>
            <asp:TextBox ID="txtMasterMessageInput" runat="server" CssClass="form-input" placeholder="Type a message to push to the Master Page header..."></asp:TextBox>
        </div>

        <div class="form-row" style="margin-top: 20px;">
            <!-- Method 1: MasterType Property -->
            <asp:Button ID="btnUpdateStronglyTyped" runat="server" Text="Update via Master Property" CssClass="btn-action" OnClick="btnUpdateStronglyTyped_Click" />
            
            <!-- Method 2: Master.FindControl -->
            <asp:Button ID="btnUpdateFindControl" runat="server" Text="Update via Master.FindControl()" CssClass="btn-action btn-findcontrol" OnClick="btnUpdateFindControl_Click" />
        </div>

        <!-- Result / Confirmation Message -->
        <asp:Panel ID="pnlConfirmation" runat="server" Visible="false" CssClass="status-box">
            <asp:Label ID="lblConfirmation" runat="server"></asp:Label>
        </asp:Panel>
    </div>
</asp:Content>
