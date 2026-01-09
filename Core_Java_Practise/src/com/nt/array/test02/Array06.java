package com.nt.array.test02;

public class Array06 {

	
	//Check if an Array is a palindrome 
	
	
	public static void main(String[] args) {
		 int[] arr = {1, 2, 3, 2, 1};
	        if (isPalindrome(arr)) {
	            System.out.println("The array is a palindrome");
	        } else {
	            System.out.println("The array is not a palindrome");
	        }
	    
	} public static boolean isPalindrome(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            if (arr[start] != arr[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}