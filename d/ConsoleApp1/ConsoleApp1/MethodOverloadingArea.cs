using System;

namespace ConsoleApp1
{
    public class ShapeArea
    {
        public double CalculateArea(double radius)
        {
            return Math.PI * radius * radius;
        }

        public double CalculateArea(double length, double breadth)
        {
            return length * breadth;
        }

        public float CalculateArea(float baseLength, float height)
        {
            return 0.5f * baseLength * height;
        }
    }

    public class MethodOverloadingArea
    {
        public static void Run()
        {
            Console.WriteLine("\n==================================================");
            Console.WriteLine("          METHOD OVERLOADING (AREA DEMO)          ");
            Console.WriteLine("==================================================");

            ShapeArea shape = new ShapeArea();

            double circleArea = shape.CalculateArea(7.0);
            double rectArea   = shape.CalculateArea(12.0, 5.5);
            float  triArea    = shape.CalculateArea(8.0f, 6.0f);

            Console.WriteLine($"1. Area of Circle (Radius = 7.0)                   : {circleArea:F2}");
            Console.WriteLine($"2. Area of Rectangle (Length = 12.0, Breadth = 5.5): {rectArea:F2}");
            Console.WriteLine($"3. Area of Triangle (Base = 8.0, Height = 6.0)     : {triArea:F2}");
        }
    }
}
