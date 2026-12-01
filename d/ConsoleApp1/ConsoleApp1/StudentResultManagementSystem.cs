using System;

namespace ConsoleApp1
{
    public class StudentResultManagementSystem
    {
        public static void Run()
        {
            char repeat;

            do
            {
                Console.WriteLine("\n============================================================");
                Console.WriteLine("             STUDENT RESULT MANAGEMENT SYSTEM               ");
                Console.WriteLine("============================================================");

                // Primitive data types for student details
                Console.Write("Enter Student Roll Number : ");
                int rollNo = Convert.ToInt32(Console.ReadLine());

                Console.Write("Enter Student Name        : ");
                string name = Console.ReadLine() ?? "Unknown";

                Console.Write("Enter Class / Semester    : ");
                string semester = Console.ReadLine() ?? "N/A";

                const int subjectCount = 5;
                double[] marks = new double[subjectCount];
                string[] subjects = { "Mathematics", "Programming in C#", "Database Systems", "Operating Systems", "Computer Networks" };
                double totalMarks = 0.0;
                bool hasFailedSubject = false;

                Console.WriteLine("\nEnter Marks (out of 100):");
                for (int i = 0; i < subjectCount; i++)
                {
                    Console.Write($"  {subjects[i],-20}: ");
                    if (!double.TryParse(Console.ReadLine(), out double score) || score < 0 || score > 100)
                    {
                        Console.WriteLine("  Invalid marks! Must be between 0 and 100. Please re-enter.");
                        i--;
                        continue;
                    }

                    marks[i] = score;
                    totalMarks += score; // Arithmetic operator

                    if (score < 40)
                    {
                        hasFailedSubject = true;
                    }
                }

                // Expressions & Operators
                double maxTotal = subjectCount * 100.0;
                double percentage = (totalMarks / maxTotal) * 100.0;

                // Determine Grade using if-else
                char gradeCode;
                if (hasFailedSubject || percentage < 40)
                {
                    gradeCode = 'F';
                }
                else if (percentage >= 90)
                {
                    gradeCode = 'O';
                }
                else if (percentage >= 75)
                {
                    gradeCode = 'A';
                }
                else if (percentage >= 60)
                {
                    gradeCode = 'B';
                }
                else if (percentage >= 50)
                {
                    gradeCode = 'C';
                }
                else
                {
                    gradeCode = 'D';
                }

                // Determine Remarks using switch
                string remarks;
                switch (gradeCode)
                {
                    case 'O': remarks = "Outstanding (Distinction)"; break;
                    case 'A': remarks = "First Class with Distinction"; break;
                    case 'B': remarks = "First Class"; break;
                    case 'C': remarks = "Second Class"; break;
                    case 'D': remarks = "Pass Class"; break;
                    default:  remarks = "Fail (Needs Improvement)"; break;
                }

                string resultStatus = gradeCode == 'F' ? "FAIL" : "PASS";

                // Display Result Card
                Console.WriteLine("\n==================== RESULT REPORT CARD ====================");
                Console.WriteLine($"Roll No    : {rollNo,-10} | Name     : {name}");
                Console.WriteLine($"Semester   : {semester,-10} | Status   : {resultStatus}");
                Console.WriteLine("------------------------------------------------------------");
                for (int i = 0; i < subjectCount; i++)
                {
                    Console.WriteLine($"  {subjects[i],-22}: {marks[i],6:F2} / 100 {(marks[i] < 40 ? "(FAIL)" : "")}");
                }
                Console.WriteLine("------------------------------------------------------------");
                Console.WriteLine($"Total Marks: {totalMarks:F2} / {maxTotal:F2}");
                Console.WriteLine($"Percentage : {percentage:F2}%");
                Console.WriteLine($"Grade      : {gradeCode} ({remarks})");
                Console.WriteLine("============================================================");

                Console.Write("\nProcess another student result? (y/n): ");
                string? input = Console.ReadLine();
                repeat = !string.IsNullOrEmpty(input) ? char.ToLower(input[0]) : 'n';

            } while (repeat == 'y');
        }
    }
}
