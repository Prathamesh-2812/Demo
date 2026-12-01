using System;
using System.Data.SqlClient;
using System.IO;
using System.Text;
using System.Web.UI;

namespace WebApplication1
{
    public partial class FileUploadDemo : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
        }

        protected void btnUpload_Click(object sender, EventArgs e)
        {
            if (fileUploader.HasFile)
            {
                try
                {
                    string fileName = Path.GetFileName(fileUploader.FileName);
                    string extension = Path.GetExtension(fileName).ToLower();
                    int fileSize = fileUploader.PostedFile.ContentLength;

                    // 1. Validate File Size (Max 2MB = 2097152 bytes)
                    if (fileSize > 2097152)
                    {
                        lblResult.Text = "<span style='color:red; font-weight:bold;'>Error: File size exceeds the maximum limit of 2 MB.</span>";
                        imgPreview.Visible = false;
                        pnlResult.Visible = true;
                        return;
                    }

                    // 2. Validate Allowed Extensions
                    if (extension != ".jpg" && extension != ".jpeg" && extension != ".png" && extension != ".pdf" && extension != ".txt")
                    {
                        lblResult.Text = "<span style='color:red; font-weight:bold;'>Error: Invalid file format. Only JPG, PNG, PDF, and TXT files are allowed.</span>";
                        imgPreview.Visible = false;
                        pnlResult.Visible = true;
                        return;
                    }

                    // 3. Save File to Server Uploads Directory
                    string folderPath = Server.MapPath("~/Uploads/");
                    if (!Directory.Exists(folderPath))
                    {
                        Directory.CreateDirectory(folderPath);
                    }

                    string savedPath = Path.Combine(folderPath, fileName);
                    fileUploader.SaveAs(savedPath);

                    DbHelper.TryExecuteNonQuery(
                        "INSERT INTO UploadedFilesTbl (Title, FileName, FileSizeKB, ContentType) VALUES (@title, @fname, @size, @ctype)",
                        new SqlParameter("@title", txtFileTitle.Text.Trim()),
                        new SqlParameter("@fname", fileName),
                        new SqlParameter("@size", Math.Round(fileSize / 1024.0, 2)),
                        new SqlParameter("@ctype", fileUploader.PostedFile.ContentType)
                    );

                    // 4. Format and Display Output
                    StringBuilder sb = new StringBuilder();
                    sb.Append("<table style='width:100%; border-collapse: collapse; font-size: 14px;'>");
                    sb.AppendFormat("<tr style='border-bottom:1px solid #e8daef; padding: 6px 0;'><td style='font-weight:bold; width:35%;'>Document Title:</td><td>{0}</td></tr>", Server.HtmlEncode(txtFileTitle.Text));
                    sb.AppendFormat("<tr style='border-bottom:1px solid #e8daef; padding: 6px 0;'><td style='font-weight:bold;'>Original File Name:</td><td>{0}</td></tr>", Server.HtmlEncode(fileName));
                    sb.AppendFormat("<tr style='border-bottom:1px solid #e8daef; padding: 6px 0;'><td style='font-weight:bold;'>File Size:</td><td>{0:N2} KB ({1} bytes)</td></tr>", fileSize / 1024.0, fileSize);
                    sb.AppendFormat("<tr style='border-bottom:1px solid #e8daef; padding: 6px 0;'><td style='font-weight:bold;'>Content Type:</td><td>{0}</td></tr>", fileUploader.PostedFile.ContentType);
                    sb.AppendFormat("<tr><td style='font-weight:bold; padding-top: 6px;'>Server Save Location:</td><td style='padding-top: 6px;'>~/Uploads/{0}</td></tr>", Server.HtmlEncode(fileName));
                    sb.Append("</table>");

                    lblResult.Text = sb.ToString();

                    // If Image, show preview
                    if (extension == ".jpg" || extension == ".jpeg" || extension == ".png")
                    {
                        imgPreview.ImageUrl = "~/Uploads/" + fileName;
                        imgPreview.Visible = true;
                    }
                    else
                    {
                        imgPreview.Visible = false;
                    }

                    pnlResult.Visible = true;
                }
                catch (Exception ex)
                {
                    lblResult.Text = "<span style='color:red;'>Upload failed: " + Server.HtmlEncode(ex.Message) + "</span>";
                    imgPreview.Visible = false;
                    pnlResult.Visible = true;
                }
            }
            else
            {
                lblResult.Text = "<span style='color:red; font-weight:bold;'>Please select a file to upload.</span>";
                imgPreview.Visible = false;
                pnlResult.Visible = true;
            }
        }
    }
}
