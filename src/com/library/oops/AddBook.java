package com.library.oops;

import java.util.*;

/**
 * Class Name: AddBook

 * Responsibility:
 * Handles the process of adding a new book to the library collection.

 * Key Features:
 * - Accepts book name input from the user
 * - Normalizes input for consistency
 * - Stores the new book in the shared library list

 * Designed for:
 * Library Management System – Add book functionality
 */

public class AddBook {
    private Scanner sc;

    // List of all available books in the library
    private LinkedList <String> availableBookList;

    // Stores the name of the book to be added
    private String addBookName;

    // Initializes AddBook with shared input source and book list.
    public AddBook(Scanner sc, LinkedList <String> availableBookList){
        this.sc = sc;
        this.availableBookList = availableBookList;
    }

    // Adds a new book to the library by taking user input and updating the available book list.
    public void addingBook(){
        System.out.print("Enter which book do you want to add: ");
        sc.nextLine();
        addBookName = sc.nextLine();
        addBookName = addBookName.toUpperCase();

        availableBookList.add(addBookName);
        System.out.println("Book added successfully..!!");
        System.out.println("Thanks for adding book");
    }
}
