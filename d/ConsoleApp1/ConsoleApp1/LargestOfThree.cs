using System;

namespace ConsoleApp1
{
    public class LargestOfThree
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("         LARGEST & SMALLEST OF THREE NUMBERS      ");
                Console.WriteLine("==================================================");

                Console.Write("Enter first number (A) : ");
                double a = Convert.ToDouble(Console.ReadLine());

                Console.Write("Enter second number (B): ");
                double b = Convert.ToDouble(Console.ReadLine());

                Console.Write("Enter third number (C) : ");
                double c = Convert.ToDouble(Console.ReadLine());

                if (a == b && b == c)
                {
                    Console.WriteLine("\nAll three numbers are equal!");
                }
                else
                {
                    double largest;
                    if (a >= b)
                    {
                        if (a >= c) largest = a;
                        else largest = c;
                    }
                    else
                    {
                        if (b >= c) largest = b;
                        else largest = c;
                    }

                    double smallest;
                    if (a <= b)
                    {
                        if (a <= c) smallest = a;
                        else smallest = c;
                    }
                    else
                    {
                        if (b <= c) smallest = b;
                        else smallest = c;
                    }

                    Console.WriteLine($"\nInput Numbers  : {a}, {b}, {c}");
                    Console.WriteLine($"Largest Number : {largest}");
                    Console.WriteLine($"Smallest Number: {smallest}");
                }

                Console.Write("\nCheck another set? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
