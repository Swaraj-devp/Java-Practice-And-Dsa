package com.nt.Strings;

public class String03 {

	public static void main(String[] args) {

		// Comapre Two Strings
		String name1 = "swaraj";

		String name2 = "swara";

		if (name1.compareTo(name2)==0) {

			System.out.println("String Are Equal");
		}else {
			System.out.println("String Are Not Equal");
		}
		
		if (name1==name2) {

			System.out.println("String Are Equal");
		}else {
			System.out.println("String Are Not Equal");
		}
	
		if (new String("tony").equals(new String("tony"))) {
		    System.out.println("Strings are Equal");
		} else {
		    System.out.println("Strings are Not Equal");
		}

	}
}
