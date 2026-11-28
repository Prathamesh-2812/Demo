using System;

namespace ConsoleApp1
{
    public class SalaryCalculator
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("             EMPLOYEE SALARY CALCULATOR           ");
                Console.WriteLine("==================================================");

                Console.Write("Enter Employee Name: ");
                string name = Console.ReadLine() ?? "Employee";

                Console.Write("Enter Basic Salary (₹): ");
                double basic = Convert.ToDouble(Console.ReadLine());

                if (basic <= 0)
                {
                    Console.WriteLine("Basic salary must be greater than zero.");
                }
                else
                {
                    double hra = 0.20 * basic; // 20%
                    double da  = 0.40 * basic; // 40%
                    double pf  = 0.12 * basic; // 12%

                    double grossSalary = basic + hra + da;
                    double netSalary   = grossSalary - pf;

                    Console.WriteLine("\n---------------- SALARY SLIP ----------------");
                    Console.WriteLine($"Employee Name : {name}");
                    Console.WriteLine($"Basic Salary  : ₹{basic:N2}");
                    Console.WriteLine($"HRA (20%)     : ₹{hra:N2}");
                    Console.WriteLine($"DA  (40%)     : ₹{da:N2}");
                    Console.WriteLine($"Gross Salary  : ₹{grossSalary:N2}");
                    Console.WriteLine($"PF (12%)      : ₹{pf:N2}");
                    Console.WriteLine("---------------------------------------------");
                    Console.WriteLine($"Net Salary    : ₹{netSalary:N2}");
                    Console.WriteLine("---------------------------------------------");
                }

                Console.Write("\nCalculate for another employee? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
