using System;

namespace ConsoleApp1
{
    public class MathOperationsMenu
    {
        public static void Run()
        {
            int choice;

            do
            {
                Console.WriteLine("\n============================================================");
                Console.WriteLine("          MATHEMATICAL OPERATIONS MENU (LOOPS DEMO)         ");
                Console.WriteLine("============================================================");
                Console.WriteLine("1. Factorial of a Number (for loop)");
                Console.WriteLine("2. Fibonacci Series (while loop)");
                Console.WriteLine("3. Prime Number Checker (for loop)");
                Console.WriteLine("4. Palindrome Number Checker (while loop)");
                Console.WriteLine("5. Multiplication Table with Custom Start & End (for loop)");
                Console.WriteLine("0. Return to Main Menu");
                Console.Write("Enter your choice (0-5): ");

                if (!int.TryParse(Console.ReadLine(), out choice))
                {
                    choice = -1;
                }

                switch (choice)
                {
                    case 1:
                        CalculateFactorial();
                        break;
                    case 2:
                        GenerateFibonacci();
                        break;
                    case 3:
                        CheckPrime();
                        break;
                    case 4:
                        CheckPalindrome();
                        break;
                    case 5:
                        PrintCustomMultiplicationTable();
                        break;
                    case 0:
                        Console.WriteLine("Returning to main menu...");
                        break;
                    default:
                        Console.WriteLine("Invalid choice! Please select between 0 and 5.");
                        break;
                }

            } while (choice != 0);
        }

        private static void CalculateFactorial()
        {
            Console.Write("\nEnter a non-negative integer: ");
            if (!int.TryParse(Console.ReadLine(), out int n) || n < 0)
            {
                Console.WriteLine("Invalid input! Factorial is defined for non-negative integers.");
                return;
            }

            long fact = 1;
            for (int i = 1; i <= n; i++)
            {
                fact *= i;
            }
            Console.WriteLine($"Factorial of {n} ({n}!) = {fact}");
        }

        private static void GenerateFibonacci()
        {
            Console.Write("\nEnter number of terms: ");
            if (!int.TryParse(Console.ReadLine(), out int terms) || terms <= 0)
            {
                Console.WriteLine("Please enter a positive integer.");
                return;
            }

            long first = 0, second = 1;
            int count = 0;
            Console.Write($"Fibonacci Series ({terms} terms): ");
            while (count < terms)
            {
                Console.Write(first + (count < terms - 1 ? ", " : ""));
                long next = first + second;
                first = second;
                second = next;
                count++;
            }
            Console.WriteLine();
        }

        private static void CheckPrime()
        {
            Console.Write("\nEnter an integer to check Prime: ");
            if (!int.TryParse(Console.ReadLine(), out int num))
            {
                Console.WriteLine("Invalid integer!");
                return;
            }

            bool isPrime = num > 1;
            for (int i = 2; i <= Math.Sqrt(num); i++)
            {
                if (num % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }

            Console.WriteLine(isPrime ? $"{num} IS a Prime Number." : $"{num} is NOT a Prime Number.");
        }

        private static void CheckPalindrome()
        {
            Console.Write("\nEnter an integer to check Palindrome: ");
            if (!int.TryParse(Console.ReadLine(), out int original))
            {
                Console.WriteLine("Invalid integer!");
                return;
            }

            int temp = Math.Abs(original);
            int reversed = 0;

            while (temp > 0)
            {
                int digit = temp % 10;
                reversed = (reversed * 10) + digit;
                temp /= 10;
            }

            if (original < 0) reversed = -reversed;

            Console.WriteLine($"Reversed: {reversed}");
            Console.WriteLine(original == reversed
                ? $"{original} IS a Palindrome Number."
                : $"{original} is NOT a Palindrome Number.");
        }

        private static void PrintCustomMultiplicationTable()
        {
            Console.Write("\nEnter the number for multiplication table: ");
            int num = Convert.ToInt32(Console.ReadLine());

            Console.Write("Enter start point: ");
            int start = Convert.ToInt32(Console.ReadLine());

            Console.Write("Enter end point  : ");
            int end = Convert.ToInt32(Console.ReadLine());

            if (start > end)
            {
                Console.WriteLine("Start point cannot be greater than end point. Swapping values automatically...");
                int temp = start;
                start = end;
                end = temp;
            }

            Console.WriteLine($"\n--- Multiplication Table of {num} (from {start} to {end}) ---");
            for (int i = start; i <= end; i++)
            {
                Console.WriteLine($"{num} x {i,2} = {num * i}");
            }
        }
    }
}
