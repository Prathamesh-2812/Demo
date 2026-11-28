using System;

namespace ConsoleApp1
{
    public class SwapNumbers
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("            SWAPPING TWO NUMBERS DEMO             ");
                Console.WriteLine("==================================================");

                Console.Write("Enter First Number (A): ");
                int a = Convert.ToInt32(Console.ReadLine());

                Console.Write("Enter Second Number (B): ");
                int b = Convert.ToInt32(Console.ReadLine());

                Console.WriteLine($"\nInitial Values: A = {a}, B = {b}");

                // 1. Using temporary variable
                int tempA = a;
                int tempB = b;
                int temp = tempA;
                tempA = tempB;
                tempB = temp;
                Console.WriteLine($"1. Swapped using Temporary Variable : A = {tempA}, B = {tempB}");

                // 2. Without temporary variable (using + and -)
                int numA = a;
                int numB = b;
                numA = numA + numB;
                numB = numA - numB;
                numA = numA - numB;
                Console.WriteLine($"2. Swapped without Temporary Variable: A = {numA}, B = {numB}");

                Console.Write("\nDo you want to swap another pair? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
