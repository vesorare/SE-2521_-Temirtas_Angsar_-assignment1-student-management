# SE-2521_-Temirtas_Angsar_-assignment1-student-management


Assignment 1: Object-Oriented Student Management System

A. Project Overview

This project is an Object-Oriented Student Management System developed using the Java programming language. The main purpose of the program is to demonstrate a practical understanding of core Java concepts and object-oriented programming (OOP) principles through the simulation of a simple academic management scenario.

The system is built around two main entities: Student and Course. Each student has personal and academic information such as name, ID, major, GPA, and earned credits. A course manages multiple students and performs aggregate operations such as calculating the average GPA and identifying the student with the highest number of credits.

This project integrates multiple topics learned during the course, including:

Java data types and variables
Conditional statements and loops
Arrays and arrays of objects
Classes, objects, and constructors
Encapsulation and data hiding using access modifiers
Getter and setter methods for controlled data access
Composition (a Course *has* Students)
Static utility methods for array processing

The program is designed to be modular, readable, and maintainable, following good coding practices and object-oriented design principles.


B. Class Descriptions

Student Class

The `Student` class represents an individual student and encapsulates all student-related data and behavior.

Private Fields:

`name` — stores the full name of the student
`id` — stores the student ID
`major` — stores the academic program or major
`gpa` — stores the current Grade Point Average
`credits` — stores the total number of earned credits

All fields are declared as `private` to enforce encapsulation and prevent direct access from outside the class.

Constructor:
The constructor accepts `name`, `id`, and `major` as parameters and initializes `gpa` to `0.0` and `credits` to `0`. This ensures that every `Student` object starts in a valid and consistent state.

Methods:

* Getter and setter methods provide controlled access to private fields
* `add_credits(int a)` increases the total earned credits while preventing invalid values
* `is_honors()` returns `true` if the student’s GPA is 3.5 or higher
* `to_string()` returns a formatted textual representation of the student object, allowing easy output using `System.out.println()`


Course Class

The `Course` class represents an academic course and demonstrates composition, as it contains an array of `Student` objects.

Private Fields:

`course_name` — name of the course
`instructor` — name of the instructor
`students[]` — an array that stores enrolled students

Constructor:
The constructor initializes the course name, instructor, and creates an array of students with a fixed size specified by the user.

Methods:

`add_student(Student s, int index)` inserts a student into the array at a given index, with bounds checking to prevent runtime errors
`course_average_gpa()` calculates and returns the average GPA of all enrolled students
`highest_credit_student()` identifies and returns the student with the highest number of credits
`to_string()` provides a summary of the course information

The `Course` class does not modify student data directly, reinforcing separation of responsibilities and proper object interaction.


C. Instructions to Compile and Run

To compile and run the program, navigate to the `src` directory where the `.java` files are located.

Compile all Java files:

bash
javac *.java


Run the main program:

bash
java Main


The program will create multiple students, update their GPAs and credits, display their information, and perform course-level and array-based calculations.


E. Reflection

Through this project, I gained a deeper understanding of how object-oriented programming concepts are applied in real Java applications. I learned how encapsulation protects data integrity by restricting direct access to class fields and how getters and setters help manage object state safely. Working with arrays of objects also improved my understanding of memory management and iteration in Java.

One of the main challenges was correctly distinguishing between static and non-static methods and ensuring that methods were called on objects rather than on class names. Handling null values in arrays and validating user data also required careful attention. Overall, this project demonstrated the benefits of OOP principles such as modularity, reusability, and maintainability, making the code easier to extend and debug in future developments.
