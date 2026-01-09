package com.nt.Day01;

public class S01ReverseString {

	
	public static void main(String[] args) {
		
		
	  String str  = "swaraj";
	  
	  String str2 =" ";
			  
	  
	  
	  char ch ;
	  
	  for (int i = 0; i < str.length(); i++) {
			 ch = str.charAt(i);
			
			str2 =ch+str2;
		}
		
		System.out.println(str2);
		
		
		//second Approach 
		
		for (int i = str.length()-1; i >=0 ; i--) {
			
			System.out.print(str.charAt(i));
			
		}
		
		System.out.println();
		
		
		//aproach 3
		
		char [] ch1 = str.toCharArray();
		
		for (int i = ch1.length-1; i >=0; i--) {
			
			System.out.print(ch1[i]);
		}
	}
	
	
	
	
	

}
