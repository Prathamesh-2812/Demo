<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="ValidationCompareCustom.aspx.cs" Inherits="WebApplication1.ValidationCompareCustom" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>CompareValidator and CustomValidator Demo</title>
    <style type="text/css">
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 25px;
        }
        .container {
            max-width: 720px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }
        h2 {
            color: #2c3e50;
            margin-top: 0;
            border-bottom: 2px solid #e74c3c;
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 18px;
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
        .text-error {
            color: #c0392b;
            font-size: 13px;
            margin-top: 4px;
            display: block;
            font-weight: 500;
        }
        .val-summary-box {
            background-color: #fdedec;
            border: 1px solid #fadbd8;
            border-left: 5px solid #e74c3c;
            color: #78281f;
            padding: 14px 20px;
            border-radius: 4px;
            margin-bottom: 20px;
            font-size: 13.5px;
        }
        .val-summary-box ul {
            margin: 6px 0 0 20px;
            padding: 0;
        }
        .btn {
            background-color: #e74c3c;
            color: white;
            padding: 10px 24px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #c0392b;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #fbeee6;
            border-left: 5px solid #e74c3c;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #78281f;
            border-bottom: 1px solid #f5b7b1;
            padding-bottom: 8px;
        }
    </style>
    <script type="text/javascript">
        // Client-side CustomValidator Function
        function validateEvenNumber(source, args) {
            var val = parseInt(args.Value, 10);
            if (!isNaN(val) && val > 0 && val % 2 === 0) {
                args.IsValid = true;
            } else {
                args.IsValid = false;
            }
        }
    </script>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>CompareValidator &amp; CustomValidator Demo</h2>
            <p style="color: #666; font-size: 14px;">Demonstrates password comparison, and custom logic validation (Even Security Code) with results displayed below.</p>

            <asp:ValidationSummary ID="ValidationSummary1" runat="server" HeaderText="Please fix the validation errors:" CssClass="val-summary-box" />

            <!-- User ID -->
            <div class="form-group">
                <asp:Label ID="lblUserId" runat="server" Text="User ID / Username: *" AssociatedControlID="txtUserId"></asp:Label>
                <asp:TextBox ID="txtUserId" runat="server" CssClass="form-control" placeholder="Enter username"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvUserId" runat="server" ControlToValidate="txtUserId" ErrorMessage="User ID is required." CssClass="text-error" Display="Dynamic">* User ID is required.</asp:RequiredFieldValidator>
            </div>

            <!-- Password -->
            <div class="form-group">
                <asp:Label ID="lblPassword" runat="server" Text="Password: *" AssociatedControlID="txtPassword"></asp:Label>
                <asp:TextBox ID="txtPassword" runat="server" TextMode="Password" CssClass="form-control" placeholder="Enter password"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvPassword" runat="server" ControlToValidate="txtPassword" ErrorMessage="Password is required." CssClass="text-error" Display="Dynamic">* Password is required.</asp:RequiredFieldValidator>
            </div>

            <!-- Confirm Password with CompareValidator -->
            <div class="form-group">
                <asp:Label ID="lblConfirmPassword" runat="server" Text="Confirm Password: *" AssociatedControlID="txtConfirmPassword"></asp:Label>
                <asp:TextBox ID="txtConfirmPassword" runat="server" TextMode="Password" CssClass="form-control" placeholder="Re-enter password"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvConfirm" runat="server" ControlToValidate="txtConfirmPassword" ErrorMessage="Confirm Password is required." CssClass="text-error" Display="Dynamic">* Confirm Password is required.</asp:RequiredFieldValidator>
                <asp:CompareValidator ID="cmpPassword" runat="server" 
                    ControlToValidate="txtConfirmPassword" 
                    ControlToCompare="txtPassword" 
                    ErrorMessage="Passwords do not match." 
                    CssClass="text-error" 
                    Display="Dynamic">* Passwords do not match.</asp:CompareValidator>
            </div>

            <!-- Security Pin with CustomValidator (Even Number Check) -->
            <div class="form-group">
                <asp:Label ID="lblSecurityPin" runat="server" Text="Security Pin (Must be a positive EVEN number): *" AssociatedControlID="txtSecurityPin"></asp:Label>
                <asp:TextBox ID="txtSecurityPin" runat="server" CssClass="form-control" placeholder="e.g. 2468"></asp:TextBox>
                <asp:RequiredFieldValidator ID="rfvPin" runat="server" ControlToValidate="txtSecurityPin" ErrorMessage="Security Pin is required." CssClass="text-error" Display="Dynamic">* Security Pin is required.</asp:RequiredFieldValidator>
                <asp:CustomValidator ID="cvSecurityPin" runat="server" 
                    ControlToValidate="txtSecurityPin" 
                    ClientValidationFunction="validateEvenNumber" 
                    OnServerValidate="cvSecurityPin_ServerValidate" 
                    ErrorMessage="Security Pin must be a valid positive EVEN number (e.g. 2, 4, 8, 12, 100)." 
                    CssClass="text-error" 
                    Display="Dynamic">* Pin must be an EVEN number.</asp:CustomValidator>
            </div>

            <div class="form-group" style="margin-top: 25px;">
                <asp:Button ID="btnSubmit" runat="server" Text="Validate &amp; Submit" CssClass="btn" OnClick="btnSubmit_Click" />
            </div>

            <!-- Display Submitted Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>&#10004; Form Validation Successful!</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
            </asp:Panel>
        </div>
    </form>
</body>
</html>
