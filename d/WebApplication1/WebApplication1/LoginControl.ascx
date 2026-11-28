<%@ Control Language="C#" AutoEventWireup="true" CodeBehind="LoginControl.ascx.cs" Inherits="WebApplication1.LoginControl" %>

<div style="background-color: #fcfcfc; border: 1px solid #dcdde1; padding: 20px; border-radius: 6px; max-width: 450px;">
    <h3 style="margin-top: 0; color: #2f3640; border-bottom: 2px solid #718093; padding-bottom: 6px;">
        <asp:Label ID="lblTitle" runat="server" Text="Portal Authentication"></asp:Label>
    </h3>

    <div style="margin-bottom: 14px;">
        <label style="display:block; margin-bottom:5px; font-weight:600; font-size:13px; color:#2f3640;">Username:</label>
        <asp:TextBox ID="txtUsername" runat="server" style="width:100%; padding:8px 10px; border:1px solid #ccc; border-radius:4px; box-sizing:border-box; font-size:13px;" placeholder="Enter account username"></asp:TextBox>
    </div>

    <div style="margin-bottom: 14px;">
        <label style="display:block; margin-bottom:5px; font-weight:600; font-size:13px; color:#2f3640;">Password:</label>
        <asp:TextBox ID="txtPassword" runat="server" TextMode="Password" style="width:100%; padding:8px 10px; border:1px solid #ccc; border-radius:4px; box-sizing:border-box; font-size:13px;" placeholder="Enter account password"></asp:TextBox>
    </div>

    <div style="margin-bottom: 10px;">
        <asp:Button ID="btnUserControlLogin" runat="server" Text="Sign In via User Control" style="background-color:#273c75; color:white; padding:8px 18px; border:none; border-radius:4px; font-weight:600; cursor:pointer;" OnClick="btnUserControlLogin_Click" />
    </div>
</div>
