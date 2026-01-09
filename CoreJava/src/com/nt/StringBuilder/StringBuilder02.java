package com.nt.StringBuilder;

public class StringBuilder02 {

	
	public static void main(String[] args) {
		
		String name="swaraj";
		
		//Reverse String
		
		StringBuilder sb = new StringBuilder("hello");
		
		for (int i = 0; i < sb.length()/2; i++) {
			
			int front =i;
			int back=sb.length()-1-i;
			
			char frontChar=sb.charAt(front);
			char backChar=sb.charAt(back);
			
			sb.setCharAt(front, backChar);
			sb.setCharAt(back, frontChar);
			
		}
		
		System.out.println(sb);
	}
}
