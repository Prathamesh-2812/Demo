using System;

namespace ConsoleApp1.EmployeeMgmt
{
    // Base Class
    public class Employee
    {
        public int EmpId { get; set; }
        public string Name { get; set; }
        public double BaseSalary { get; set; }

        public Employee(int empId, string name, double baseSalary)
        {
            EmpId = empId;
            Name = name;
            BaseSalary = baseSalary;
        }

        // Virtual method for Polymorphism
        public virtual double CalculateTotalSalary()
        {
            return BaseSalary;
        }

        public virtual void DisplayDetails()
        {
            Console.WriteLine($"ID: {EmpId} | Name: {Name,-15} | Role: Employee  | Total Salary: ₹{CalculateTotalSalary():N2}");
        }
    }

    // Derived Class 1: Manager
    public class Manager : Employee
    {
        public double Bonus { get; set; }
        public double StockAllowance { get; set; }

        public Manager(int empId, string name, double baseSalary, double bonus, double stockAllowance)
            : base(empId, name, baseSalary)
        {
            Bonus = bonus;
            StockAllowance = stockAllowance;
        }

        public override double CalculateTotalSalary()
        {
            return BaseSalary + Bonus + StockAllowance;
        }

        public override void DisplayDetails()
        {
            Console.WriteLine($"ID: {EmpId} | Name: {Name,-15} | Role: Manager   | Base: ₹{BaseSalary:N2} + Bonus: ₹{Bonus:N2} + Stock: ₹{StockAllowance:N2} => Total: ₹{CalculateTotalSalary():N2}");
        }
    }

    // Derived Class 2: Developer
    public class Developer : Employee
    {
        public double OvertimePay { get; set; }
        public double ProjectIncentive { get; set; }

        public Developer(int empId, string name, double baseSalary, double overtimePay, double projectIncentive)
            : base(empId, name, baseSalary)
        {
            OvertimePay = overtimePay;
            ProjectIncentive = projectIncentive;
        }

        public override double CalculateTotalSalary()
        {
            return BaseSalary + OvertimePay + ProjectIncentive;
        }

        public override void DisplayDetails()
        {
            Console.WriteLine($"ID: {EmpId} | Name: {Name,-15} | Role: Developer | Base: ₹{BaseSalary:N2} + OT: ₹{OvertimePay:N2} + Incentive: ₹{ProjectIncentive:N2} => Total: ₹{CalculateTotalSalary():N2}");
        }
    }
}

namespace ConsoleApp1
{
    using ConsoleApp1.EmployeeMgmt;

    public class EmployeeManagementSystem
    {
        public static void Run()
        {
            Console.WriteLine("\n============================================================");
            Console.WriteLine("   EMPLOYEE MANAGEMENT SYSTEM (INHERITANCE & POLYMORPHISM)  ");
            Console.WriteLine("============================================================");

            // Polymorphic array of base type Employee holding derived objects
            EmployeeMgmt.Employee[] employees = new EmployeeMgmt.Employee[]
            {
                new EmployeeMgmt.Employee(101, "Rohan Desai", 35000),
                new Manager(102, "Sneha Kulkarni", 80000, 15000, 10000),
                new Developer(103, "Amit Patil", 60000, 5500, 8000)
            };

            Console.WriteLine("\n--- Employee Payroll Summary ---");
            double companyTotalPayroll = 0;

            foreach (EmployeeMgmt.Employee emp in employees)
            {
                // Runtime polymorphism: invokes overridden DisplayDetails() and CalculateTotalSalary()
                emp.DisplayDetails();
                companyTotalPayroll += emp.CalculateTotalSalary();
            }

            Console.WriteLine("------------------------------------------------------------");
            Console.WriteLine($"Total Monthly Payroll: ₹{companyTotalPayroll:N2}");
        }
    }
}
