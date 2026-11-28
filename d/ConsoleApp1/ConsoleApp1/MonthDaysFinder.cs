using System;

namespace ConsoleApp1
{
    public class MonthDaysFinder
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("             MONTH NAME & DAYS FINDER             ");
                Console.WriteLine("==================================================");

                Console.Write("Enter Month Number (1 - 12): ");
                int month = Convert.ToInt32(Console.ReadLine());

                switch (month)
                {
                    case 1:  Console.WriteLine("Month: January   | Days: 31"); break;
                    case 2:
                        Console.Write("Enter year to check leap year: ");
                        int yr = Convert.ToInt32(Console.ReadLine());
                        bool isLeap = (yr % 400 == 0) || (yr % 4 == 0 && yr % 100 != 0);
                        Console.WriteLine($"Month: February  | Days: {(isLeap ? 29 : 28)} (Leap Year: {isLeap})");
                        break;
                    case 3:  Console.WriteLine("Month: March     | Days: 31"); break;
                    case 4:  Console.WriteLine("Month: April     | Days: 30"); break;
                    case 5:  Console.WriteLine("Month: May       | Days: 31"); break;
                    case 6:  Console.WriteLine("Month: June      | Days: 30"); break;
                    case 7:  Console.WriteLine("Month: July      | Days: 31"); break;
                    case 8:  Console.WriteLine("Month: August    | Days: 31"); break;
                    case 9:  Console.WriteLine("Month: September | Days: 30"); break;
                    case 10: Console.WriteLine("Month: October   | Days: 31"); break;
                    case 11: Console.WriteLine("Month: November  | Days: 30"); break;
                    case 12: Console.WriteLine("Month: December  | Days: 31"); break;
                    default: Console.WriteLine("Invalid month number! Must be between 1 and 12."); break;
                }

                Console.Write("\nCheck another month? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
