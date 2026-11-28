using System;

namespace ConsoleApp1
{
    public class LeapYearChecker
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("                   LEAP YEAR CHECKER              ");
                Console.WriteLine("==================================================");

                Console.Write("Enter a year: ");
                if (!int.TryParse(Console.ReadLine(), out int year) || year <= 0)
                {
                    Console.WriteLine("Invalid input! Please enter a positive integer year.");
                }
                else
                {
                    bool isLeapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

                    if (isLeapYear)
                    {
                        Console.WriteLine($"Result: {year} IS a Leap Year (366 days).");
                    }
                    else
                    {
                        Console.WriteLine($"Result: {year} is NOT a Leap Year (365 days).");
                    }
                }

                Console.Write("\nCheck another year? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
