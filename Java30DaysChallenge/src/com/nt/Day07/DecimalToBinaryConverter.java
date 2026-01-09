package com.nt.Day07;

public class DecimalToBinaryConverter {

	public static void main(String[] args) {
		int[] binaryPlaceValues = { 128, 64, 32, 16, 8, 4, 2, 1 };
		int number = 35;
		int[] binaryResult = new int[8];

		for (int i = 0; i < binaryPlaceValues.length; i++) {
			if (number >= binaryPlaceValues[i]) {
				binaryResult[i] = 1;
				number = number - binaryPlaceValues[i];
			} else {
				binaryResult[i] = 0;
			}
		}

		System.out.print("Binary: ");
		for (int bit : binaryResult) {
			System.out.print(bit);
		}

	}
}
