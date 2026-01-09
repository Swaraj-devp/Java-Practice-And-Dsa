package com.Task43;

public class Demo {
	
	public static int calculateLength(String str) {
		int length =0;
		
		for (char ch: str.toCharArray()) {
			length++;
		}
		return length;
	}

	public static void main(String[] args) {

		String str ="Hello how are you shyam?";
		int len =calculateLength(str);
		System.out.println(len);
	}

}
