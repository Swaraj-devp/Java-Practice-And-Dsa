package com.nt.Day09;

public class S02CountVowelsConsonents {

	
	public static void main(String[] args) {
		
		String str = "sdhfkbaeiouskdjgkwjfnv";
		
		str = str.toLowerCase();
		
	 int vowelCount =0;
	 
	 int consonentCount= 0;
	 
	 
	 for (int i = 0; i < str.length(); i++) {
		
		 char ch = str.charAt(i);
		 
		 if (ch>='a' && ch <='z' && ch =='a' ||ch =='e' ||ch =='i' ||ch =='o' ||ch =='u' ) {
			
			 vowelCount ++;
		}else {
			
			consonentCount ++;
		}
		 
	}
	 
	 System.out.println("Vowel Count is : "+vowelCount);
	 
	 System.out.println("Consonet Count is : " +consonentCount);
	 
	}
}
