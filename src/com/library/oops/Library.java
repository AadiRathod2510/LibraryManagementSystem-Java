/**
 * Class Name: Library

 * Responsibility:
 * Acts as the central coordinator of the Library Management System
 * by maintaining shared data and initializing all functional components.

 * Key Features:
 * - Stores the list of available books
 * - Tracks issued books separately
 * - Creates and manages helper classes for library operations
 * - Shares common resources like Scanner and book lists
 */

package com.library.oops;

import java.util.*;

public class Library {
    private Scanner sc;

    // Stores all available books in the library
    private LinkedList<String> availableBookList = new LinkedList<>(List.of("JAVA", "DBMS", "WEB DEVELOPMENT", "PYTHON", "PHP", "C", "C++"));

    // Stores books that are currently issued
    LinkedList <String> issuedBookList = new LinkedList<>();

    // Helper objects responsible for specific library operations
    ShowAllBook objShow;
    IssueBook objIssue;
    ReturnBook objReturn;
    AddBook objAdd;
    SearchBook objSearch;

    /**
     * Initializes the library system by setting up shared data
     * and creating required operation-specific objects.
     */
    public Library(Scanner sc) {
        this.sc = sc;
        objShow = new ShowAllBook(availableBookList);
        objIssue = new IssueBook(sc, availableBookList, issuedBookList);
        objReturn = new ReturnBook(sc, issuedBookList, availableBookList);
        objAdd = new AddBook(sc, availableBookList);
        objSearch = new SearchBook(sc, availableBookList);
    }
}
