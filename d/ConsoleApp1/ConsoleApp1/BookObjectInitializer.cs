using System;

namespace ConsoleApp1
{
    public class Book
    {
        public int BookId { get; set; }
        public string Title { get; set; } = string.Empty;
        public string Author { get; set; } = string.Empty;
        public double Price { get; set; }

        public Book()
        {
        }

        public Book(int bookId, string title, string author, double price)
        {
            BookId = bookId;
            Title = title;
            Author = author;
            Price = price;
        }

        public void Display()
        {
            Console.WriteLine($"ID: {BookId,-4} | Title: {Title,-25} | Author: {Author,-18} | Price: ₹{Price:N2}");
        }
    }

    public class BookObjectInitializer
    {
        public static void Run()
        {
            Console.WriteLine("\n==================================================");
            Console.WriteLine("      BOOK CLASS OBJECT INITIALIZER DEMO          ");
            Console.WriteLine("==================================================");

            Book book1 = new Book(1, "CLR via C#", "Jeffrey Richter", 850.0);

            Book book2 = new Book
            {
                BookId = 2,
                Title = "Pro C# 10 with .NET 6",
                Author = "Andrew Troelsen",
                Price = 1200.0
            };

            Console.WriteLine("\nBook 1 (Initialized via Constructor):");
            book1.Display();

            Console.WriteLine("\nBook 2 (Initialized via Object Initializer):");
            book2.Display();
        }
    }
}
