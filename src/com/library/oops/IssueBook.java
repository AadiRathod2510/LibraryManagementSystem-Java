/**
 * Class Name: IssueBook

 * Responsibility:
 * Handles the process of issuing a book from the library to a user.

 * Key Features:
 * - Accepts book name input from the user
 * - Validates book availability
 * - Moves the book from available list to issued list

 * Designed for:
 * Library Management System – Book issuing functionality
 */

package com.library.oops;

import java.util.*;

public class IssueBook {
    private Scanner sc;

    // List of all available books in the library
    private LinkedList <String> availableBookList;

    // List of books that have been issued
    private LinkedList <String> issuedBookList;

    // Stores the name of the book requested by the user
    private String issueBookName;

    // Initializes IssueBook with shared resources from Library class.
    public IssueBook(Scanner sc, LinkedList <String> availableBookList,LinkedList <String> issuedBookList){
        this.sc = sc;
        this.availableBookList = availableBookList;
        this.issuedBookList = issuedBookList;
    }

    // Issues a book by validating its availability and updating both available and issued book lists.
    public void issuingBook(){
        if(availableBookList.isEmpty()){
            System.out.println("No books available in the library right now.");
        }
        else{
            System.out.print("Enter which book you want to issue: ");
            sc.nextLine();
            issueBookName = sc.nextLine();
            issueBookName = issueBookName.toUpperCase();

            if(availableBookList.contains(issueBookName)){
                System.out.println("Book issued successfully..!!");
                availableBookList.remove(issueBookName);
                issuedBookList.add(issueBookName);
            }
            else {
                System.out.println("Sorry we don't have this book yet..");
                System.out.println("Or you have typed wrong book name");
            }
        }
    }
}
