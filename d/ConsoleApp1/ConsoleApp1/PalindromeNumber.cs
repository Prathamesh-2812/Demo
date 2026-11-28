using System;

namespace ConsoleApp1
{
    public class PalindromeNumber
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("          REVERSE NUMBER & PALINDROME CHECK       ");
                Console.WriteLine("==================================================");

                Console.Write("Enter an integer number: ");
                int originalNumber = Convert.ToInt32(Console.ReadLine());

                int temp = Math.Abs(originalNumber);
                int reversed = 0;

                while (temp > 0)
                {
                    int digit = temp % 10;
                    reversed = (reversed * 10) + digit;
                    temp /= 10;
                }

                if (originalNumber < 0) reversed = -reversed;

                Console.WriteLine($"\nOriginal Number : {originalNumber}");
                Console.WriteLine($"Reversed Number : {reversed}");
                Console.WriteLine(originalNumber == reversed
                    ? "Result          : It IS a Palindrome Number."
                    : "Result          : It is NOT a Palindrome Number.");

                Console.Write("\nCheck another number? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
