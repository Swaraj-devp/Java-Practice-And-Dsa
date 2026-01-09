package com.nt.Practice;

import java.util.Scanner;

public class A07CountConsonent {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter A String Here");
		
		String str = sc.nextLine();
		
		str = str.toLowerCase();
		
		String Consonent =" ";
		int count =0;
		
		for (int i = 0; i < str.length(); i++) {
			
			char ch = str.charAt(i);
			
			
			if (ch >= 'a' && ch <= 'z' &&ch!='a' &&ch !='e' &&ch!='i' &&ch!='o' &&ch!='u') {
				
				
				count ++;
				
				Consonent +=ch+" ";
				
			}
		}
		
		System.out.println("Total No Of Consonent " +count +" and Consonent are  "+ Consonent);
	}
}
