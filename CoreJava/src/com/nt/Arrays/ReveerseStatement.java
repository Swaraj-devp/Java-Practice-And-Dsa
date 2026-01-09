package com.nt.Arrays;

public class ReveerseStatement {

	public static void main(String[] args) {
		
		String str ="hello world code ";
		
		
		StringBuilder sb = new StringBuilder();
		
		int length =str.length();
		
		int wordEnd=length;
		
		
		for (int i = length-1; i >=0; i--) {
			
			if(str.charAt(i)==' '){
				
				sb.append(str.substring(i+1,wordEnd)).append(" ");
				
				wordEnd= i;
			}
		
		}
		sb.append(str.substring(0,wordEnd));
		
		
		System.out.println(sb.toString());
		
		
		
		
	}
}
