# Library Management System – Java

A console-based **Library Management System** developed in Java to demonstrate
progressive learning and design improvement — starting from a
method-based procedural approach and later upgraded to a
clean Object-Oriented Programming (OOP) design.

This project focuses on improving code structure, reusability, readability,
and real-world design practices using core Java concepts.

---

## Project Versions

### Version 1: Method-Based Library System
**Package:** `com.library.method`

**Files:**
- `BasicLibrary.java`
- `LibraryMethod.java`

#### Description
- This version was built during the early phase of Java learning.
- Implemented using arrays
- Core logic handled through methods
- A single helper class manages all library operations
- Manual array resizing for:
    - Adding books
    - Issuing books
    - Returning books

#### Features
- Show all available books
- Issue a book
- Return a book
- Add a new book
- Search for a book
- Menu-driven console interface

#### Concepts Used
- Arrays
- Methods
- Loops and conditionals
- Scanner for input handling
- Basic modularization

---

### Version 2: OOP-Based Library Management System
**Package:** `com.library.oops`

#### Design Overview
This version follows proper Object-Oriented Programming principles with:
- Clear separation of responsibilities
- Central coordination through a Library class
- Improved maintainability and scalability

#### Classes and Responsibilities

| Class Name    | Responsibility |
|--------------|----------------|
| `Main`       | Entry point, menu handling, input validation |
| `Library`    | Central coordinator and shared data holder |
| `ShowAllBook`| Displays available books |
| `IssueBook`  | Issues books and updates records |
| `ReturnBook` | Handles book returns |
| `AddBook`    | Adds new books to the library |
| `SearchBook` | Searches for books |

#### Key Improvements Over Version 1
- Replaced arrays with LinkedList
- Eliminated manual resizing logic
- Each class follows the Single Responsibility Principle
- Shared resources passed via constructors
- Cleaner, more readable, and extensible architecture

#### Concepts Used
- Object-Oriented Programming
- Encapsulation
- Composition
- LinkedList
- Constructor-based dependency sharing
- Exception handling (`InputMismatchException`)
- Clean and modular code structure

Version 2 represents the refined and recommended implementation.

---

## Learning Outcomes

- Understanding procedural vs OOP-based design
- Practical use of arrays vs LinkedList
- Applying core OOP principles in a real project
- Constructor-based dependency sharing
- Writing clean, modular, and maintainable Java code

---

## Author

Name: Aadi Rathod 

---

## Note

Both versions are intentionally included to demonstrate learning progression
and architectural improvement.
