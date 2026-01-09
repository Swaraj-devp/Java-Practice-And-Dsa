package com.nt.Day09;

public class S08DecimalToBinary {

	public static void main(String[] args) {
		int num = 10; // Decimal number
		String binary = ""; // To store binary digits
		while (num > 0) {
			int remainder = num % 2; // Get remainder (0 or 1)
			binary = remainder + binary; // Add to front of binary string
			num = num / 2; // Divide by 2
		}
		System.out.println("Binary: " + binary);
	}
}
