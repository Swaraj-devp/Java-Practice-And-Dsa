package com.nt.InterviewAsked;

public class A06nextPalindromeWithoutString {

	
	    public static void main(String[] args) {
	        int n = 12341;
	        nextPlindrome(n);
	    }

	    private static void nextPlindrome(int n) {
	        int count = n + 1;
	        while (count > n) {
	            if (isPalindrome(count)) {
	                System.out.println(count);
	                break;
	            } else {
	                count++;
	            }
	        }
	    }

	    private static boolean isPalindrome(int count) {
	        int original = count;
	        int reverseCount = 0;
	        while (count > 0) {
	            int n = count % 10;
	            reverseCount = reverseCount * 10 + n;
	            count = count/ 10;
	        }
	        return original == reverseCount;
	    }
	
}
