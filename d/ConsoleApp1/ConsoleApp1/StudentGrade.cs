using System;

namespace ConsoleApp1
{
    public class StudentGrade
    {
        public static void Run()
        {
            Console.WriteLine("==================================================");
            Console.WriteLine("    STUDENT MARKS VALIDATION, RESULT & GRADE      ");
            Console.WriteLine("==================================================");

            Console.Write("Enter student marks (0 - 100): ");
            if (!double.TryParse(Console.ReadLine(), out double marks))
            {
                Console.WriteLine("Invalid input! Please enter a numeric value.");
                return;
            }

            if (marks < 0 || marks > 100)
            {
                Console.WriteLine("Validation Error: Marks must be between 0 and 100.");
                return;
            }

            string result;
            string grade;

            if (marks >= 90)
            {
                result = "Pass";
                grade = "A+ (Outstanding)";
            }
            else if (marks >= 80)
            {
                result = "Pass";
                grade = "A (Excellent)";
            }
            else if (marks >= 70)
            {
                result = "Pass";
                grade = "B (Good)";
            }
            else if (marks >= 60)
            {
                result = "Pass";
                grade = "C (Average)";
            }
            else if (marks >= 50)
            {
                result = "Pass";
                grade = "D (Satisfactory)";
            }
            else if (marks >= 40)
            {
                result = "Pass";
                grade = "E (Marginal Pass)";
            }
            else
            {
                result = "Fail";
                grade = "F (Failed)";
            }

            Console.WriteLine("\n--- Result Summary ---");
            Console.WriteLine($"Marks  : {marks}");
            Console.WriteLine($"Result : {result}");
            Console.WriteLine($"Grade  : {grade}");
        }
    }
}
