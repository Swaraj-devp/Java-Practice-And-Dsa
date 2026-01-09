package com.nt.Exercise;

import java.util.Scanner;

public class Exercise07PositiveNegativeCount {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int positiveCount = 0;
		int negativeCount = 0;
		int zeroCount = 0;

		while (true) {
			System.out.print("Enter a number (or type 'exit' to finish): ");

			if (scanner.hasNext("exit")) {
				break;
			}

			if (scanner.hasNextInt()) {
				int number = scanner.nextInt();

				if (number > 0) {
					positiveCount++;
				} else if (number < 0) {
					negativeCount++;
				} else {
					zeroCount++;
				}
			} else {
				System.out.println("Invalid input. Please enter a number or type 'exit' to finish.");
				scanner.next();
			}
		}

		System.out.println("\nSummary:");
		System.out.println("Positive numbers: " + positiveCount);
		System.out.println("Negative numbers: " + negativeCount);
		System.out.println("Zeros: " + zeroCount);

	}
}
