using System;

namespace ConsoleApp1
{
    public class GeometricAreaMenu
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("            GEOMETRIC AREA CALCULATOR MENU        ");
                Console.WriteLine("==================================================");
                Console.WriteLine("1. Area of Circle (π * r²)");
                Console.WriteLine("2. Area of Triangle (0.5 * b * h)");
                Console.WriteLine("3. Area of Square (side²)");
                Console.WriteLine("4. Area of Rectangle (l * w)");
                Console.Write("Enter your choice (1-4): ");

                int choice = Convert.ToInt32(Console.ReadLine());

                switch (choice)
                {
                    case 1:
                        Console.Write("Enter radius of the circle: ");
                        double r = Convert.ToDouble(Console.ReadLine());
                        Console.WriteLine($"Area of Circle = {(Math.PI * r * r):F2}");
                        break;

                    case 2:
                        Console.Write("Enter base of the triangle: ");
                        double b = Convert.ToDouble(Console.ReadLine());
                        Console.Write("Enter height of the triangle: ");
                        double h = Convert.ToDouble(Console.ReadLine());
                        Console.WriteLine($"Area of Triangle = {(0.5 * b * h):F2}");
                        break;

                    case 3:
                        Console.Write("Enter length of the side: ");
                        double side = Convert.ToDouble(Console.ReadLine());
                        Console.WriteLine($"Area of Square = {(side * side):F2}");
                        break;

                    case 4:
                        Console.Write("Enter length of the rectangle: ");
                        double length = Convert.ToDouble(Console.ReadLine());
                        Console.Write("Enter width of the rectangle: ");
                        double width = Convert.ToDouble(Console.ReadLine());
                        Console.WriteLine($"Area of Rectangle = {(length * width):F2}");
                        break;

                    default:
                        Console.WriteLine("Invalid choice!");
                        break;
                }

                Console.Write("\nCalculate for another shape? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
