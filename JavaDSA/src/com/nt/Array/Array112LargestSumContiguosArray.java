package com.nt.Array;

public class Array112LargestSumContiguosArray {

	/*
	 * . Find the largest sum contiguous subarray (Kadane’s Algorithm). Input: [-2,
	 * -3, 4, -1, -2, 1, 5, -3] Output: 7
	 */

	
	public static void main(String[] args) {
		int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };

		int result = maxSubArraySum(arr);

		System.out.println("Maximum Sum of Contiguous Subarray: " + maxSubArraySum(arr));
	}

	private static int maxSubArraySum(int[] arr) {
		
		int sum=0;
		
		int max_sum =arr[0];
		
		
		for (int i = 0; i < arr.length; i++) {
			
			
			sum =sum+arr[i];
			
			
			if (sum>max_sum) {
				
				max_sum=sum;
			}
			
			if (sum<0) {
				
				sum=0;
			}
		}
		
		return max_sum;
	}

}
