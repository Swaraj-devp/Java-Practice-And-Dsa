package com.nt.Practice;

public class A01ReverseString {

	
	
	public static void main(String[] args) {
		
		String str = "hello";
		
		String str2 =" ";
		
		char ch ;
		for (int i = 0; i < str.length(); i++) {
			
			
	     ch =str.charAt(i);
	     
	     str2=ch+str2;
	     
		}
		
		System.out.println("Original String  "+ str);
		System.out.println("Reversed String  "+str2);
		
		//second approach
		
		for (int i = str.length()-1; i >=0; i--) {
			
			System.out.print(str.charAt(i));
		}
		System.out.println();
		
		//approach 3 
		
		char [] ch1 = str.toCharArray();
		
		for (int i = ch1.length-1; i >=0 ; i--) {
			
			System.out.print(ch1[i]);
		}
	}
}
