package com.nt.Day01;

public class S04FindFrequencyOfEachCh {

	
	public static void main(String[] args) {
		
		
		String str = "sdavjbhkdsvKGHVJN";
		
		str =str.toLowerCase();
		
		
		for (int i = 0; i < str.length(); i++) {
			
			char ch = str.charAt(i);
			
			int count  =0;
			
			
			if (ch !=' ') {
				
				 for (int j = 0; j < str.length(); j++) {
					
					 if (str.charAt(j) ==ch) {
						
						 count ++;
						 
						 
					}
				}
				 
				 System.out.println(ch +" :" +count);
			}
			
			str = str.replace(String.valueOf(ch), " ");
		}
	}
}
