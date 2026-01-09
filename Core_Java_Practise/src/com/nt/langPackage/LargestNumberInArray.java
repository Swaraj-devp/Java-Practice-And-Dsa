package com.nt.langPackage;

public class LargestNumberInArray {

	public static void main(String[] args) {
		int [] numbers = {5,12,13,25,67,89};
		
		int max =findLargest(numbers);
		
		System.out.println(max);
	}

	public  static int findLargest(int []numbers) {
		int max =numbers[0];
		 for (int number : numbers) {
	            max = Math.max(max, number);
	        }
	        return max;
	    }

	}

