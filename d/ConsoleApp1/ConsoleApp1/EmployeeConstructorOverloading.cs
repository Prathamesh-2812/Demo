using System;

namespace ConsoleApp1
{
    public class Employee
    {
        public int EmpId { get; set; }
        public string EmpName { get; set; }
        public string Department { get; set; }
        public double Salary { get; set; }

        public Employee()
        {
            EmpId = 0;
            EmpName = "Not Assigned";
            Department = "General";
            Salary = 0.0;
        }

        public Employee(int empId, string empName)
        {
            EmpId = empId;
            EmpName = empName;
            Department = "Training";
            Salary = 25000.0;
        }

        public Employee(int empId, string empName, string department, double salary)
        {
            EmpId = empId;
            EmpName = empName;
            Department = department;
            Salary = salary;
        }

        public void Display()
        {
            Console.WriteLine($"ID: {EmpId,-5} | Name: {EmpName,-15} | Dept: {Department,-12} | Salary: ₹{Salary:N2}");
        }
    }

    public class EmployeeConstructorOverloading
    {
        public static void Run()
        {
            Console.WriteLine("\n==================================================");
            Console.WriteLine("       EMPLOYEE CONSTRUCTOR OVERLOADING DEMO      ");
            Console.WriteLine("==================================================");

            Employee emp1 = new Employee();
            Employee emp2 = new Employee(101, "Suresh Patil");
            Employee emp3 = new Employee(102, "Pooja Sharma", "Software", 75000.0);

            Console.WriteLine("\nEmployee 1 (Default Constructor):");
            emp1.Display();

            Console.WriteLine("\nEmployee 2 (2-Parameter Constructor):");
            emp2.Display();

            Console.WriteLine("\nEmployee 3 (4-Parameter Constructor):");
            emp3.Display();
        }
    }
}
