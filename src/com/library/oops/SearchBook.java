/**
 * Class Name: SearchBook

 * Responsibility:
 * Handles searching for a specific book in the library collection.

 * Key Features:
 * - Accepts book name input from the user
 * - Performs case-insensitive search using normalized input
 * - Displays search result to the user

 * Designed for:
 * Library Management System – Book search functionality
 */

package com.library.oops;

import java.util.*;

public class SearchBook {
    private Scanner sc;

    // List of all available books in the library
    private LinkedList <String> availableBookList;

    // Stores the name of the book being searched
    private String searchBookName;

    // Initializes SearchBook with shared input source and book list
    public SearchBook(Scanner sc, LinkedList <String> availableBookList){
        this.sc = sc;
        this.availableBookList = availableBookList;
    }

    // Searches for a book in the library and displays whether it is available or not.
    public void searchingBook(){
        System.out.print("Enter which book you want to search: ");
        sc.nextLine();
        searchBookName = sc.nextLine();
        searchBookName = searchBookName.toUpperCase();
        if(availableBookList.contains(searchBookName)){
            System.out.println("Book found");
        }
        else {
            System.out.println("Book not found");
        }
    }
}
