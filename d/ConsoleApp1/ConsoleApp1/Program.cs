using System;

namespace ConsoleApp1
{
    internal class Program
    {
        static void Main(string[] args)
        {
            int choice;

            // Option-based main menu using do-while loop
            do
            {
                Console.Clear();
                Console.WriteLine("=========================================================================");
                Console.WriteLine("                  C# PROGRAMMING ASSIGNMENT & EXAM PROGRAMS              ");
                Console.WriteLine("=========================================================================");
                Console.WriteLine(" [LAB ASSIGNMENTS]");
                Console.WriteLine("  1. Arithmetic Operations (with zero check)");
                Console.WriteLine("  2. Student Marks, Result & Grade (if-else)");
                Console.WriteLine("  3. Menu-Driven Calculator (switch)");
                Console.WriteLine("  4. Multiplication Table (for, while, do-while)");
                Console.WriteLine("  5. Student Class (Constructor & Object Initializer)");
                Console.WriteLine("  6. Rectangle Class (Default & Parameterized Constructor)");
                Console.WriteLine("-------------------------------------------------------------------------");
                Console.WriteLine(" [SPECIAL NUMBER CHECKS]");
                Console.WriteLine("  7. Armstrong & Palindrome Special Menu (Check Single, Both & Range)");
                Console.WriteLine("  8. Palindrome Number Check");
                Console.WriteLine("  9. Armstrong Number Check (do-while loop)");
                Console.WriteLine("-------------------------------------------------------------------------");
                Console.WriteLine(" [EXAM PREPARATION PROGRAMS]");
                Console.WriteLine(" 10. Simple & Compound Interest Calculator");
                Console.WriteLine(" 11. Temperature Converter (Celsius <-> Fahrenheit)");
                Console.WriteLine(" 12. Swap Two Numbers (With & Without 3rd Variable)");
                Console.WriteLine(" 13. Employee Salary Slip (Basic, HRA, DA, PF, Gross & Net)");
                Console.WriteLine(" 14. Largest & Smallest of 3 Numbers (Nested if-else)");
                Console.WriteLine(" 15. Leap Year Checker (Complete Century Rules)");
                Console.WriteLine(" 16. Slab-Wise Electricity Bill Calculator");
                Console.WriteLine(" 17. Geometric Area Calculator (Menu-Driven)");
                Console.WriteLine(" 18. Month Name & Total Days (switch)");
                Console.WriteLine(" 19. Character Checker (Vowel, Consonant, Digit, Symbol)");
                Console.WriteLine(" 20. Prime Number Checker & Generator (1 to N)");
                Console.WriteLine(" 21. Fibonacci Series Generator (while loop)");
                Console.WriteLine(" 22. 1D Array Statistics (Min, Max, Sum, Average)");
                Console.WriteLine(" 23. Linear Search in an Array");
                Console.WriteLine(" 24. Bank Account Class (Deposit, Withdraw, Balance)");
                Console.WriteLine(" 25. Employee Class with Overloaded Constructors");
                Console.WriteLine(" 26. Book Class (Constructor & Object Initializer)");
                Console.WriteLine(" 27. ShapeArea Class with Method Overloading");
                Console.WriteLine("-------------------------------------------------------------------------");
                Console.WriteLine("  0. Exit");
                Console.WriteLine("=========================================================================");
                Console.Write("Enter Option Number to run (1-27, or 0 to Exit): ");

                if (!int.TryParse(Console.ReadLine(), out choice))
                {
                    choice = -1;
                }

                Console.WriteLine();

                switch (choice)
                {
                    case 1:  ArithmeticOperations.Run(); break;
                    case 2:  StudentGrade.Run(); break;
                    case 3:  MenuCalculator.Run(); break;
                    case 4:  MultiplicationTable.Run(); break;
                    case 5:  StudentDemo.Run(); break;
                    case 6:  RectangleDemo.Run(); break;

                    case 7:  ArmstrongAndPalindrome.Run(); break;
                    case 8:  PalindromeNumber.Run(); break;
                    case 9:  ArmstrongNumber.Run(); break;

                    case 10: InterestCalculator.Run(); break;
                    case 11: TemperatureConverter.Run(); break;
                    case 12: SwapNumbers.Run(); break;
                    case 13: SalaryCalculator.Run(); break;
                    case 14: LargestOfThree.Run(); break;
                    case 15: LeapYearChecker.Run(); break;
                    case 16: ElectricityBill.Run(); break;
                    case 17: GeometricAreaMenu.Run(); break;
                    case 18: MonthDaysFinder.Run(); break;
                    case 19: CharChecker.Run(); break;
                    case 20: PrimeNumberChecker.Run(); break;
                    case 21: FibonacciSeries.Run(); break;
                    case 22: ArrayMinMaxAvg.Run(); break;
                    case 23: LinearSearch.Run(); break;
                    case 24: BankAccountDemo.Run(); break;
                    case 25: EmployeeConstructorOverloading.Run(); break;
                    case 26: BookObjectInitializer.Run(); break;
                    case 27: MethodOverloadingArea.Run(); break;

                    case 0:
                        Console.WriteLine("Exiting application. Goodbye!");
                        break;

                    default:
                        Console.WriteLine("Invalid choice! Please choose a number between 1 and 27 (or 0 to Exit).");
                        break;
                }

                if (choice != 0)
                {
                    Console.WriteLine("\nPress any key to return to the main menu...");
                    Console.ReadKey();
                }

            } while (choice != 0);
        }
    }
}
