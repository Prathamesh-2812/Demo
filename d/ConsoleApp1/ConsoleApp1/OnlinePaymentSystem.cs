using System;

namespace ConsoleApp1
{
    // Delegate for payment processing
    public delegate bool PaymentProcessDelegate(decimal amount);

    // Event arguments for payment success notification
    public class PaymentSuccessEventArgs : EventArgs
    {
        public string TransactionId { get; }
        public string Method { get; }
        public decimal Amount { get; }
        public DateTime Timestamp { get; }

        public PaymentSuccessEventArgs(string transactionId, string method, decimal amount)
        {
            TransactionId = transactionId;
            Method = method;
            Amount = amount;
            Timestamp = DateTime.Now;
        }
    }

    // Interface for Payment Methods
    public interface IPayment
    {
        string TransactionId { get; }
        string PaymentMethodName { get; }
        decimal Amount { get; set; }

        event EventHandler<PaymentSuccessEventArgs> PaymentSucceeded;
        bool ProcessPayment(decimal amount);
    }

    // Base helper class to share event invocation logic
    public abstract class BasePayment : IPayment
    {
        public string TransactionId { get; protected set; } = Guid.NewGuid().ToString("N").Substring(0, 8).ToUpper();
        public abstract string PaymentMethodName { get; }
        public decimal Amount { get; set; }

        public event EventHandler<PaymentSuccessEventArgs> PaymentSucceeded;

        public abstract bool ProcessPayment(decimal amount);

        protected void OnPaymentSucceeded()
        {
            PaymentSucceeded?.Invoke(this, new PaymentSuccessEventArgs(TransactionId, PaymentMethodName, Amount));
        }
    }

    // 1. UPI Payment
    public class UpiPayment : BasePayment
    {
        public string UpiId { get; set; }
        public override string PaymentMethodName => "UPI";

        public UpiPayment(string upiId)
        {
            UpiId = upiId;
        }

        public override bool ProcessPayment(decimal amount)
        {
            if (amount <= 0) return false;
            Amount = amount;
            Console.WriteLine($"Connecting to UPI Gateway for ID '{UpiId}'...");
            Console.WriteLine($"Debiting ₹{Amount:N2} via UPI...");
            OnPaymentSucceeded();
            return true;
        }
    }

    // 2. Credit Card Payment
    public class CreditCardPayment : BasePayment
    {
        public string CardNumber { get; set; }
        public string CardHolder { get; set; }
        public override string PaymentMethodName => "Credit Card";

        public CreditCardPayment(string cardNumber, string cardHolder)
        {
            CardNumber = cardNumber;
            CardHolder = cardHolder;
        }

        public override bool ProcessPayment(decimal amount)
        {
            if (amount <= 0) return false;
            Amount = amount;
            string masked = CardNumber.Length >= 4 ? $"****-****-****-{CardNumber.Substring(CardNumber.Length - 4)}" : CardNumber;
            Console.WriteLine($"Authorizing Credit Card ({masked}) for {CardHolder}...");
            Console.WriteLine($"Charging ₹{Amount:N2} to Credit Card...");
            OnPaymentSucceeded();
            return true;
        }
    }

    // 3. Debit Card Payment
    public class DebitCardPayment : BasePayment
    {
        public string CardNumber { get; set; }
        public string BankName { get; set; }
        public override string PaymentMethodName => "Debit Card";

        public DebitCardPayment(string cardNumber, string bankName)
        {
            CardNumber = cardNumber;
            BankName = bankName;
        }

        public override bool ProcessPayment(decimal amount)
        {
            if (amount <= 0) return false;
            Amount = amount;
            string masked = CardNumber.Length >= 4 ? $"****-****-****-{CardNumber.Substring(CardNumber.Length - 4)}" : CardNumber;
            Console.WriteLine($"Verifying Debit Card ({masked}) with {BankName}...");
            Console.WriteLine($"Transferring ₹{Amount:N2} from Bank Account...");
            OnPaymentSucceeded();
            return true;
        }
    }

    public class OnlinePaymentSystem
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n============================================================");
                Console.WriteLine("    ONLINE PAYMENT SYSTEM (INTERFACE, DELEGATES & EVENTS)   ");
                Console.WriteLine("============================================================");
                Console.WriteLine("Select Payment Method:");
                Console.WriteLine("1. UPI");
                Console.WriteLine("2. Credit Card");
                Console.WriteLine("3. Debit Card");
                Console.Write("Enter choice (1-3): ");

                if (!int.TryParse(Console.ReadLine(), out int choice) || choice < 1 || choice > 3)
                {
                    Console.WriteLine("Invalid payment method choice.");
                }
                else
                {
                    Console.Write("Enter Payment Amount (₹): ");
                    if (!decimal.TryParse(Console.ReadLine(), out decimal amount) || amount <= 0)
                    {
                        Console.WriteLine("Invalid amount! Payment amount must be greater than zero.");
                    }
                    else
                    {
                        IPayment payment;

                        switch (choice)
                        {
                            case 1:
                                Console.Write("Enter UPI ID (e.g., user@upi): ");
                                string upi = Console.ReadLine() ?? "user@upi";
                                payment = new UpiPayment(upi);
                                break;
                            case 2:
                                Console.Write("Enter Credit Card Number: ");
                                string ccNum = Console.ReadLine() ?? "1234567812345678";
                                Console.Write("Enter Card Holder Name  : ");
                                string holder = Console.ReadLine() ?? "Customer";
                                payment = new CreditCardPayment(ccNum, holder);
                                break;
                            default:
                                Console.Write("Enter Debit Card Number : ");
                                string dcNum = Console.ReadLine() ?? "8765432187654321";
                                Console.Write("Enter Bank Name         : ");
                                string bank = Console.ReadLine() ?? "State Bank";
                                payment = new DebitCardPayment(dcNum, bank);
                                break;
                        }

                        // Subscribe to the PaymentSucceeded event
                        payment.PaymentSucceeded += NotifyPaymentSuccess;

                        // Use Delegate to invoke payment processing
                        PaymentProcessDelegate processDelegate = payment.ProcessPayment;
                        Console.WriteLine();
                        bool status = processDelegate(amount);

                        if (!status)
                        {
                            Console.WriteLine("Payment processing failed.");
                        }
                    }
                }

                Console.Write("\nMake another online payment? (y/n): ");
                string input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }

        // Event handler method
        private static void NotifyPaymentSuccess(object sender, PaymentSuccessEventArgs e)
        {
            Console.WriteLine("\n[NOTIFICATION] >>> PAYMENT SUCCESSFUL! <<<");
            Console.WriteLine($"  Transaction ID : {e.TransactionId}");
            Console.WriteLine($"  Payment Method : {e.Method}");
            Console.WriteLine($"  Amount Paid    : ₹{e.Amount:N2}");
            Console.WriteLine($"  Timestamp      : {e.Timestamp:dd-MMM-yyyy hh:mm:ss tt}");
        }
    }
}
