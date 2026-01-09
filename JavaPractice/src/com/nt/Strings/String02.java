package com.nt.Strings;

public class String02 {

	public static void main(String[] args) {
		
		//Concatenation
		
		String firstName="Digvijay";
		
		String lastName="Ghadage";
		
		String FullName=firstName+" "+lastName;
		
		System.out.println(FullName);
		
		//Find Length
		System.out.println(FullName.length());
		
		//CharAt
		for (int i = 0; i < FullName.length(); i++) {
			System.out.println(FullName.charAt(i));
		}
		
		
	}
		
		
		

}
