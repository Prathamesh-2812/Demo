using System;

namespace ConsoleApp1
{
    public class TemperatureConverter
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("               TEMPERATURE CONVERTER              ");
                Console.WriteLine("==================================================");
                Console.WriteLine("1. Celsius to Fahrenheit");
                Console.WriteLine("2. Fahrenheit to Celsius");
                Console.Write("Enter your choice (1 or 2): ");

                int choice = Convert.ToInt32(Console.ReadLine());

                switch (choice)
                {
                    case 1:
                        Console.Write("Enter Temperature in Celsius (°C): ");
                        double c = Convert.ToDouble(Console.ReadLine());
                        double f = (c * 9.0 / 5.0) + 32;
                        Console.WriteLine($"\n{c:F2}°C = {f:F2}°F");

                        if (c <= 0)
                            Console.WriteLine("Note: At or below freezing point (0°C).");
                        else if (c >= 100)
                            Console.WriteLine("Note: At or above boiling point (100°C).");
                        break;

                    case 2:
                        Console.Write("Enter Temperature in Fahrenheit (°F): ");
                        double fahr = Convert.ToDouble(Console.ReadLine());
                        double cels = (fahr - 32) * 5.0 / 9.0;
                        Console.WriteLine($"\n{fahr:F2}°F = {cels:F2}°C");

                        if (cels <= 0)
                            Console.WriteLine("Note: At or below freezing point (32°F).");
                        else if (cels >= 100)
                            Console.WriteLine("Note: At or above boiling point (212°F).");
                        break;

                    default:
                        Console.WriteLine("Invalid choice!");
                        break;
                }

                Console.Write("\nDo you want to convert another temperature? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
