package com.nt.SinglyLinkedList;

import java.util.Scanner;

public class Main {

	public static void printMenu() {

		System.out.println("************MENU********");
		System.out.println("Enter 1 to insert");

		System.out.println("Enter 2 To Delete");

		System.out.println("Enter 3 to Search");
		
		System.out.println("Enter 4 to display");

		System.out.println("Enter 5 to exit");

		
		System.out.println("Enter Your Choice");

		System.out.println("**********************************");

	}

	public static void insertMenu() {

		System.out.println("Press 1 to insert from Head");

		System.out.println("Press 2 to insert from tail");

		System.out.println("Press 3 insert at specific postion");

	}

	public static void printDeleteMenu() {

		System.out.println("Press 1 to Delete from Head");

		System.out.println("Press 2 to Delete from tail");

		System.out.println("Press 3 Delete at specific postion");

	}

	public static void main(String[] args) {

		LinkedListOperation list = new LinkedListOperation();
//
//		list.insertAtBeginning(12);
//		list.insertAtBeginning(11);
//
//		list.insertAtEnd(13);
//		list.insertAtEnd(908);
//		list.insertAtEnd(1232);
//		list.insertAtPosition(0, 2);
//
//		list.printData();

		System.out.println("**********WELCOME TO LINKEDLIST APP ***************");

		Scanner sc = new Scanner(System.in);

		while (true) {

			try {

				printMenu();

				// read the choice

				int choice = sc.nextInt();
				if (choice == 1) {
					// inserrt op

					insertLinkedList(list);

				} else if (choice == 2) {

					// delete op

					deleteFromLinkedList(list);

				} else if (choice == 3) {

					// search op

					System.out.println("Enter the data to search");

					int data = sc.nextInt();

					boolean result = list.serchData(data);

					if (result) {

						System.out.println("Yes data is present in list");
					} else {

						System.out.println("Data is not present in list");

					}
				}else if (choice ==4) {
					
					list.printData();
				}

				 else if (choice == 5) {

					// exit

					System.out.println("Thank you for using app");
					break;

				} else {

					System.out.println("Invalid Choice");
				}

			} catch (Exception e) {

				System.out.println(e.getMessage());
			}
		}
	}

	private static void insertLinkedList(LinkedListOperation list) {

		insertMenu();

		System.out.println("Enter a Choice ??");

		Scanner sc = new Scanner(System.in);

		int insertChoice = sc.nextInt();

		if (insertChoice == 1) {

			System.out.println("Enter your data");

			int data = sc.nextInt();
			list.insertAtBeginning(data);
			System.out.println("Success");

		} else if (insertChoice == 2) {
			System.out.println("Enter your data");

			int data = sc.nextInt();
			list.insertAtEnd(data);
			System.out.println("Success");

		} else if (insertChoice == 3) {

			System.out.println("Enter postion");

			int postion = sc.nextInt();
			System.out.println("Enter your data");

			int data = sc.nextInt();
			list.insertAtPosition(data, postion);
			System.out.println("Success");

		} else {

			System.out.println("invalid Choice ");

		}

	}

	private static void deleteFromLinkedList(LinkedListOperation list) {

		printDeleteMenu();

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter delete choice ??");

		int deleteChoice = sc.nextInt();

		if (deleteChoice == 1) {

			list.deleteFirst();
			System.out.println("Deleted !!");
		} else if (deleteChoice == 2) {

			list.deleteLast();
			System.out.println("Deleted !!");
		} else if (deleteChoice == 3) {

			System.out.println("Enter the postion");

			int postion = sc.nextInt();
			list.deleteSpecific(postion);
			System.out.println("Deleted !!");

		} else {

			System.out.println("Invalid Delete Choice");
		}

	}

}
