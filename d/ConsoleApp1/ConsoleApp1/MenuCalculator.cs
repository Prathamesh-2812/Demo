using System;

namespace ConsoleApp1
{
    public class MenuCalculator
    {
        public static void Run()
        {
            char continueChoice;

            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("         MENU-DRIVEN CALCULATOR (SWITCH)          ");
                Console.WriteLine("==================================================");
                Console.WriteLine("1. Addition (+)");
                Console.WriteLine("2. Subtraction (-)");
                Console.WriteLine("3. Multiplication (*)");
                Console.WriteLine("4. Division (/)");
                Console.Write("Enter your choice (1-4): ");

                if (!int.TryParse(Console.ReadLine(), out int choice) || choice < 1 || choice > 4)
                {
                    Console.WriteLine("Invalid operation choice!");
                }
                else
                {
                    Console.Write("Enter first number: ");
                    double a = Convert.ToDouble(Console.ReadLine());

                    Console.Write("Enter second number: ");
                    double b = Convert.ToDouble(Console.ReadLine());

                    switch (choice)
                    {
                        case 1:
                            Console.WriteLine($"Result: {a} + {b} = {a + b}");
                            break;
                        case 2:
                            Console.WriteLine($"Result: {a} - {b} = {a - b}");
                            break;
                        case 3:
                            Console.WriteLine($"Result: {a} * {b} = {a * b}");
                            break;
                        case 4:
                            if (b != 0)
                            {
                                Console.WriteLine($"Result: {a} / {b} = {(a / b):F2}");
                            }
                            else
                            {
                                Console.WriteLine("Error: Division by zero is undefined.");
                            }
                            break;
                    }
                }

                Console.Write("\nDo you want to perform another calculation? (y/n): ");
                string? input = Console.ReadLine();
                continueChoice = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (continueChoice == 'y');
        }
    }
}
