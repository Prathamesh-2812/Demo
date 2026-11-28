using System;

namespace ConsoleApp1
{
    public class ArrayMinMaxAvg
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("             ARRAY MIN, MAX, SUM & AVERAGE        ");
                Console.WriteLine("==================================================");

                Console.Write("Enter size of array (N): ");
                int n = Convert.ToInt32(Console.ReadLine());

                if (n <= 0)
                {
                    Console.WriteLine("Array size must be greater than zero.");
                }
                else
                {
                    double[] arr = new double[n];
                    for (int i = 0; i < n; i++)
                    {
                        Console.Write($"Enter element [{i + 1}]: ");
                        arr[i] = Convert.ToDouble(Console.ReadLine());
                    }

                    double min = arr[0];
                    double max = arr[0];
                    double sum = 0;

                    for (int i = 0; i < n; i++)
                    {
                        if (arr[i] < min) min = arr[i];
                        if (arr[i] > max) max = arr[i];
                        sum += arr[i];
                    }

                    double avg = sum / n;

                    Console.WriteLine("\n--- Array Statistics ---");
                    Console.WriteLine($"Array Elements : [ {string.Join(", ", arr)} ]");
                    Console.WriteLine($"Minimum        : {min}");
                    Console.WriteLine($"Maximum        : {max}");
                    Console.WriteLine($"Sum            : {sum}");
                    Console.WriteLine($"Average        : {avg:F2}");
                }

                Console.Write("\nPerform for another array? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
