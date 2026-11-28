using System;

namespace ConsoleApp1
{
    public class ElectricityBill
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("              SLAB-WISE ELECTRICITY BILL          ");
                Console.WriteLine("==================================================");

                Console.Write("Enter Consumer Name: ");
                string name = Console.ReadLine() ?? "Consumer";

                Console.Write("Enter Units Consumed: ");
                if (!double.TryParse(Console.ReadLine(), out double units) || units < 0)
                {
                    Console.WriteLine("Invalid input! Units cannot be negative.");
                }
                else
                {
                    double billAmount = 0.0;
                    double fixedCharges = 50.0;

                    if (units <= 100)
                    {
                        billAmount = units * 1.50;
                    }
                    else if (units <= 200)
                    {
                        billAmount = (100 * 1.50) + ((units - 100) * 2.50);
                    }
                    else
                    {
                        billAmount = (100 * 1.50) + (100 * 2.50) + ((units - 200) * 3.50);
                    }

                    double total = billAmount + fixedCharges;

                    Console.WriteLine("\n------------- ELECTRICITY BILL -------------");
                    Console.WriteLine($"Consumer Name       : {name}");
                    Console.WriteLine($"Units Consumed      : {units}");
                    Console.WriteLine($"Energy Charges      : ₹{billAmount:N2}");
                    Console.WriteLine($"Fixed Meter Charges : ₹{fixedCharges:N2}");
                    Console.WriteLine("--------------------------------------------");
                    Console.WriteLine($"Total Bill Payable  : ₹{total:N2}");
                    Console.WriteLine("--------------------------------------------");
                }

                Console.Write("\nCalculate for another consumer? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
