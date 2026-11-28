using System;

namespace ConsoleApp1
{
    public class ArmstrongNumber
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("            ARMSTRONG NUMBER CHECK (DO-WHILE)     ");
                Console.WriteLine("==================================================");

                Console.Write("Enter an integer number: ");
                int number = Convert.ToInt32(Console.ReadLine());

                int digits = number.ToString().Length;
                int sum = 0;
                int n = number;

                do
                {
                    int remainder = n % 10;
                    sum += (int)Math.Pow(remainder, digits);
                    n /= 10;
                } while (n > 0);

                Console.WriteLine($"\nInput Number : {number}");
                Console.WriteLine($"Power Sum    : {sum}");
                Console.WriteLine(sum == number
                    ? $"Result       : {number} IS an Armstrong Number."
                    : $"Result       : {number} is NOT an Armstrong Number.");

                Console.Write("\nCheck another number? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
