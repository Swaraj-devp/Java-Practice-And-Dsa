package com.nt.Practice;

import java.util.Scanner;

public class A08ConsonentVowels {

	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter A String Here");
		
		 String str =sc.nextLine();
		 
		 str =str.toLowerCase();
		 
		 int vowelcount =0;
		 
		 int consonentCount=0;
		 
		 
		 String vowels =" ";
		 
		 String consonent =" ";
		 for (int i = 0; i < str.length(); i++) {
			
			 
			 char ch =str.charAt(i);
			 
			 
			 if (ch >= 'a' && ch<='z' && ch!='a' && ch!='e' &&ch!='i' &&ch!='o' &&ch!='u' ) {
				
				 consonentCount ++;
				 consonent += ch +" ";
			}else {
				
				
				vowelcount++;
				
				vowels +=ch +" ";
				
				
			}
		}
		 
		 System.out.println("consonent Count :" + consonentCount +"  " +consonent);
		 
		 System.out.println("Vowel Count : " + vowelcount +" "+ vowels);
	}
}
