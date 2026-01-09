package com.nt.Practice;

public class A05PalindromeOrNot {

	
	public static void main(String[] args) {
		
		String str ="madam";
		
	
		int left=0;
		
		int right =str.length()-1;
		
		boolean IsPalindrome =true;
		
		while (left<right) {
			
			
			if (str.charAt(left)!=str.charAt(right)) {
				
				IsPalindrome=false;
				
				break;
			}
			left++;
			right--;
			
		}
		if (IsPalindrome) {
			
			System.out.println("String is palindrome");
		}else {
			
			System.out.println("String is not palindrome");
		}
	}
}
