# Library Management System

## Project Overview
The Library Management System is a robust, beginner-friendly console-based Java application. It demonstrates core Object-Oriented Programming (OOP) principles by modeling a real-world library scenario. Users can manage books and members, process borrowing and returning of books, and track fines for late returns. Data persistence is achieved via file I/O operations.

## Features
- **Book Management:** Add, remove, and search for books by title or author.
- **Member Management:** Register new members with unique IDs.
- **Borrow & Return Workflows:** 
  - Validates book availability before borrowing.
  - Automatically calculates 14-day due dates.
  - Applies a $1/day fine for late returns.
- **Reporting:** View all books, available books, and overall library statistics (total books, borrowed count, total outstanding fines).
- **Data Persistence:** Automatically saves and loads book and member data from text files (`sample_data/`).

## OOP Concepts Used
1. **Encapsulation:** All attributes in `Book` and `Member` classes are private, accessed exclusively via public getters and setters. Validations (like non-empty ISBNs) are encapsulated within these setters.
2. **Constructors:** Overloaded constructors are provided for classes to allow for flexible object creation.
3. **Composition:** The `Library` class is composed of lists of `Book` and `Member` objects. The `Member` class contains a list of borrowed `Book` objects.
4. **Exception Handling:** Try-catch blocks are extensively used to gracefully handle `InputMismatchException` during user input and `IOException` during file handling.

## Installation Steps
1. Clone or download the repository.
2. Ensure you have Java JDK 17 or higher installed (`java -version`).
3. Navigate to the project root directory (`LibraryManagementSystem`).

## How to Run
1. Compile the source code:
   ```bash
   javac src/*.java
   ```
2. Run the main class from the root directory:
   ```bash
   java -cp src LibrarySystem
   ```

## Sample Output
```
=====================================
  Welcome to Library Management System  
=====================================
Loading data from files...
Data loaded successfully.

--- Main Menu ---
1. Add Book
2. Remove Book
3. Register Member
...
10. Display Library Statistics
0. Exit & Save

Enter your choice: 6

--- All Books ---
ISBN: 9780134685991 | Title: Effective Java             | Author: Joshua Bloch         | Genre: Programming     | Status: Available 
ISBN: 9780596009205 | Title: Head First Java            | Author: Kathy Sierra         | Genre: Programming     | Status: Available 
...
```
