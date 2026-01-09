package com.nt.Day09;

public class S09AnotherLogic {

	public static void main(String[] args) {

		int[] binaryPlaceValues = { 128, 64, 32, 16, 8, 4, 2, 1 };
		int number = 13;
		int[] binaryResult = new int[8]; // To store 0 or 1

		for (int i = 0; i < binaryPlaceValues.length; i++) {

			if (number >= binaryPlaceValues[i]) {

				binaryResult[i] = 1;

				number = number - binaryPlaceValues[i];

			} else {

				binaryResult[i] = 0;
			}

		}
		// Print the result
		System.out.print("Binary: ");
		for (int bit : binaryResult) {
			System.out.print(bit);
		}
	}
}
