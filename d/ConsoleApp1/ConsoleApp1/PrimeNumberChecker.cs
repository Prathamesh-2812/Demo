using System;

namespace ConsoleApp1
{
    public class PrimeNumberChecker
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("          PRIME NUMBER CHECKER & GENERATOR        ");
                Console.WriteLine("==================================================");

                Console.Write("Enter an integer number N: ");
                int n = Convert.ToInt32(Console.ReadLine());

                bool isPrime = true;
                if (n <= 1)
                {
                    isPrime = false;
                }
                else
                {
                    for (int i = 2; i <= Math.Sqrt(n); i++)
                    {
                        if (n % i == 0)
                        {
                            isPrime = false;
                            break;
                        }
                    }
                }

                Console.WriteLine(isPrime ? $"\n1. {n} IS a Prime Number." : $"\n1. {n} is NOT a Prime Number.");

                Console.WriteLine($"\n2. Prime numbers from 1 to {n}:");
                int count = 0;
                for (int num = 2; num <= n; num++)
                {
                    bool primeFlag = true;
                    for (int j = 2; j <= Math.Sqrt(num); j++)
                    {
                        if (num % j == 0)
                        {
                            primeFlag = false;
                            break;
                        }
                    }
                    if (primeFlag)
                    {
                        Console.Write(num + " ");
                        count++;
                    }
                }
                Console.WriteLine($"\n(Total {count} primes)");

                Console.Write("\nCheck another number? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
