# SmartCampus System

**Author:** Aditi Singh

## Problem Statement
The goal of this assignment is to build a Smart Campus Management System for managing students, courses, and enrollments using core Object-Oriented Programming (OOP) concepts in Java.

The system incorporates:
- **Collections Framework** to manage entities memory-efficiently.
- **Custom Exception Handling** to tackle invalid or negative inputs cleanly.
- **Multithreading** to simulate concurrent background enrollment processing.
- **File Handling (BONUS & Unique Feature)** to persist student, course, and enrollment data across application restarts.

## Features Included
1. **Student Management**: Add and View students (ID, Name, Email).
2. **Course Management**: Add and view courses (ID, Name, Fee).
3. **Enroll Students**: Students can safely enroll in multiple courses simultaneously, with a background process handling the registration to avoid system blocks.
4. **Data Persistence**: At shutdown, all the state collections are natively serialized to the filesystem (`.dat` files) using Object Serialization and load on system startup.
5. **Exceptions Checking**: A robust menu system handling standard format mismatches and a custom `InvalidInputException`.

## Setup and Execution
1. Open a terminal and navigate to this folder.
2. Compile the source code:
   `javac smartcampus/*.java`
3. Execute the resulting bytecode in the JVM:
   `java smartcampus.SmartCampusSystem`

## Example Output Console (For Screenshot Reference)
```text
==========================================
   Welcome to SmartCampus System    
   Author: Aditi Singh      
==========================================
Data loaded successfully.

----------- MAIN MENU -----------
1. Add Student
2. Add Course
3. Enroll Student
4. View Students
5. View Enrollments
6. Exit
Enter your choice: 1
Enter Student ID: 101
Enter Name: Rahul Kumar
Enter Email: rahul@example.com
Student added successfully!

----------- MAIN MENU -----------
1. Add Student
2. Add Course
3. Enroll Student
4. View Students
5. View Enrollments
6. Exit
Enter your choice: 3
Enter Student ID: 101
Enter Course ID: 501
Enrollment request submitted and processing asynchronously.
Thread-0 - Processing enrollment for Student Rahul Kumar into Course Java Programming...
Thread-0 - Enrollment SUCCESS: Rahul Kumar is now enrolled in Java Programming

...
Enter your choice: 6
Saving data and shutting down...
Data saved successfully.
Thank you for using SmartCampus System.
```

## Scenario-Based MCQs Responses

**MCQ 1: Collections Design**
**Answer: B. HashMap<Student, ArrayList<Course>>**
*Reasoning*: Using a HashMap provides O(1) average lookup time when you need to access a student record and map it to a List of enrolled courses efficiently. 

**MCQ 2: Exception Handling Scenario**
**Answer: C. Throw a custom exception like InvalidFeeException**
*Reasoning*: For domain-specific errors like negative fees, relying on Java's built-in exceptions is restrictive. A specific named custom exception immediately clarifies the domain error occurring. Note: Demonstrated in our project using `InvalidInputException`.

**MCQ 3: Multithreading Use Case**
**Answer: B. Use synchronized block or thread-safe collection**
*Reasoning*: Modifying collections spanning multiple threads causes unpredictable Thread Interference & race conditions. Restricting concurrent access ensures consistent application state (implemented via `synchronized` block over the map).

**MCQ 4: OOP Design Decision**
**Answer: B. Interface**
*Reasoning*: An interface provides a highly structured contract guaranteeing any type of course will provide a body for `calculateFee()`. (An abstract class also applies, but interface allows for multiple inheritance structures).

## Unique Feature
To make the codebase robust and fully-functional, **Binary Serialization** was introduced as a "file handling" method to persist the nested HashMaps. Every Object is written natively cleanly. Next launch will load `courses.dat`, `students.dat`, and `enrollments.dat` successfully restoring state context.
