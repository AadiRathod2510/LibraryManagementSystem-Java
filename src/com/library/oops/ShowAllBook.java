/**
 * Class Name: ShowAllBook

 * Responsibility:
 * Displays all currently available books in the library.

 * Key Features:
 * - Reads the shared book collection
 * - Prints each book to the console

 * Designed for:
 * Library Management System – View available books feature
 */

package com.library.oops;

import java.util.*;

public class ShowAllBook {

    // Reference to the shared list of available books
    private LinkedList <String> availableBookList;

    // Receives the shared book list from the Library class.
    public ShowAllBook(LinkedList <String> availableBookList){
        this.availableBookList = availableBookList;
    }

    // Prints all available books to the console.
    public void showingBooks(){
        if(availableBookList.isEmpty()){
            System.out.println("There are no books to display.");
        }
        for(String element : availableBookList){
            System.out.println(element);
        }
    }
}
