package com.nt.Day02;

public class A14OneStringRotationOfAnother {

	public static void main(String[] args) {

		String str = "swaraj";
		String str2 = "rajswa";

		// check both strings have same length or not
		if (str.length() != str2.length()) {
			System.out.println("Strings are not rotations of each other.");
			return;
		}

		// Concatenate the original string with itself
		String concatenated = str + str; // swarajswaraj
	
	
		  // Check if the second string is a substring of the concatenated string
        if (concatenated.contains(str2)) {
            System.out.println("One string is a rotation of another.");
        } else {
            System.out.println("Strings are not rotations of each other.");
        }
	}
	
}
