using System;

namespace ConsoleApp1.BankingApp
{
    // Custom Exception for Insufficient Balance
    public class InsufficientBalanceException : Exception
    {
        public InsufficientBalanceException(string message) : base(message) { }
    }

    // Custom Exception for Invalid Transaction Amount
    public class InvalidTransactionAmountException : Exception
    {
        public InvalidTransactionAmountException(string message) : base(message) { }
    }

    public class BankAccount
    {
        public string AccountNumber { get; }
        public string HolderName { get; }
        public decimal Balance { get; private set; }

        public BankAccount(string accountNumber, string holderName, decimal initialDeposit)
        {
            if (initialDeposit < 0)
            {
                throw new InvalidTransactionAmountException("Initial deposit cannot be negative.");
            }

            AccountNumber = accountNumber;
            HolderName = holderName;
            Balance = initialDeposit;
        }

        public void Deposit(decimal amount)
        {
            if (amount <= 0)
            {
                throw new InvalidTransactionAmountException("Deposit amount must be greater than ₹0.");
            }

            Balance += amount;
            Console.WriteLine($"Successfully deposited ₹{amount:N2}. Current Balance: ₹{Balance:N2}");
        }

        public void Withdraw(decimal amount)
        {
            if (amount <= 0)
            {
                throw new InvalidTransactionAmountException("Withdrawal amount must be greater than ₹0.");
            }

            if (amount > Balance)
            {
                throw new InsufficientBalanceException($"Insufficient funds! Requested: ₹{amount:N2}, Available: ₹{Balance:N2}");
            }

            Balance -= amount;
            Console.WriteLine($"Successfully withdrawn ₹{amount:N2}. Remaining Balance: ₹{Balance:N2}");
        }

        public void DisplayBalance()
        {
            Console.WriteLine($"Account: {AccountNumber} | Holder: {HolderName} | Balance: ₹{Balance:N2}");
        }

        // Destructor / Finalizer to demonstrate Garbage Collection
        ~BankAccount()
        {
            Console.WriteLine($"[GC Finalizer] Unused BankAccount object ({AccountNumber} - {HolderName}) collected.");
        }
    }
}

namespace ConsoleApp1
{
    using ConsoleApp1.BankingApp;

    public class BankingExceptionAndGC
    {
        public static void Run()
        {
            Console.WriteLine("\n============================================================");
            Console.WriteLine("   BANKING APPLICATION (EXCEPTION HANDLING & GARBAGE COLL.) ");
            Console.WriteLine("============================================================");

            BankingApp.BankAccount? activeAccount = null;
            int choice = 0;

            do
            {
                Console.WriteLine("\n--- Banking Operations Menu ---");
                Console.WriteLine("1. Create New Account");
                Console.WriteLine("2. Deposit Money");
                Console.WriteLine("3. Withdraw Money");
                Console.WriteLine("4. Check Balance");
                Console.WriteLine("5. Demonstrate Garbage Collection (Unused Objects)");
                Console.WriteLine("0. Return to Main Menu");
                Console.Write("Enter choice (0-5): ");

                try
                {
                    choice = int.Parse(Console.ReadLine() ?? "");

                    switch (choice)
                    {
                        case 1:
                            Console.Write("Enter Account Number: ");
                            string accNo = Console.ReadLine() ?? "AC100";
                            Console.Write("Enter Holder Name   : ");
                            string holder = Console.ReadLine() ?? "Customer";
                            Console.Write("Enter Initial Deposit (₹): ");
                            decimal initBal = decimal.Parse(Console.ReadLine() ?? "0");

                            activeAccount = new BankingApp.BankAccount(accNo, holder, initBal);
                            Console.WriteLine("Account created successfully!");
                            activeAccount.DisplayBalance();
                            break;

                        case 2:
                            if (activeAccount == null)
                                throw new InvalidOperationException("No active account found. Please create an account first.");

                            Console.Write("Enter Deposit Amount (₹): ");
                            decimal depAmt = decimal.Parse(Console.ReadLine() ?? "0");
                            activeAccount.Deposit(depAmt);
                            break;

                        case 3:
                            if (activeAccount == null)
                                throw new InvalidOperationException("No active account found. Please create an account first.");

                            Console.Write("Enter Withdrawal Amount (₹): ");
                            decimal withAmt = decimal.Parse(Console.ReadLine() ?? "0");
                            activeAccount.Withdraw(withAmt);
                            break;

                        case 4:
                            if (activeAccount == null)
                                throw new InvalidOperationException("No active account found. Please create an account first.");

                            activeAccount.DisplayBalance();
                            break;

                        case 5:
                            DemonstrateGarbageCollection();
                            break;

                        case 0:
                            Console.WriteLine("Exiting Banking Application...");
                            break;

                        default:
                            Console.WriteLine("Invalid menu option! Please select between 0 and 5.");
                            break;
                    }
                }
                catch (FormatException)
                {
                    Console.WriteLine("[Error] Invalid input format! Please enter valid numeric values.");
                }
                catch (InvalidTransactionAmountException ex)
                {
                    Console.WriteLine($"[Transaction Error] {ex.Message}");
                }
                catch (InsufficientBalanceException ex)
                {
                    Console.WriteLine($"[Balance Error] {ex.Message}");
                }
                catch (InvalidOperationException ex)
                {
                    Console.WriteLine($"[Operation Error] {ex.Message}");
                }
                catch (Exception ex)
                {
                    Console.WriteLine($"[Unexpected Error] {ex.Message}");
                }
                finally
                {
                    if (choice != 0)
                    {
                        Console.WriteLine("[Finally Block] Transaction cycle completed.");
                    }
                }

            } while (choice != 0);
        }

        private static void DemonstrateGarbageCollection()
        {
            Console.WriteLine("\n--- Garbage Collection Demonstration ---");
            long memoryBefore = GC.GetTotalMemory(false);
            Console.WriteLine($"Managed Memory Before Creating Temporary Objects : {memoryBefore:N0} bytes");

            // Creating unused temporary objects in a separate method scope
            CreateTemporaryAccounts();

            long memoryAfterAlloc = GC.GetTotalMemory(false);
            Console.WriteLine($"Managed Memory After Creating Temporary Objects  : {memoryAfterAlloc:N0} bytes");

            Console.WriteLine("Triggering Garbage Collector (GC.Collect & GC.WaitForPendingFinalizers)...");
            GC.Collect();
            GC.WaitForPendingFinalizers();
            GC.Collect();

            long memoryAfterGC = GC.GetTotalMemory(true);
            Console.WriteLine($"Managed Memory After Garbage Collection          : {memoryAfterGC:N0} bytes");
        }

        private static void CreateTemporaryAccounts()
        {
            BankingApp.BankAccount temp1 = new BankingApp.BankAccount("TEMP-01", "Temp User 1", 1000);
            BankingApp.BankAccount temp2 = new BankingApp.BankAccount("TEMP-02", "Temp User 2", 2500);
            Console.WriteLine($"Created temporary accounts: {temp1.AccountNumber}, {temp2.AccountNumber}");
            // Objects become unreachable once this method returns
        }
    }
}
