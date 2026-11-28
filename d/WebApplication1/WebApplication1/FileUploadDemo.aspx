<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="FileUploadDemo.aspx.cs" Inherits="WebApplication1.FileUploadDemo" %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title>File Upload Demonstration</title>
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
            border-bottom: 2px solid #8e44ad;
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
        .btn {
            background-color: #8e44ad;
            color: white;
            padding: 10px 24px;
            border: none;
            border-radius: 4px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #732d91;
        }
        .result-box {
            margin-top: 25px;
            padding: 20px;
            background-color: #f4ecf7;
            border-left: 5px solid #8e44ad;
            border-radius: 4px;
        }
        .result-box h3 {
            margin-top: 0;
            color: #5b2c6f;
            border-bottom: 1px solid #e8daef;
            padding-bottom: 8px;
        }
        .preview-img {
            max-width: 250px;
            max-height: 200px;
            border: 1px solid #ccc;
            border-radius: 4px;
            margin-top: 10px;
            display: block;
        }
    </style>
</head>
<body>
    <form id="form1" runat="server">
        <div class="container">
            <h2>File Upload Demonstration</h2>
            <p style="color: #666; font-size: 14px;">Upload an image or document (Max 2 MB, allowed: .jpg, .png, .pdf, .txt) and view the submitted file information below.</p>

            <div class="form-group">
                <asp:Label ID="lblTitle" runat="server" Text="Document / Photo Title:" AssociatedControlID="txtFileTitle"></asp:Label>
                <asp:TextBox ID="txtFileTitle" runat="server" CssClass="form-control" placeholder="Enter title or description"></asp:TextBox>
            </div>

            <div class="form-group">
                <asp:Label ID="lblFile" runat="server" Text="Select File to Upload:"></asp:Label>
                <asp:FileUpload ID="fileUploader" runat="server" CssClass="form-control" />
            </div>

            <div class="form-group">
                <asp:Button ID="btnUpload" runat="server" Text="Upload File" CssClass="btn" OnClick="btnUpload_Click" />
            </div>

            <!-- Display Uploaded Data Below Form -->
            <asp:Panel ID="pnlResult" runat="server" Visible="false" CssClass="result-box">
                <h3>Uploaded File Details</h3>
                <asp:Label ID="lblResult" runat="server"></asp:Label>
                <asp:Image ID="imgPreview" runat="server" Visible="false" CssClass="preview-img" AlternateText="Uploaded Image Preview" />
            </asp:Panel>
        </div>
    </form>
</body>
</html>
