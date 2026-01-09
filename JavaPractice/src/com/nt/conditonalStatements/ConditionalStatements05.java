package com.nt.conditonalStatements;

import java.util.Scanner;

public class ConditionalStatements05 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("press button of the above 1,2,3,4,5,6,7,8,9");
		int button = sc.nextInt();

		switch (button) {
		case 1: {

			System.out.println("hii swaraj");
			break;
		}
		case 2: {

			System.out.println("hii priyanka");
			break;

		}
		case 3: {

			System.out.println("hii mayuri");
			break;
		}
		case 4: {

			System.out.println("hii ashu");
			break;
		}
		case 5: {

			System.out.println("hii rohit");
			break;
		}
		case 6: {

			System.out.println("hii swaraj");
			break;
		}
		case 7: {

			System.out.println("hii siddanth");
			break;
		}
		case 8: {

			System.out.println("hii rohan");
			break;
		}

		default:

			System.out.println("Unexpected value: " + button);
		}
	}
}
