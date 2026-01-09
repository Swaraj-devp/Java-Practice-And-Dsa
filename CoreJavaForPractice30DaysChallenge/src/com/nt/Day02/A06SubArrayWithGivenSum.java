package com.nt.Day02;

public class A06SubArrayWithGivenSum {

	public static void main(String[] args) {
		
		 int[] arr = {1, 4, 20, 3, 10, 5};
	        int target = 25;

	        findSubarrayWithGivenSum(arr, target);
	    }

	private static void findSubarrayWithGivenSum(int[] arr, int target) {
		int n = arr.length;
        int currentSum = 0;
        int start = 0;
        
        
        for (int end = 0; end < n; end++) {
            // Add the current element to the window
            currentSum += arr[end];
            
            
            while (currentSum > target && start <= end) {
                currentSum -= arr[start];
                start++;
            }

            // Check if the current window's sum matches the target
            if (currentSum == target) {
                System.out.println("Subarray with given sum found between indices " + start + " and " + end);
                System.out.println("Subarray: ");
                for (int i = start; i <= end; i++) {
                    System.out.print(arr[i] + " ");
                }
                return;
            }
        }

        // If no subarray is found
        System.out.println("No subarray with the given sum found.");
    
		
	
	}
}
