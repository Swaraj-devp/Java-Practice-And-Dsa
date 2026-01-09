package com.nt.Day09;

public class S13SwapCharsInString {

	
	public static void main(String[] args) {
		
		String str = "hello" ;
		
		int  i =0, j =4; //swap first and last
		
		char[] arr =str.toCharArray();
		
		char temp =arr[i];
		
		arr[i] = arr[j];
		
		arr[j] = temp;
		
		String swapped =new String(str);
		
		System.out.println("After Swappped "+ swapped);
		
		
		
	}
}
