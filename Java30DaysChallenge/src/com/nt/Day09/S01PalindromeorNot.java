package com.nt.Day09;

public class S01PalindromeorNot {

	public static void main(String[] args) {
		
		String str = "madam";
		
		String reversed  ="";
		
		
		for (int i = str.length()-1; i >=0; i--) {
			
			reversed +=str.charAt(i);
			
			
		}
		
		System.out.println(str);
		
		System.out.println(reversed);
		
		if (str.equals(reversed)) {
			
			System.out.println("String is palindrome ");
		}else {
			
			System.out.println("String is not palindrome");
		}

	}
}
