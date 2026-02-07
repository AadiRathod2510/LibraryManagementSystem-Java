package com.library.method;

import java.util.Scanner;

public class BasicLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryMethod obj = new LibraryMethod();
        System.out.println("Welcome to our library..Tell us what you want to do..");
        System.out.println("-------------------------------------------------------");
        System.out.println("Press 1 to see all available books");
        System.out.println("Press 2 to issue a book");
        System.out.println("Press 3 to return the book");
        System.out.println("Press 4 to add a book to library");
        System.out.println("Press 5 to search for a book");
        System.out.println("Press 6 to exit the library");
        System.out.println("-------------------------------------------------------");
        int choice;
        do {
            System.out.print("Press and tell what you want to do: ");
            choice = sc.nextInt();
                switch (choice){
                    case 1:
                        obj.showAllBook();
                        break;

                    case 2:
                        obj.issueBook();
                        break;

                    case 3:
                        obj.returnBook();
                        break;

                    case 4:
                        obj.addBook();
                        break;

                    case 5:
                        obj.searchBook();
                        break;

                    case 6:
                        System.out.println("Exiting the Library....");
                        System.out.println("Thank you for visiting...Hope you visit again");
                        break;

                    default:
                        System.out.println("Invalid input");
                }
            System.out.println();
        }while (choice != 6);
    }
}
