package com.Task37;

public class Demo {

	public static String reverseString(String str) {
		StringBuilder reversed =new StringBuilder(str).reverse();
		return reversed.toString();
		
		 
		
		
	}
	public static void main(String[] args) {

		String str="Hello welcome";
		String reversedString=reverseString(str);
		System.out.println(str);
		System.out.println(reversedString);
		
	}

}
