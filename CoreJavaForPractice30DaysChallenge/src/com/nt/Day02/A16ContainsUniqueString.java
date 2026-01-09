package com.nt.Day02;

public class A16ContainsUniqueString {

	public static void main(String[] args) {

		String str = "swaraj";

		str = str.toLowerCase();

		boolean unique = true;
		for (int i = 0; i < str.length(); i++) {

			for (int j = 0; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {

					unique = false; //duplicate found
					break; //exit inner loop
				}

			}
			
			if (!unique) {
				
				break;  //exit outer loop if duplicate is found
			}

		}
		
		//output the result
		
		if (unique) {
			
			System.out.println("The String contains Unique character");
		}else {
			
			System.out.println("The String Does not contain Unique character" );
		}
	}
}
