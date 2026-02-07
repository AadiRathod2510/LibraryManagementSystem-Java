/**
 * Class Name: Main

 * Responsibility:
 * Acts as the entry point of the Library Management System and
 * controls the overall user interaction flow.

 * Key Features:
 * - Displays the main menu to the user
 * - Accepts and validates user choices
 * - Delegates operations to appropriate Library components
 * - Handles input-related exceptions gracefully
 */

package com.library.oops;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library obj = new Library(sc);
        System.out.println("Welcome to our library..Tell us what you want to do..");
        System.out.println("-------------------------------------------------------");
        System.out.println("Press 1 to see all available books");
        System.out.println("Press 2 to issue a book");
        System.out.println("Press 3 to return the book");
        System.out.println("Press 4 to add a book to library");
        System.out.println("Press 5 to search for a book");
        System.out.println("Press 6 to exit the library");
        System.out.println("-------------------------------------------------------");
        int choice = 0;

            do {
                try{
                    System.out.print("Press and tell what you want to do: ");
                    choice = sc.nextInt();
                    switch (choice){
                        case 1:
                            obj.objShow.showingBooks();
                            //sc.nextLine();
                            break;

                        case 2:
                            obj.objIssue.issuingBook();
                            //sc.nextLine();
                            break;

                        case 3:
                            obj.objReturn.returningBook();
                            // sc.nextLine();
                            break;

                        case 4:
                            obj.objAdd.addingBook();
                            //sc.nextLine();
                            break;

                        case 5:
                            obj.objSearch.searchingBook();
                            //sc.nextLine();
                            break;

                        case 6:
                            System.out.println("Exiting the Library....");
                            System.out.println("Thank you for visiting...Hope you visit again");
                            break;

                        default:
                            System.out.println("Invalid input");
                    }
                    System.out.println();

                }
                catch (InputMismatchException e){
                    System.out.println("ERROR: Enter number only");
                    sc.nextLine();
                    System.out.println();
                }

            }while (choice != 6);
    }
}
