package com.nt.CircularLinkedList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();
        Scanner scanner = new Scanner(System.in);
        int choice, data, position;

        do {
            System.out.println("\nCircular Linked List Operations:");
            System.out.println("1. Add Front");
            System.out.println("2. Add End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete Front");
            System.out.println("5. Delete End");
            System.out.println("6. Display Forward");
            System.out.println("7. Display Backward");
            System.out.println("8. Search Data");
            System.out.println("9. Print List");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data to add at front: ");
                    data = scanner.nextInt();
                    list.addFront(data);
                    System.out.println("Data Added at front");
                    break;
                case 2:
                    System.out.print("Enter data to add at end: ");
                    data = scanner.nextInt();
                    list.addEnd(data);
                    System.out.println("Data addded at last");
                    break;
                case 3:
                    System.out.print("Enter position to insert at: ");
                    position = scanner.nextInt();
                    System.out.print("Enter data to insert: ");
                    data = scanner.nextInt();
                    list.insertAtPosition(position, data);
                    System.out.println("Data added at postion "+position +" and data is "+ data);
                    break;
                case 4:
                    list.deleteFront();
                    System.out.println("Data is deleted from end");
                    break;
                case 5:
                    list.deleteEnd();
                    System.out.println("Data is deleted from last");
                    break;
                case 6:
                    list.displayForward();
                    System.out.println("Data is display forward");
                    break;
                case 7:
                    list.displayBackward();
                    System.out.println("data is displayed backward");
                    break;
                case 8:
                    System.out.print("Enter data to search: ");
                    data = scanner.nextInt();
                    if (!list.serchData(data)) {
                        System.out.println("Data is not Found");
                    }
                    break;
                case 9:
                    list.printData();
                    break;
                case 10:
                    System.out.println("Exiting...");
                    System.out.println("Thanks for using this App");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 10);
        
        scanner.close();
    }
}
