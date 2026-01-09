package com.Task44;

public class Demo {

	public static void main(String[] args) {

		String str ="Hello Welcome";

		char ch ='l';
		boolean foundW=false;
		
		for (int i = 0; i < str.length()-1; i++) {
			if (foundW &&str.charAt(i)==ch){
				System.out.println("index of first 'l' after 'W':"+i);
				
				break;
			}
			if (str.charAt(i)=='W') {
				foundW=true;
			}
		}
	}

}
