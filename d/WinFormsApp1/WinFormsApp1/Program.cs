namespace WinFormsApp1
{
    internal static class Program
    {
        /// <summary>
        ///  The main entry point for the application.
        /// </summary>
        [STAThread]
        static void Main()
        {
            ApplicationConfiguration.Initialize();
            DbConfig.CheckAndInitDb();

            // Default: Launches the Master Dashboard with all 21 questions
            Application.Run(new InsertStudent());

            // If your teacher or exam slip requires running a specific question directly,
            // just comment the line above and uncomment one of the lines below:

            // --- Set 1: Basic Operations ---
            // Application.Run(new InsertStudent());
            // Application.Run(new DisconnectedDataTable());
            // Application.Run(new ExecuteScalarCount());
            // Application.Run(new DisconnectedDataSet());
            // Application.Run(new InsertRecord());
            // Application.Run(new DataReaderConnected());

            // --- Set 2: CRUD & Search ---
            // Application.Run(new UpdateRecord());
            // Application.Run(new DeleteRecord());
            // Application.Run(new SearchStudent());
            // Application.Run(new NavigateRecords());
            // Application.Run(new SqlCommandBuilderDemo());

            // --- Set 3: Filter, Aggregates & Stored Procedures ---
            // Application.Run(new FilterComboBoxDataView());
            // Application.Run(new AggregateExecuteScalar());
            // Application.Run(new StoredProcedureInsert());
            // Application.Run(new StoredProcedureOutput());
            // Application.Run(new LoginAuthentication());

            // --- Set 4: Transactions, Relations & Utilities ---
            // Application.Run(new TransactionCommitRollback());
            // Application.Run(new MasterDetailDataRelation());
            // Application.Run(new MultipleResultSetsNextResult());
            // Application.Run(new ListViewSqlDataReader());
            // Application.Run(new ExportCsvStreamWriter());
        }
    }
}
