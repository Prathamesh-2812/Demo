using System;

namespace ConsoleApp1
{
    public class ArithmeticOperations
    {
        public static void Run()
        {
            char continueChoice;

            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("     ARITHMETIC OPERATIONS & ZERO-DIVISION CHECK  ");
                Console.WriteLine("==================================================");
                Console.WriteLine("1. Addition (+)");
                Console.WriteLine("2. Subtraction (-)");
                Console.WriteLine("3. Multiplication (*)");
                Console.WriteLine("4. Division (/)");
                Console.WriteLine("5. Modulus (%)");
                Console.WriteLine("6. Perform All Operations");
                Console.Write("Enter your choice (1-6): ");

                if (!int.TryParse(Console.ReadLine(), out int choice) || choice < 1 || choice > 6)
                {
                    Console.WriteLine("Invalid choice! Please choose an option between 1 and 6.");
                }
                else
                {
                    Console.Write("Enter first number: ");
                    double num1 = Convert.ToDouble(Console.ReadLine());

                    Console.Write("Enter second number: ");
                    double num2 = Convert.ToDouble(Console.ReadLine());

                    Console.WriteLine("\n--- Result ---");

                    switch (choice)
                    {
                        case 1:
                            Console.WriteLine($"Addition: {num1} + {num2} = {num1 + num2}");
                            break;
                        case 2:
                            Console.WriteLine($"Subtraction: {num1} - {num2} = {num1 - num2}");
                            break;
                        case 3:
                            Console.WriteLine($"Multiplication: {num1} * {num2} = {num1 * num2}");
                            break;
                        case 4:
                            if (num2 != 0)
                            {
                                Console.WriteLine($"Division: {num1} / {num2} = {(num1 / num2):F2}");
                            }
                            else
                            {
                                Console.WriteLine("Division: Error! Cannot divide by zero.");
                            }
                            break;
                        case 5:
                            if (num2 != 0)
                            {
                                Console.WriteLine($"Modulus: {num1} % {num2} = {num1 % num2}");
                            }
                            else
                            {
                                Console.WriteLine("Modulus: Error! Cannot compute modulus with zero divisor.");
                            }
                            break;
                        case 6:
                            Console.WriteLine($"Addition:       {num1} + {num2} = {num1 + num2}");
                            Console.WriteLine($"Subtraction:    {num1} - {num2} = {num1 - num2}");
                            Console.WriteLine($"Multiplication: {num1} * {num2} = {num1 * num2}");

                            if (num2 != 0)
                            {
                                Console.WriteLine($"Division:       {num1} / {num2} = {(num1 / num2):F2}");
                                Console.WriteLine($"Modulus:        {num1} % {num2} = {num1 % num2}");
                            }
                            else
                            {
                                Console.WriteLine("Division:       Cannot divide by zero.");
                                Console.WriteLine("Modulus:        Cannot compute modulus with zero divisor.");
                            }
                            break;
                    }
                }

                Console.Write("\nDo you want to perform another arithmetic operation? (y/n): ");
                string? input = Console.ReadLine();
                continueChoice = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (continueChoice == 'y');
        }
    }
}
