/**
 * Class Name: ReturnBook

 * Responsibility:
 * Handles the process of returning an issued book back to the library.

 * Key Features:
 * - Accepts the returned book name from the user
 * - Validates whether the book was actually issued
 * - Moves the book from issued list back to available list

 * Designed for:
 * Library Management System – Book return functionality
 */

package com.library.oops;

import java.util.*;

public class ReturnBook {
    private Scanner sc;

    // List of books that are currently issued
    private LinkedList<String> issuedBook;

    // List of available books in the library
    private LinkedList<String> availableBookList;

    // Stores the name of the book being returned
    private String returnBookName;

    // Initializes ReturnBook with shared data and input source
    public ReturnBook(Scanner sc, LinkedList <String> issuedBook,LinkedList <String> availableBookList){
        this.sc = sc;
        this.issuedBook = issuedBook;
        this.availableBookList = availableBookList;
    }

    /**
     * Returns a book by validating it against the issued list
     * and updating the library records accordingly.
     */
    public void returningBook(){
        System.out.print("Enter the book that you want to return: ");
        sc.nextLine();
        returnBookName = sc.nextLine();
        returnBookName = returnBookName.toUpperCase();

        if(issuedBook.contains(returnBookName)){
            System.out.println("Book returned successfully");
            availableBookList.add(returnBookName);
            issuedBook.remove(returnBookName);
        }
        else {
            System.out.println("You cannot return a book that was not issued.");
            System.out.println("Check book name");
        }
    }
}
