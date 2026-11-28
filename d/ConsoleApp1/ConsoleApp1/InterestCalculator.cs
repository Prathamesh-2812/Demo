using System;

namespace ConsoleApp1
{
    public class InterestCalculator
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("       SIMPLE & COMPOUND INTEREST CALCULATOR      ");
                Console.WriteLine("==================================================");

                Console.Write("Enter Principal Amount (P): ");
                double p = Convert.ToDouble(Console.ReadLine());

                Console.Write("Enter Annual Interest Rate (R in %): ");
                double r = Convert.ToDouble(Console.ReadLine());

                Console.Write("Enter Time Period (T in years): ");
                double t = Convert.ToDouble(Console.ReadLine());

                if (p <= 0 || r <= 0 || t <= 0)
                {
                    Console.WriteLine("Error: Principal, Rate, and Time must be greater than zero.");
                }
                else
                {
                    double si = (p * r * t) / 100.0;
                    double totalSiAmount = p + si;

                    double ciAmount = p * Math.Pow(1 + (r / 100.0), t);
                    double ci = ciAmount - p;

                    Console.WriteLine("\n--- Results ---");
                    Console.WriteLine($"Principal         : ₹{p:N2}");
                    Console.WriteLine($"Interest Rate     : {r}% per annum");
                    Console.WriteLine($"Time Period       : {t} year(s)");
                    Console.WriteLine($"Simple Interest   : ₹{si:N2} | Total: ₹{totalSiAmount:N2}");
                    Console.WriteLine($"Compound Interest : ₹{ci:N2} | Total: ₹{ciAmount:N2}");
                }

                Console.Write("\nDo you want to calculate again? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
