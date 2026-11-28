using System;

namespace ConsoleApp1
{
    public class LinearSearch
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("             LINEAR SEARCH IN AN ARRAY            ");
                Console.WriteLine("==================================================");

                int[] numbers = { 45, 12, 89, 23, 67, 34, 90, 11, 78, 55 };

                Console.WriteLine("Given Array Elements:");
                Console.WriteLine("[ " + string.Join(", ", numbers) + " ]");

                Console.Write("\nEnter number to search: ");
                int target = Convert.ToInt32(Console.ReadLine());

                int foundIndex = -1;
                for (int i = 0; i < numbers.Length; i++)
                {
                    if (numbers[i] == target)
                    {
                        foundIndex = i;
                        break;
                    }
                }

                if (foundIndex != -1)
                {
                    Console.WriteLine($"Result: Found {target} at index {foundIndex} (Position {foundIndex + 1}).");
                }
                else
                {
                    Console.WriteLine($"Result: {target} was NOT found in the array.");
                }

                Console.Write("\nSearch another number? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
