using System;
using System.Configuration;
using System.Data;
using System.Data.SqlClient;

namespace WebApplication1
{
    /// <summary>
    /// Shared ADO.NET helper for SQL Server operations with graceful fallback.
    /// </summary>
    public static class DbHelper
    {
        public static string ConnectionString
        {
            get
            {
                ConnectionStringSettings cs = ConfigurationManager.ConnectionStrings["CollegeDBConnectionString"];
                return cs != null ? cs.ConnectionString : string.Empty;
            }
        }

        public static bool TryExecuteNonQuery(string query, params SqlParameter[] parameters)
        {
            if (string.IsNullOrEmpty(ConnectionString))
                return false;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                using (SqlCommand cmd = new SqlCommand(query, conn))
                {
                    if (parameters != null && parameters.Length > 0)
                    {
                        cmd.Parameters.AddRange(parameters);
                    }
                    conn.Open();
                    cmd.ExecuteNonQuery();
                    return true;
                }
            }
            catch
            {
                return false;
            }
        }

        public static DataTable TryGetDataTable(string query, params SqlParameter[] parameters)
        {
            if (string.IsNullOrEmpty(ConnectionString))
                return null;

            try
            {
                using (SqlConnection conn = new SqlConnection(ConnectionString))
                using (SqlCommand cmd = new SqlCommand(query, conn))
                {
                    if (parameters != null && parameters.Length > 0)
                    {
                        cmd.Parameters.AddRange(parameters);
                    }
                    DataTable dt = new DataTable();
                    using (SqlDataAdapter da = new SqlDataAdapter(cmd))
                    {
                        da.Fill(dt);
                    }
                    return dt;
                }
            }
            catch
            {
                return null;
            }
        }
    }
}
