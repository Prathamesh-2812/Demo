using System;

namespace ConsoleApp1
{
    public class Rectangle
    {
        private double length;
        private double breadth;

        public Rectangle()
        {
            length = 1.0;
            breadth = 1.0;
            Console.WriteLine("Default constructor called (Length = 1.0, Breadth = 1.0).");
        }

        public Rectangle(double length, double breadth)
        {
            this.length = length;
            this.breadth = breadth;
            Console.WriteLine($"Parameterized constructor called (Length = {length}, Breadth = {breadth}).");
        }

        public double CalculateArea()
        {
            return length * breadth;
        }

        public void Display()
        {
            Console.WriteLine($"Dimensions : {length} x {breadth}");
            Console.WriteLine($"Area       : {CalculateArea()}\n");
        }
    }

    public class RectangleDemo
    {
        public static void Run()
        {
            Console.WriteLine("==================================================");
            Console.WriteLine("     RECTANGLE CLASS (DEFAULT & PARAMETERIZED)    ");
            Console.WriteLine("==================================================");

            Console.WriteLine("\nCreating Rectangle 1:");
            Rectangle rect1 = new Rectangle();
            rect1.Display();

            Console.WriteLine("Creating Rectangle 2:");
            Rectangle rect2 = new Rectangle(15.0, 8.5);
            rect2.Display();
        }
    }
}
