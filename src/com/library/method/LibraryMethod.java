package com.library.method;

import java.util.Scanner;

public class LibraryMethod {
    static final Scanner sc = new Scanner(System.in);
    private String[] book = {"JAVA", "DBMS", "WEB", "ENGLISH", "HINDI", "GUJARATI"};
    private String[] issueBookList = new String[0];

    public void showAllBook() {
        for (String element : book) {
            System.out.println(element);
        }
    }

    public void searchBook(){
        System.out.print("Enter which book you want to search: ");
        String search = sc.nextLine();
        boolean foundBook = false;
        for(int i = 0; i < book.length; i++){
            if(search.equalsIgnoreCase(book[i])){
                System.out.println("Book found");
                foundBook = true;
                break;
            }
        }
        if(!foundBook){
            System.out.println("Book not found");
        }
    }

    public void issueBook() {
        System.out.print("Enter which book you want to issue: ");
        String issueBookName = sc.nextLine();
        boolean found = false;
        int remove = -1;
        for (int i = 0; i < book.length; i++) {
            if (issueBookName.equalsIgnoreCase(book[i])) {
                found = true;
                remove = i;
                break;
            }
        }
        if (!found) {
            System.out.println("Sorry we don't have this book yet..");
            System.out.println("Or you have typed wrong book name");
        } else {
            System.out.println("Book issued successfully..!!");


            String[] newBook = new String[book.length - 1];
            int j = 0;
            for (int i = 0; i < book.length; i++) {
                if (i != remove) {
                    newBook[j] = book[i];
                    j++;
                }
            }
            book = newBook;
            String[] newIssued = new String[issueBookList.length+1];
            for(int i = 0; i < issueBookList.length; i++){
                newIssued[i] = issueBookList[i];
            }
            newIssued[newIssued.length-1] = issueBookName;
            issueBookList = newIssued;
        }
    }

    public void returnBook(){
        System.out.print("Enter the book that you want to return: ");
        String returnBookName = sc.nextLine();
        returnBookName = returnBookName.toUpperCase();
        int remove = -1;
        for(int i = 0; i < issueBookList.length; i++){
            if(returnBookName.equalsIgnoreCase(issueBookList[i])){
                remove = i;
                System.out.println("Book returned successfully");
                break;
            }
        }
        if(remove == -1){
            System.out.println("You cannot return a book that was not issued.");
            System.out.println("Check book name");
            return;
        }

        // removing issued book from issueBookList
        String[] newIssued = new String[issueBookList.length - 1];
        int j = 0;
        for(int i = 0; i < issueBookList.length; i++){
            if(i != remove){
                newIssued[j] = issueBookList[i];
                j++;
            }
        }
        issueBookList = newIssued;

        // updating book after returning
        String[] newBook = new String[book.length+1];
        for(int i = 0; i < book.length; i++){
            newBook[i] = book[i];
        }
        newBook[newBook.length-1] = returnBookName;
        book = newBook;

    }

    public void addBook(){
        System.out.print("Enter which book do you want to add: ");
        String addBookName = sc.nextLine();
        addBookName = addBookName.toUpperCase();
        String[] addedBook = new String[book.length+1];

        for(int i = 0; i < book.length; i++){
                addedBook[i] = book[i];
        }
        addedBook[addedBook.length-1] = addBookName;
        book = addedBook;
        System.out.println("Book added successfully..!!");
        System.out.println("Thanks for adding book");
    }
}

