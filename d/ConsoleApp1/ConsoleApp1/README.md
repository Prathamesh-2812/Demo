# C# Programming Lab Assignments & Exam Practice Questions

A comprehensive collection of **C# (.NET 10)** console programs developed for practical lab assignments and university/diploma exam preparation (**Bloom's Taxonomy Level 3 - Apply [BTL 3]**).

Every program is modularized into its own dedicated `.cs` file, features input validation and zero-division/boundary checks, and can be executed individually through an interactive, option-based main menu driven by a `do-while` loop in [Program.cs](./Program.cs).

---

## 🚀 How to Run the Application

Open a terminal in this project folder and execute:

```bash
dotnet run
```

When prompted, enter any question number (**1 to 32**) to run that specific program, or enter **`0`** to exit.

---

## 📚 Table of Contents & Question Bank

### Part 1: Core Lab Assignment Questions

#### 1. Arithmetic Operations with Division by Zero Handling [BTL 3]
- **File:** [ArithmeticOperations.cs](./ArithmeticOperations.cs)
- **Question:** Write a C# program to accept two numbers and perform arithmetic operations such as addition, subtraction, multiplication, division, and modulus. Handle division by zero appropriately using an option-based menu and `do-while` loop.
- **Key Concepts:** Operators (`+`, `-`, `*`, `/`, `%`), zero-division validation, `switch`, `do-while`.

#### 2. Student Marks Validation, Result & Grade [BTL 3]
- **File:** [StudentGrade.cs](./StudentGrade.cs)
- **Question:** Write a C# program to accept a student's marks and display the result (Pass/Fail) and grade using `if-else` statements. Validate that marks fall within the valid range $[0, 100]$ before processing.
- **Key Concepts:** Input validation, `double.TryParse`, `if-else if-else` ladder.

#### 3. Menu-Driven Calculator using Switch [BTL 3]
- **File:** [MenuCalculator.cs](./MenuCalculator.cs)
- **Question:** Develop a menu-driven calculator using the `switch` statement to perform addition, subtraction, multiplication, and division based on the user's choice. Repeat execution using a `do-while` loop.
- **Key Concepts:** `switch-case`, `do-while` loop, input parsing.

#### 4. Multiplication Table using Three Loop Variations [BTL 3]
- **File:** [MultiplicationTable.cs](./MultiplicationTable.cs)
- **Question:** Write a C# program to accept an integer number and display its multiplication table (from 1 to 10). Demonstrate the same logic using `for`, `while`, and `do-while` loops.
- **Key Concepts:** Loop constructs, formatted console output.

#### 5. Student Class with Constructor & Object Initializer [BTL 3]
- **File:** [StudentDemo.cs](./StudentDemo.cs)
- **Question:** Design a `Student` class containing roll number, name, and marks. Initialize and display student details using both a parameterized constructor and object initializer syntax.
- **Key Concepts:** Class design, auto-implemented properties, parameterized constructor, object initializer.

#### 6. Rectangle Class with Default & Parameterized Constructors [BTL 3]
- **File:** [RectangleDemo.cs](./RectangleDemo.cs)
- **Question:** Design a `Rectangle` class with default and parameterized constructors. Create objects using both constructors and calculate the area of each rectangle.
- **Key Concepts:** Default constructor, parameterized constructor, `this` keyword, instance methods.

---

### Part 2: Special Number Algorithms

#### 7. Armstrong & Palindrome Special Menu [BTL 3]
- **File:** [ArmstrongAndPalindrome.cs](./ArmstrongAndPalindrome.cs)
- **Question:** Develop an interactive C# program to check whether a given number is an Armstrong number, a Palindrome number, or both. Additionally, generate and list all Armstrong numbers and Palindrome numbers within the range $1$ to $1000$.
- **Key Concepts:** Modular helper methods, number reversal, power-of-digits summation, range filtering.

#### 8. Palindrome Number Checker [BTL 3]
- **File:** [PalindromeNumber.cs](./PalindromeNumber.cs)
- **Question:** Write a C# program to accept an integer, reverse its digits using a `while` loop, and determine whether the original number is equal to its reversed form (Palindrome).
- **Key Concepts:** Modulus (`% 10`), integer division (`/ 10`), `while` loop.

#### 9. Armstrong Number Checker [BTL 3]
- **File:** [ArmstrongNumber.cs](./ArmstrongNumber.cs)
- **Question:** Write a C# program to check whether a given number is an Armstrong number using a `do-while` loop (where the sum of each digit raised to the power of the total number of digits equals the original number).
- **Key Concepts:** `Math.Pow`, digit counting, `do-while` loop.

---

### Part 3: High-Frequency Exam Preparation Questions

#### 10. Simple & Compound Interest Calculator [BTL 3]
- **File:** [InterestCalculator.cs](./InterestCalculator.cs)
- **Question:** Write a C# program to accept Principal (P), Rate (R), and Time (T). Calculate and display both Simple Interest ($SI = \frac{P \times R \times T}{100}$) and Compound Interest ($CI = P(1 + \frac{R}{100})^T - P$). Validate that all inputs are strictly positive.
- **Key Concepts:** Mathematical formulas, `Math.Pow`, currency formatting (`:N2`).

#### 11. Temperature Converter (Celsius $\leftrightarrow$ Fahrenheit) [BTL 3]
- **File:** [TemperatureConverter.cs](./TemperatureConverter.cs)
- **Question:** Write a C# program to convert temperature from Celsius to Fahrenheit ($F = \frac{9}{5}C + 32$) and Fahrenheit to Celsius ($C = (F - 32) \times \frac{5}{9}$). Display notices for freezing ($\le 0^\circ\text{C}$) or boiling ($\ge 100^\circ\text{C}$) points.
- **Key Concepts:** Floating-point arithmetic, conditional checks.

#### 12. Swapping Two Numbers (With & Without Third Variable) [BTL 3]
- **File:** [SwapNumbers.cs](./SwapNumbers.cs)
- **Question:** Write a C# program to accept two integer values from the user and demonstrate swapping them:
  1. Using a temporary third variable.
  2. Without using any third variable (using arithmetic `+` and `-`).
- **Key Concepts:** Variable swapping logic, memory allocation understanding.

#### 13. Employee Salary Slip Generator [BTL 3]
- **File:** [SalaryCalculator.cs](./SalaryCalculator.cs)
- **Question:** Write a C# program to accept an employee's Basic Salary and compute:
  - $HRA = 20\%$ of Basic
  - $DA = 40\%$ of Basic
  - $PF = 12\%$ of Basic
  - $Gross = Basic + HRA + DA$
  - $Net = Gross - PF$  
  Print a well-formatted salary slip.
- **Key Concepts:** Percentage calculations, financial deductions, string interpolation formatting.

#### 14. Largest & Smallest of Three Numbers [BTL 3]
- **File:** [LargestOfThree.cs](./LargestOfThree.cs)
- **Question:** Write a C# program to accept three numbers and determine the largest and smallest among them using nested `if-else` statements.
- **Key Concepts:** Nested `if-else`, boundary conditions, equality checks.

#### 15. Leap Year Checker with Century Year Rules [BTL 3]
- **File:** [LeapYearChecker.cs](./LeapYearChecker.cs)
- **Question:** Write a C# program to accept a year and determine if it is a Leap Year using the full Gregorian rules: `(year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)`.
- **Key Concepts:** Logical operators (`&&`, `||`), century year exceptions.

#### 16. Slab-Wise Electricity Bill Calculator [BTL 3]
- **File:** [ElectricityBill.cs](./ElectricityBill.cs)
- **Question:** Write a C# program to calculate electricity bill amounts based on slab tariffs:
  - 1 to 100 units: ₹ 1.50/unit
  - 101 to 200 units: ₹ 2.50/unit
  - Above 200 units: ₹ 3.50/unit  
  Add a fixed meter charge of ₹ 50 to the final bill.
- **Key Concepts:** Tiered slab calculation, cumulative cost logic.

#### 17. Geometric Area Calculator Menu [BTL 3]
- **File:** [GeometricAreaMenu.cs](./GeometricAreaMenu.cs)
- **Question:** Develop a menu-driven C# program using `switch` and `do-while` to calculate the area of a Circle ($\pi r^2$), Triangle ($\frac{1}{2} b h$), Square ($s^2$), and Rectangle ($l \times w$).
- **Key Concepts:** `Math.PI`, menu loop, geometric formulas.

#### 18. Month Name & Days Finder [BTL 3]
- **File:** [MonthDaysFinder.cs](./MonthDaysFinder.cs)
- **Question:** Write a C# program using a `switch` statement to accept a month number ($1 - 12$) and display its name and total number of days (accounting for leap years in February).
- **Key Concepts:** `switch-case`, leap year prompt for February.

#### 19. Character Category Checker [BTL 3]
- **File:** [CharChecker.cs](./CharChecker.cs)
- **Question:** Write a C# program to accept a character from the user and determine whether it is a Vowel, Consonant, Numeric Digit, or Special Symbol.
- **Key Concepts:** `char.IsDigit`, `char.IsLetter`, nested `switch` for vowels.

#### 20. Prime Number Checker & Range Generator [BTL 3]
- **File:** [PrimeNumberChecker.cs](./PrimeNumberChecker.cs)
- **Question:** Write a C# program to verify whether a given integer $N$ is prime. In addition, generate and print all prime numbers between $1$ and $N$.
- **Key Concepts:** Primality testing up to $\sqrt{N}$, nested loop generation.

#### 21. Fibonacci Series Generator [BTL 3]
- **File:** [FibonacciSeries.cs](./FibonacciSeries.cs)
- **Question:** Write a C# program to generate and display the first $N$ terms of the Fibonacci sequence ($0, 1, 1, 2, 3, 5, 8, \dots$) using a `while` loop.
- **Key Concepts:** Series accumulation, variable shifting, `while` loop.

#### 22. 1D Array Statistics (Min, Max, Sum & Average) [BTL 3]
- **File:** [ArrayMinMaxAvg.cs](./ArrayMinMaxAvg.cs)
- **Question:** Write a C# program to input $N$ elements into a one-dimensional array. Find and display the maximum, minimum, sum, and average of the elements.
- **Key Concepts:** Array allocation, single-pass iteration, statistical aggregation.

#### 23. Linear Search in an Array [BTL 3]
- **File:** [LinearSearch.cs](./LinearSearch.cs)
- **Question:** Write a C# program to store integer elements in an array, accept a search key, and perform Linear Search. Report the index position if found or a "Not Found" message.
- **Key Concepts:** Array traversal, early termination via `break`, index tracking.

#### 24. Bank Account Class with OOP Transactions [BTL 3]
- **File:** [BankAccountDemo.cs](./BankAccountDemo.cs)
- **Question:** Design a `BankAccount` class with `AccountNumber`, `AccountHolderName`, and `Balance`. Provide methods for `Deposit()`, `Withdraw()` (with a minimum balance limit of ₹ 500), and `DisplayDetails()`.
- **Key Concepts:** Encapsulation, private set, business logic validation in methods.

#### 25. Employee Class with Constructor Overloading [BTL 3]
- **File:** [EmployeeConstructorOverloading.cs](./EmployeeConstructorOverloading.cs)
- **Question:** Design an `Employee` class having fields `EmpId`, `EmpName`, `Department`, and `Salary`. Implement:
  1. Default constructor
  2. Overloaded constructor with 2 arguments
  3. Overloaded constructor with 4 arguments  
  Demonstrate creating objects using each constructor and display their details.
- **Key Concepts:** Constructor overloading, default values, OOP instantiation.

#### 26. Book Class with Object Initializer [BTL 3]
- **File:** [BookObjectInitializer.cs](./BookObjectInitializer.cs)
- **Question:** Create a `Book` class with properties `BookId`, `Title`, `Author`, and `Price`. Instantiate objects using both a constructor and C# object initializer syntax.
- **Key Concepts:** Object initializer syntax, property syntax, parameterless constructor requirement.

#### 27. ShapeArea Class with Method Overloading [BTL 3]
- **File:** [MethodOverloadingArea.cs](./MethodOverloadingArea.cs)
- **Question:** Design a class `ShapeArea` demonstrating compile-time polymorphism (**Method Overloading**) by defining multiple `CalculateArea` methods for Circle, Rectangle, and Triangle.
- **Key Concepts:** Method overloading (different parameter counts and types), compile-time polymorphism.

---

### Part 4: Advanced C# Systems & OOP

#### 28. Student Result Management System [BTL 3]
- **File:** [StudentResultManagementSystem.cs](./StudentResultManagementSystem.cs)
- **Question:** Develop a C# console application to create a Student Result Management System. The program should accept student details and marks, calculate total and percentage, and display the grade.
- **Key Concepts:** Primitive data types, operators, expressions, `if-else`, `switch`.

#### 29. Mathematical Operations Menu (Factorial, Fibonacci, Prime, Palindrome & Table) [BTL 3]
- **File:** [MathOperationsMenu.cs](./MathOperationsMenu.cs)
- **Question:** Develop a C# console application program that provides a menu to perform operations such as factorial, Fibonacci series, prime number checking, palindrome checking, and multiplication table for any number with start and end point.
- **Key Concepts:** `for`, `while`, `do-while`, operators, conditional statements, and user input.

#### 30. Employee Management System (Inheritance & Polymorphism) [BTL 3]
- **File:** [EmployeeManagementSystem.cs](./EmployeeManagementSystem.cs)
- **Question:** Create an Employee Management System using `Employee`, `Manager`, and `Developer` classes. Use constructors to initialize employee details and demonstrate inheritance and polymorphism to calculate/display different salary structures.
- **Key Concepts:** Classes, objects, constructors, inheritance, method overriding (`virtual` / `override`), polymorphism.

#### 31. Online Payment System (Interfaces, Properties, Delegates & Events) [BTL 3]
- **File:** [OnlinePaymentSystem.cs](./OnlinePaymentSystem.cs)
- **Question:** Develop a C# application for an Online Payment System using an `IPayment` interface. Implement different payment methods such as UPI, Credit Card, and Debit Card. Use properties for payment details, delegates for payment processing, and events to display a payment-success notification.
- **Key Concepts:** Interfaces, properties, delegates, events.

#### 32. Banking Application (Exception Handling & Garbage Collection) [BTL 3]
- **File:** [BankingExceptionAndGC.cs](./BankingExceptionAndGC.cs)
- **Question:** Develop a C# Banking Application that allows users to create an account, deposit money, withdraw money, and check balance. Handle exceptions such as invalid input, insufficient balance, and invalid transaction amounts, and demonstrate how unused objects are managed through garbage collection.
- **Key Concepts:** Exception handling (`try`, `catch`, `finally`, `throw`), custom exceptions, garbage collection (`GC.Collect()`, `GC.WaitForPendingFinalizers()`, finalizers).

---

## 🗂️ Project File Structure

```text
ConsoleApp1/
├── ArithmeticOperations.cs          # Q1: Arithmetic operations & zero check
├── StudentGrade.cs                  # Q2: Student marks & grade logic
├── MenuCalculator.cs                # Q3: Switch-case calculator
├── MultiplicationTable.cs           # Q4: For, while, do-while tables
├── StudentDemo.cs                   # Q5: Student class & initializers
├── RectangleDemo.cs                 # Q6: Rectangle constructors & area
├── ArmstrongAndPalindrome.cs        # Q7: Special Armstrong & Palindrome menu
├── PalindromeNumber.cs              # Q8: Palindrome number checker
├── ArmstrongNumber.cs               # Q9: Armstrong number checker
├── InterestCalculator.cs            # Q10: Simple & Compound interest
├── TemperatureConverter.cs          # Q11: Celsius <-> Fahrenheit
├── SwapNumbers.cs                   # Q12: Swapping with/without 3rd variable
├── SalaryCalculator.cs              # Q13: Employee salary slip
├── LargestOfThree.cs                # Q14: Largest of 3 numbers
├── LeapYearChecker.cs               # Q15: Complete leap year rules
├── ElectricityBill.cs               # Q16: Slab-wise electricity billing
├── GeometricAreaMenu.cs             # Q17: Geometric area menu
├── MonthDaysFinder.cs               # Q18: Month name & days
├── CharChecker.cs                   # Q19: Vowel/consonant/digit/symbol
├── PrimeNumberChecker.cs            # Q20: Prime checker & generator
├── FibonacciSeries.cs               # Q21: Fibonacci sequence generator
├── ArrayMinMaxAvg.cs                # Q22: Array statistics
├── LinearSearch.cs                  # Q23: Linear search in array
├── BankAccountDemo.cs               # Q24: Bank account OOP transactions
├── EmployeeConstructorOverloading.cs# Q25: Constructor overloading
├── BookObjectInitializer.cs         # Q26: Object initializer syntax
├── MethodOverloadingArea.cs         # Q27: Method overloading
├── StudentResultManagementSystem.cs # Q28: Student result management system
├── MathOperationsMenu.cs            # Q29: Math operations menu (loops demo)
├── EmployeeManagementSystem.cs      # Q30: Employee inheritance & polymorphism
├── OnlinePaymentSystem.cs           # Q31: IPayment, delegates & events
├── BankingExceptionAndGC.cs         # Q32: Exception handling & garbage collection
├── Program.cs                       # Main interactive menu (do-while)
├── ConsoleApp1.csproj               # .NET 10 project file
└── README.md                        # Complete documentation & question bank
```
