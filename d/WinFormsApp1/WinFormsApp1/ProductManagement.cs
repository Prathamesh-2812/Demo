using System;
using System.Data;
using System.Drawing;
using System.Windows.Forms;
using System.Data.SqlClient;

namespace WinFormsApp1
{
    public partial class ProductManagement : Form
    {
        private DataTable dtProducts = new DataTable();
        private bool isLoadingCategories = false;

        public ProductManagement()
        {
            InitializeComponent();
            LoadCategoriesDisconnected();
            LoadProductsDisconnected();
            LoadAutoSuggestConnected();
        }

        private string ConnectionString => DbConfig.ConnectionString;

        // Disconnected Architecture: Load Category ComboBoxes using SqlDataAdapter + DataTable
        private void LoadCategoriesDisconnected()
        {
            try
            {
                isLoadingCategories = true;
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    SqlDataAdapter da = new SqlDataAdapter("SELECT CategoryId, CategoryName FROM Category ORDER BY CategoryId", conn);
                    DataTable dtCat = new DataTable();
                    da.Fill(dtCat);

                    cmbCategory.DataSource = dtCat.Copy();
                    cmbCategory.DisplayMember = "CategoryName";
                    cmbCategory.ValueMember = "CategoryId";

                    DataTable dtFilter = dtCat.Copy();
                    DataRow allRow = dtFilter.NewRow();
                    allRow["CategoryId"] = 0;
                    allRow["CategoryName"] = "-- All Categories --";
                    dtFilter.Rows.InsertAt(allRow, 0);

                    cmbFilterCategory.DataSource = dtFilter;
                    cmbFilterCategory.DisplayMember = "CategoryName";
                    cmbFilterCategory.ValueMember = "CategoryId";
                }
            }
            catch { }
            finally
            {
                isLoadingCategories = false;
            }
        }

        // Disconnected Architecture: Load Products + Category into DataSet & bind DataGridView
        private void LoadProductsDisconnected()
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    string sql = @"
                        SELECT p.ProductId, p.ProductName, p.CategoryId, c.CategoryName, p.Price, p.StockQty
                        FROM Product p
                        LEFT JOIN Category c ON p.CategoryId = c.CategoryId
                        ORDER BY p.ProductId ASC";

                    SqlDataAdapter da = new SqlDataAdapter(sql, conn);
                    DataSet ds = new DataSet();
                    da.Fill(ds, "Product");
                    dtProducts = ds.Tables["Product"];

                    dgvProducts.DataSource = dtProducts;
                    if (dgvProducts.Columns["CategoryId"] != null)
                        dgvProducts.Columns["CategoryId"].Visible = false;

                    UpdateCategoryStockScalar(0, "All Categories");
                }
            }
            catch { }
        }

        // Connected Architecture: Populate TextBox Auto-Suggest using SqlDataReader
        private void LoadAutoSuggestConnected()
        {
            try
            {
                AutoCompleteStringCollection suggestions = new AutoCompleteStringCollection();
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    using (SqlCommand cmd = new SqlCommand("SELECT ProductName FROM Product", conn))
                    using (SqlDataReader reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            suggestions.Add(reader["ProductName"].ToString());
                        }
                    }
                }
                txtProductName.AutoCompleteCustomSource = suggestions;
                txtSearchName.AutoCompleteCustomSource = suggestions;
            }
            catch { }
        }

        // Connected Architecture: Calculate Category-wise Stock using ExecuteScalar()
        private void UpdateCategoryStockScalar(int categoryId, string categoryName)
        {
            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = categoryId == 0
                        ? "SELECT ISNULL(SUM(StockQty), 0) FROM Product"
                        : "SELECT ISNULL(SUM(StockQty), 0) FROM Product WHERE CategoryId = @CatId";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        if (categoryId != 0) cmd.Parameters.AddWithValue("@CatId", categoryId);
                        int totalStock = Convert.ToInt32(cmd.ExecuteScalar());
                        lblCategoryStock.Text = $"Category Stock ({categoryName}): {totalStock} unit(s) in stock";
                    }
                }
            }
            catch { }
        }

        // Connected Architecture: Add Product using ExecuteNonQuery()
        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtProductName.Text) ||
                !decimal.TryParse(txtPrice.Text.Trim(), out decimal price) ||
                !int.TryParse(txtStockQty.Text.Trim(), out int stockQty))
            {
                MessageBox.Show("Please enter Product Name, Price, and Stock Qty.", "Validation", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            bool hasCustomId = int.TryParse(txtProductId.Text.Trim(), out int productId);
            int catId = cmbCategory.SelectedValue != null ? Convert.ToInt32(cmbCategory.SelectedValue) : 1;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = hasCustomId
                        ? @"SET IDENTITY_INSERT Product ON;
                            INSERT INTO Product (ProductId, ProductName, CategoryId, Price, StockQty)
                            VALUES (@Id, @Name, @CatId, @Price, @Stock);
                            SET IDENTITY_INSERT Product OFF;"
                        : @"INSERT INTO Product (ProductName, CategoryId, Price, StockQty)
                            VALUES (@Name, @CatId, @Price, @Stock);";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        if (hasCustomId) cmd.Parameters.AddWithValue("@Id", productId);
                        cmd.Parameters.AddWithValue("@Name", txtProductName.Text.Trim());
                        cmd.Parameters.AddWithValue("@CatId", catId);
                        cmd.Parameters.AddWithValue("@Price", price);
                        cmd.Parameters.AddWithValue("@Stock", stockQty);

                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = "✓ Product added successfully (ExecuteNonQuery)!";
                            LoadProductsDisconnected();
                            LoadAutoSuggestConnected();
                            btnClear_Click(this, EventArgs.Empty);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
                MessageBox.Show("Database Error:\n" + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        // Connected Architecture: Modify Product using ExecuteNonQuery()
        private void btnModify_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtProductId.Text.Trim(), out int productId) ||
                !decimal.TryParse(txtPrice.Text.Trim(), out decimal price) ||
                !int.TryParse(txtStockQty.Text.Trim(), out int stockQty))
            {
                MessageBox.Show("Please select a product and enter valid Price & Stock.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            int catId = cmbCategory.SelectedValue != null ? Convert.ToInt32(cmbCategory.SelectedValue) : 1;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = @"UPDATE Product
                                   SET ProductName = @Name, CategoryId = @CatId, Price = @Price, StockQty = @Stock
                                   WHERE ProductId = @Id";

                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@Id", productId);
                        cmd.Parameters.AddWithValue("@Name", txtProductName.Text.Trim());
                        cmd.Parameters.AddWithValue("@CatId", catId);
                        cmd.Parameters.AddWithValue("@Price", price);
                        cmd.Parameters.AddWithValue("@Stock", stockQty);

                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Product ID {productId} modified successfully!";
                            LoadProductsDisconnected();
                            LoadAutoSuggestConnected();
                        }
                        else
                        {
                            lblStatus.ForeColor = Color.DarkOrange;
                            lblStatus.Text = $"Product ID {productId} not found.";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Connected Architecture: Delete Product using ExecuteNonQuery()
        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (!int.TryParse(txtProductId.Text.Trim(), out int productId))
            {
                MessageBox.Show("Please enter or select a valid Product ID.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (MessageBox.Show($"Delete Product ID {productId}?", "Confirm", MessageBoxButtons.YesNo, MessageBoxIcon.Question) != DialogResult.Yes)
                return;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    using (SqlCommand cmd = new SqlCommand("DELETE FROM Product WHERE ProductId = @Id", conn))
                    {
                        cmd.Parameters.AddWithValue("@Id", productId);
                        int rows = cmd.ExecuteNonQuery();
                        if (rows > 0)
                        {
                            lblStatus.ForeColor = Color.DarkGreen;
                            lblStatus.Text = $"✓ Product ID {productId} deleted!";
                            LoadProductsDisconnected();
                            LoadAutoSuggestConnected();
                            btnClear_Click(this, EventArgs.Empty);
                        }
                        else
                        {
                            lblStatus.ForeColor = Color.DarkOrange;
                            lblStatus.Text = $"Product ID {productId} not found.";
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Connected Architecture: Search Product by Name using ExecuteReader() & SqlDataReader
        private void btnSearch_Click(object sender, EventArgs e)
        {
            string search = txtSearchName.Text.Trim();
            if (string.IsNullOrWhiteSpace(search))
            {
                MessageBox.Show("Enter a Product Name to search.", "Warning", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                {
                    conn.Open();
                    string sql = "SELECT TOP 1 ProductId, ProductName, CategoryId, Price, StockQty FROM Product WHERE ProductName LIKE @Name";
                    using (SqlCommand cmd = new SqlCommand(sql, conn))
                    {
                        cmd.Parameters.AddWithValue("@Name", "%" + search + "%");
                        using (SqlDataReader reader = cmd.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                txtProductId.Text = reader["ProductId"].ToString();
                                txtProductName.Text = reader["ProductName"].ToString();
                                if (reader["CategoryId"] != DBNull.Value)
                                    cmbCategory.SelectedValue = Convert.ToInt32(reader["CategoryId"]);
                                txtPrice.Text = reader["Price"].ToString();
                                txtStockQty.Text = reader["StockQty"].ToString();

                                lblStatus.ForeColor = Color.DarkGreen;
                                lblStatus.Text = $"✓ Found '{txtProductName.Text}' using SqlDataReader!";
                            }
                            else
                            {
                                lblStatus.ForeColor = Color.DarkOrange;
                                lblStatus.Text = $"No product matching '{search}' found.";
                            }
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                lblStatus.ForeColor = Color.Red;
                lblStatus.Text = "Error: " + ex.Message;
            }
        }

        // Disconnected Architecture: Filter Category-wise Product Stock using DataView
        private void cmbFilterCategory_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (isLoadingCategories || dtProducts.Columns.Count == 0 || cmbFilterCategory.SelectedValue == null)
                return;

            int catId;
            if (!int.TryParse(cmbFilterCategory.SelectedValue.ToString(), out catId))
                return;

            DataView dv = new DataView(dtProducts);
            if (catId != 0)
                dv.RowFilter = $"CategoryId = {catId}";

            dgvProducts.DataSource = dv;
            UpdateCategoryStockScalar(catId, cmbFilterCategory.Text);
        }

        private void btnLoadAll_Click(object sender, EventArgs e)
        {
            LoadCategoriesDisconnected();
            LoadProductsDisconnected();
            LoadAutoSuggestConnected();
            lblStatus.ForeColor = Color.DarkBlue;
            lblStatus.Text = $"✓ Loaded {dtProducts.Rows.Count} product(s) using SqlDataAdapter & DataSet.";
        }

        private void btnClear_Click(object sender, EventArgs e)
        {
            txtProductId.Clear();
            txtProductName.Clear();
            txtPrice.Clear();
            txtStockQty.Clear();
            if (cmbCategory.Items.Count > 0) cmbCategory.SelectedIndex = 0;
            txtProductName.Focus();
        }

        private void dgvProducts_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dgvProducts.Rows[e.RowIndex];
                if (row.Cells["ProductId"].Value != null) txtProductId.Text = row.Cells["ProductId"].Value.ToString();
                if (row.Cells["ProductName"].Value != null) txtProductName.Text = row.Cells["ProductName"].Value.ToString();
                if (row.Cells["CategoryId"].Value != null && row.Cells["CategoryId"].Value != DBNull.Value)
                    cmbCategory.SelectedValue = Convert.ToInt32(row.Cells["CategoryId"].Value);
                if (row.Cells["Price"].Value != null) txtPrice.Text = row.Cells["Price"].Value.ToString();
                if (row.Cells["StockQty"].Value != null) txtStockQty.Text = row.Cells["StockQty"].Value.ToString();
            }
        }
    }
}
