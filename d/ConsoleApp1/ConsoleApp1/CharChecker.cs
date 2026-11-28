using System;

namespace ConsoleApp1
{
    public class CharChecker
    {
        public static void Run()
        {
            char repeat;
            do
            {
                Console.WriteLine("\n==================================================");
                Console.WriteLine("       VOWEL, CONSONANT, DIGIT OR SYMBOL CHECK    ");
                Console.WriteLine("==================================================");

                Console.Write("Enter any character: ");
                string? inputChar = Console.ReadLine();

                if (string.IsNullOrEmpty(inputChar))
                {
                    Console.WriteLine("Input cannot be empty.");
                }
                else
                {
                    char ch = inputChar[0];

                    if (char.IsDigit(ch))
                    {
                        Console.WriteLine($"'{ch}' is a NUMERIC DIGIT.");
                    }
                    else if (char.IsLetter(ch))
                    {
                        char lowerCh = char.ToLower(ch);
                        switch (lowerCh)
                        {
                            case 'a':
                            case 'e':
                            case 'i':
                            case 'o':
                            case 'u':
                                Console.WriteLine($"'{ch}' is a VOWEL.");
                                break;
                            default:
                                Console.WriteLine($"'{ch}' is a CONSONANT.");
                                break;
                        }
                    }
                    else
                    {
                        Console.WriteLine($"'{ch}' is a SPECIAL CHARACTER / SYMBOL.");
                    }
                }

                Console.Write("\nCheck another character? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
