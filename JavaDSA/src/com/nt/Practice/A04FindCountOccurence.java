package com.nt.Practice;

import java.util.Scanner;

public class A04FindCountOccurence {

	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your String");
		
		String str = sc.nextLine();
		
		for (int i = 0; i < str.length(); i++) {
			
			char ch =str.charAt(i);
			
			int count =0;
			
			
			if (ch!=' ') {
				
				for (int j = 0; j < str.length(); j++) {
					
					if (str.charAt(j)==ch) {
						
						count ++;
					}
					
				}
				
				 System.out.println(ch + ": " + count);
				 
				 // Replace the character with a space so it won't be counted again
		            
				 str = str.replace(String.valueOf(ch), " ");
			     
				      
				
			}
		}
	}
}
