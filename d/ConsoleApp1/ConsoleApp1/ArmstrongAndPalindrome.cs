using System;

namespace ConsoleApp1
{
    public class ArmstrongAndPalindrome
    {
        public static void Run()
        {
            char repeat;

            do
            {
                Console.WriteLine("\n============================================================");
                Console.WriteLine("        ARMSTRONG & PALINDROME NUMBER SPECIAL MENU          ");
                Console.WriteLine("============================================================");
                Console.WriteLine("1. Check if a Number is Armstrong");
                Console.WriteLine("2. Check if a Number is Palindrome");
                Console.WriteLine("3. Check Both (Armstrong AND Palindrome)");
                Console.WriteLine("4. Find all Armstrong Numbers between 1 and 1000");
                Console.WriteLine("5. Find all Palindrome Numbers between 1 and 1000");
                Console.Write("Enter your choice (1-5): ");

                if (!int.TryParse(Console.ReadLine(), out int choice) || choice < 1 || choice > 5)
                {
                    Console.WriteLine("Invalid choice! Please choose between 1 and 5.");
                }
                else
                {
                    switch (choice)
                    {
                        case 1:
                            CheckArmstrong();
                            break;

                        case 2:
                            CheckPalindrome();
                            break;

                        case 3:
                            CheckBoth();
                            break;

                        case 4:
                            ListArmstrongInRange(1, 1000);
                            break;

                        case 5:
                            ListPalindromeInRange(1, 1000);
                            break;
                    }
                }

                Console.Write("\nDo you want to check again? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }

        // 1. Armstrong Check Logic
        public static bool IsArmstrong(int num)
        {
            if (num < 0) return false;
            int temp = num;
            int digits = num.ToString().Length;
            int sum = 0;

            do
            {
                int rem = temp % 10;
                sum += (int)Math.Pow(rem, digits);
                temp /= 10;
            } while (temp > 0);

            return sum == num;
        }

        // 2. Palindrome Check Logic
        public static bool IsPalindrome(int num)
        {
            if (num < 0) return false;
            int temp = num;
            int reversed = 0;

            while (temp > 0)
            {
                int rem = temp % 10;
                reversed = (reversed * 10) + rem;
                temp /= 10;
            }

            return reversed == num;
        }

        // Method 1: Check Armstrong
        private static void CheckArmstrong()
        {
            Console.Write("\nEnter a number: ");
            int n = Convert.ToInt32(Console.ReadLine());

            int digits = n.ToString().Length;
            int temp = n;
            int sum = 0;

            Console.WriteLine($"\nNumber of digits: {digits}");
            Console.Write("Calculation: ");
            do
            {
                int rem = temp % 10;
                sum += (int)Math.Pow(rem, digits);
                Console.Write($"{rem}^{digits} + ");
                temp /= 10;
            } while (temp > 0);

            Console.WriteLine($"\b\b= {sum}");

            if (sum == n)
            {
                Console.WriteLine($"Result: {n} IS an Armstrong Number! (Sum of powers equals original number)");
            }
            else
            {
                Console.WriteLine($"Result: {n} is NOT an Armstrong Number. (Sum is {sum} != {n})");
            }
        }

        // Method 2: Check Palindrome
        private static void CheckPalindrome()
        {
            Console.Write("\nEnter an integer number: ");
            int n = Convert.ToInt32(Console.ReadLine());

            int temp = Math.Abs(n);
            int reversed = 0;

            while (temp > 0)
            {
                int rem = temp % 10;
                reversed = (reversed * 10) + rem;
                temp /= 10;
            }

            if (n < 0) reversed = -reversed;

            Console.WriteLine($"\nOriginal Number : {n}");
            Console.WriteLine($"Reversed Number : {reversed}");

            if (reversed == n)
            {
                Console.WriteLine($"Result: {n} IS a Palindrome Number! (Reads identical forward and backward)");
            }
            else
            {
                Console.WriteLine($"Result: {n} is NOT a Palindrome Number.");
            }
        }

        // Method 3: Check Both
        private static void CheckBoth()
        {
            Console.Write("\nEnter an integer number: ");
            int n = Convert.ToInt32(Console.ReadLine());

            bool armstrong = IsArmstrong(n);
            bool palindrome = IsPalindrome(n);

            Console.WriteLine("\n--- Verification Report ---");
            Console.WriteLine($"Number           : {n}");
            Console.WriteLine($"Armstrong Number : {(armstrong ? "YES" : "NO")}");
            Console.WriteLine($"Palindrome Number: {(palindrome ? "YES" : "NO")}");

            if (armstrong && palindrome)
            {
                Console.WriteLine("Special Note: This number is BOTH Armstrong and Palindrome (e.g. 1, 2, 3, 153 is Armstrong, 121 is Palindrome, 371, etc.)!");
            }
        }

        // Method 4: List Armstrong numbers in range
        private static void ListArmstrongInRange(int start, int end)
        {
            Console.WriteLine($"\n--- Armstrong Numbers Between {start} and {end} ---");
            int count = 0;

            for (int i = start; i <= end; i++)
            {
                if (IsArmstrong(i))
                {
                    Console.Write(i + " ");
                    count++;
                }
            }

            Console.WriteLine($"\n(Total {count} Armstrong numbers found)");
        }

        // Method 5: List Palindrome numbers in range
        private static void ListPalindromeInRange(int start, int end)
        {
            Console.WriteLine($"\n--- Palindrome Numbers Between {start} and {end} ---");
            int count = 0;

            for (int i = start; i <= end; i++)
            {
                if (IsPalindrome(i))
                {
                    Console.Write(i + " ");
                    count++;
                }
            }

            Console.WriteLine($"\n(Total {count} Palindrome numbers found)");
        }
    }
}
