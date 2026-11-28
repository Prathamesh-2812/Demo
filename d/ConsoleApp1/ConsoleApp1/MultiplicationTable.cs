using System;

namespace ConsoleApp1
{
    public class MultiplicationTable
    {
        public static void Run()
        {
            Console.WriteLine("==================================================");
            Console.WriteLine("     MULTIPLICATION TABLE (FOR, WHILE, DO-WHILE)  ");
            Console.WriteLine("==================================================");

            Console.Write("Enter a number to print its multiplication table: ");
            int num = Convert.ToInt32(Console.ReadLine());

            // 1. Using 'for' loop
            Console.WriteLine("\n--- 1. Using 'for' Loop ---");
            for (int i = 1; i <= 10; i++)
            {
                Console.WriteLine($"{num} x {i,2} = {num * i}");
            }

            // 2. Using 'while' loop
            Console.WriteLine("\n--- 2. Using 'while' Loop ---");
            int j = 1;
            while (j <= 10)
            {
                Console.WriteLine($"{num} x {j,2} = {num * j}");
                j++;
            }

            // 3. Using 'do-while' loop
            Console.WriteLine("\n--- 3. Using 'do-while' Loop ---");
            int k = 1;
            do
            {
                Console.WriteLine($"{num} x {k,2} = {num * k}");
                k++;
            } while (k <= 10);
        }
    }
}
