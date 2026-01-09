package com.nt.Day01;

public class SD01ReverseAString {

	
	public static void main(String[] args) {
		
		String str ="Swaraj";
		
		String str2 =" ";
		
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			str2 =ch+str2;
		}
		
		System.out.println(str2);
	}
}
