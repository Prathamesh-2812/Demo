using System;

namespace ConsoleApp1
{
    public class FibonacciSeries
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("             FIBONACCI SERIES GENERATOR           ");
                Console.WriteLine("==================================================");

                Console.Write("Enter number of terms (N): ");
                int n = Convert.ToInt32(Console.ReadLine());

                if (n <= 0)
                {
                    Console.WriteLine("Please enter a positive number of terms.");
                }
                else
                {
                    long first = 0, second = 1;
                    Console.WriteLine($"\nFibonacci Series up to {n} terms:");

                    int count = 0;
                    while (count < n)
                    {
                        Console.Write(first + (count == n - 1 ? "" : ", "));
                        long next = first + second;
                        first = second;
                        second = next;
                        count++;
                    }
                    Console.WriteLine();
                }

                Console.Write("\nGenerate again? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
