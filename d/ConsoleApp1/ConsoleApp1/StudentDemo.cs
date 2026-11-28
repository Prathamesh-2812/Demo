using System;

namespace ConsoleApp1
{
    public class Student
    {
        public int RollNo { get; set; }
        public string Name { get; set; } = string.Empty;
        public double Marks { get; set; }

        public Student()
        {
        }

        public Student(int rollNo, string name, double marks)
        {
            RollNo = rollNo;
            Name = name;
            Marks = marks;
        }

        public void DisplayDetails()
        {
            Console.WriteLine($"Roll No: {RollNo,-5} | Name: {Name,-15} | Marks: {Marks}");
        }
    }

    public class StudentDemo
    {
        public static void Run()
        {
            Console.WriteLine("==================================================");
            Console.WriteLine("     STUDENT CLASS (CONSTRUCTOR & INITIALIZER)    ");
            Console.WriteLine("==================================================");

            // 1. Initializing via Parameterized Constructor
            Student student1 = new Student(101, "Alice Johnson", 92.5);

            // 2. Initializing via Object Initializer
            Student student2 = new Student
            {
                RollNo = 102,
                Name = "Bob Smith",
                Marks = 84.0
            };

            Console.WriteLine("\nStudent 1 (Initialized via Parameterized Constructor):");
            student1.DisplayDetails();

            Console.WriteLine("\nStudent 2 (Initialized via Object Initializer):");
            student2.DisplayDetails();
        }
    }
}
