using System;

namespace ConsoleApp1
{
    public class BankAccount
    {
        public string AccountNumber { get; set; }
        public string AccountHolderName { get; set; }
        public double Balance { get; private set; }

        public BankAccount(string accNo, string holderName, double initialBalance)
        {
            AccountNumber = accNo;
            AccountHolderName = holderName;
            Balance = initialBalance >= 500 ? initialBalance : 500;
        }

        public void Deposit(double amount)
        {
            if (amount > 0)
            {
                Balance += amount;
                Console.WriteLine($"Deposited ₹{amount:N2} successfully. New Balance: ₹{Balance:N2}");
            }
            else
            {
                Console.WriteLine("Deposit amount must be positive.");
            }
        }

        public void Withdraw(double amount)
        {
            if (amount <= 0)
            {
                Console.WriteLine("Withdrawal amount must be greater than zero.");
            }
            else if (Balance - amount < 500)
            {
                Console.WriteLine($"Transaction Failed! Minimum balance of ₹500 must be maintained. Current: ₹{Balance:N2}");
            }
            else
            {
                Balance -= amount;
                Console.WriteLine($"Withdrawn ₹{amount:N2} successfully. Remaining Balance: ₹{Balance:N2}");
            }
        }

        public void DisplayDetails()
        {
            Console.WriteLine($"Acc No: {AccountNumber} | Holder: {AccountHolderName} | Balance: ₹{Balance:N2}");
        }
    }

    public class BankAccountDemo
    {
        public static void Run()
        {
            Console.WriteLine("\n==================================================");
            Console.WriteLine("              BANK ACCOUNT OOP DEMO               ");
            Console.WriteLine("==================================================");

            Console.Write("Enter Account Number: ");
            string accNo = Console.ReadLine() ?? "AC1001";

            Console.Write("Enter Account Holder Name: ");
            string name = Console.ReadLine() ?? "User";

            Console.Write("Enter Initial Deposit (Min ₹500): ");
            double initBal = Convert.ToDouble(Console.ReadLine());

            BankAccount account = new BankAccount(accNo, name, initBal);

            char repeat;
            do
            {
                Console.WriteLine("\n--- Banking Menu ---");
                Console.WriteLine("1. Deposit Money");
                Console.WriteLine("2. Withdraw Money");
                Console.WriteLine("3. Check Balance & Details");
                Console.Write("Choose option (1-3): ");

                int opt = Convert.ToInt32(Console.ReadLine());
                switch (opt)
                {
                    case 1:
                        Console.Write("Enter amount to deposit: ₹");
                        double dep = Convert.ToDouble(Console.ReadLine());
                        account.Deposit(dep);
                        break;
                    case 2:
                        Console.Write("Enter amount to withdraw: ₹");
                        double with = Convert.ToDouble(Console.ReadLine());
                        account.Withdraw(with);
                        break;
                    case 3:
                        account.DisplayDetails();
                        break;
                    default:
                        Console.WriteLine("Invalid option.");
                        break;
                }

                Console.Write("\nPerform another bank transaction? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
